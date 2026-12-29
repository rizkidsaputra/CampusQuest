package com.campusquest.service;
import com.campusquest.config.ConnectionFactory;
import com.campusquest.dao.*;
import com.campusquest.enums.*;
import com.campusquest.exception.*;
import com.campusquest.model.*;
import java.sql.*;
import java.time.*;
import java.util.*;
import org.mindrot.jbcrypt.BCrypt;

/** Koordinator use case. Tiap operasi memuat snapshot baru; database tetap sumber kebenaran. */
public class CampusQuest {
    private final ConnectionFactory connections;
    private final Clock clock;
    private final UserDAO userDAO = new UserDAO();
    private final QuestDAO questDAO = new QuestDAO();
    private final QuestProgressDAO progressDAO = new QuestProgressDAO();
    private static final String DUMMY_HASH = BCrypt.hashpw("invalid-login", BCrypt.gensalt(10));
    public CampusQuest(ConnectionFactory connections, Clock clock) { this.connections=connections; this.clock=clock; }
    public Instant currentTime() { return clock.instant(); }
    private record State(ArrayList<User> users, ArrayList<Quest> quests, ArrayList<QuestProgress> progresses) { }
    @FunctionalInterface private interface Operation<T> { T run(Connection c, State state) throws SQLException; }

    private <T> T transaction(boolean write, Operation<T> operation) {
        try(Connection c=connections.open()) {
            c.setTransactionIsolation(Connection.TRANSACTION_REPEATABLE_READ);
            c.setAutoCommit(false);
            try {
                // Satu lock aplikasi untuk MVP kecil: submit, edit, dan grade tidak saling menimpa.
                if(write) try(PreparedStatement s=c.prepareStatement("SELECT id FROM app_lock WHERE id=1 FOR UPDATE"); ResultSet r=s.executeQuery()) {
                    if(!r.next()) throw new SQLException("Schema belum diinisialisasi.");
                }
                ArrayList<User> users=userDAO.findAll(c);
                ArrayList<Quest> quests=questDAO.findAll(c,users);
                State state=new State(users,quests,progressDAO.findAll(c,users,quests));
                T result=operation.run(c,state);
                c.commit(); return result;
            } catch(SQLException | RuntimeException ex) { try { c.rollback(); } catch(SQLException rollback) { ex.addSuppressed(rollback); } throw ex; }
        } catch(SQLException ex) { throw new DataAccessException(ex); }
    }
    private User findUser(State s,int id) {
        return s.users.stream().filter(u->u.getId()==id).findFirst().orElseThrow(()->new UnauthorizedException("Pengguna tidak dikenali."));
    }
    private Asdos requireAsdos(State s,int actorId) {
        if(findUser(s,actorId) instanceof Asdos a) return a;
        throw new UnauthorizedException("Operasi ini hanya untuk Asdos.");
    }
    private Mahasiswa requireMahasiswa(State s,int actorId) {
        if(findUser(s,actorId) instanceof Mahasiswa m) return m;
        throw new UnauthorizedException("Operasi ini hanya untuk mahasiswa.");
    }
    private Quest findQuest(State s,int id) {
        return s.quests.stream().filter(q->q.getId()==id).findFirst().orElseThrow(()->new IllegalArgumentException("Quest tidak ditemukan."));
    }
    private QuestProgress getOrCreateProgress(State s,Mahasiswa student,Quest quest) {
        return s.progresses.stream().filter(p->p.getStudent().getId()==student.getId() && p.getQuest().getId()==quest.getId())
            .findFirst().orElseGet(()->new QuestProgress(0,student,quest));
    }
    public User authenticate(String username,String password) {
        return transaction(false,(c,s)-> {
            User user=s.users.stream().filter(u->u.getUsername().equals(username)).findFirst().orElse(null);
            boolean matches=BCrypt.checkpw(password==null?"":password,user==null?DUMMY_HASH:user.getPasswordHash());
            if(user==null || !matches) throw new UnauthorizedException("Username atau password salah.");
            return user;
        });
    }
    public User getUser(int id) { return transaction(false,(c,s)->findUser(s,id)); }
    /** API bootstrap/admin internal; tidak diekspos sebagai endpoint registrasi publik. */
    public int addUser(User user) { return transaction(true,(c,s)->userDAO.insert(c,user)); }
    public int createQuest(int actorId,String title,String description,Difficulty difficulty,Instant deadline,Skill pbo,Skill adventurer) {
        return transaction(true,(c,s)-> {
            Asdos creator=requireAsdos(s,actorId);
            if(!deadline.isAfter(clock.instant())) throw new IllegalArgumentException("Deadline quest baru harus di masa depan.");
            return questDAO.insert(c,new Quest(0,creator,title,description,difficulty,deadline,pbo,adventurer));
        });
    }
    public void editQuestContent(int actorId,int questId,String title,String description) {
        transaction(true,(c,s)-> { requireAsdos(s,actorId); Quest q=findQuest(s,questId); q.updateContent(title,description); questDAO.update(c,q); return null; });
    }
    public void editQuestConfiguration(int actorId,int questId,Difficulty difficulty,Instant deadline,Skill pbo,Skill adventurer) {
        editQuest(actorId,questId,null,null,difficulty,deadline,pbo,adventurer);
    }
    public void editQuest(int actorId,int questId,String title,String description,Difficulty difficulty,Instant deadline,Skill pbo,Skill adventurer) {
        transaction(true,(c,s)-> {
            requireAsdos(s,actorId); Quest q=findQuest(s,questId);
            boolean used=s.progresses.stream().anyMatch(p->p.getQuest().getId()==questId && p.hasSubmission());
            boolean changed=q.getDifficulty()!=difficulty || !q.getDeadlineAt().equals(deadline) || q.getPboSkill()!=pbo || q.getAdventurerSkill()!=adventurer;
            if(used && changed) throw new IllegalArgumentException("Konfigurasi quest terkunci setelah ada pengumpulan.");
            if(changed && !deadline.isAfter(clock.instant())) throw new IllegalArgumentException("Deadline baru harus di masa depan.");
            if(title!=null) q.updateContent(title,description);
            q.updateConfiguration(difficulty,deadline,pbo,adventurer); questDAO.update(c,q); return null;
        });
    }
    public void deactivateQuest(int actorId,int questId) {
        transaction(true,(c,s)-> { requireAsdos(s,actorId); Quest q=findQuest(s,questId); q.deactivate(); questDAO.update(c,q); return null; });
    }
    public boolean canDeleteQuest(int actorId,int questId) {
        return transaction(false,(c,s)-> {
            requireAsdos(s,actorId);
            findQuest(s,questId);
            return s.progresses.stream().noneMatch(p->p.getQuest().getId()==questId);
        });
    }
    public void deleteQuest(int actorId,int questId) {
        transaction(true,(c,s)-> {
            requireAsdos(s,actorId);
            findQuest(s,questId);
            if(s.progresses.stream().anyMatch(p->p.getQuest().getId()==questId))
                throw new IllegalArgumentException("Quest yang sudah dikerjakan mahasiswa tidak dapat dihapus permanen. Gunakan Nonaktifkan.");
            questDAO.delete(c,questId);
            return null;
        });
    }
    public ArrayList<Quest> listQuests(int actorId) {
        return transaction(false,(c,s)-> { User user=findUser(s,actorId);
            ArrayList<Quest> result=new ArrayList<>(s.quests.stream().filter(q->user instanceof Asdos || q.isActive()
                || s.progresses.stream().anyMatch(p->p.getStudent().getId()==actorId && p.getQuest().getId()==q.getId())).toList());
            result.sort(new QuestDeadlineComparator()); return result; });
    }
    public Quest getQuest(int actorId,int questId) {
        return listQuests(actorId).stream().filter(q->q.getId()==questId).findFirst().orElseThrow(()->new IllegalArgumentException("Quest tidak ditemukan."));
    }
    public void startQuest(int actorId,int questId) {
        transaction(true,(c,s)-> { Mahasiswa student=requireMahasiswa(s,actorId);
            QuestProgress p=getOrCreateProgress(s,student,findQuest(s,questId)); p.start(clock.instant()); progressDAO.save(c,p); return null; });
    }
    public void submit(int actorId,int questId,String url) {
        transaction(true,(c,s)-> { Mahasiswa student=requireMahasiswa(s,actorId);
            QuestProgress p=getOrCreateProgress(s,student,findQuest(s,questId)); p.submit(url,clock.instant()); progressDAO.save(c,p); return null; });
    }
    public void grade(int actorId,int studentId,int questId,int score) {
        transaction(true,(c,s)-> { Asdos grader=requireAsdos(s,actorId);
            User target=findUser(s,studentId); if(!(target instanceof Mahasiswa student)) throw new IllegalArgumentException("Mahasiswa tidak ditemukan.");
            QuestProgress p=getOrCreateProgress(s,student,findQuest(s,questId)); p.grade(score,grader,clock.instant()); progressDAO.save(c,p); return null; });
    }
    public StudentProgress getStudentProgress(int actorId,int studentId) {
        return transaction(false,(c,s)-> { User actor=findUser(s,actorId);
            if(!(actor instanceof Asdos) && actorId!=studentId) throw new UnauthorizedException("Progres ini bukan milik Anda.");
            User target=findUser(s,studentId); if(!(target instanceof Mahasiswa student)) throw new IllegalArgumentException("Mahasiswa tidak ditemukan.");
            return new StudentProgress(student,s.progresses); });
    }
    public List<Mahasiswa> listStudents(int actorId) {
        return transaction(false,(c,s)-> { requireAsdos(s,actorId); return s.users.stream().filter(Mahasiswa.class::isInstance).map(Mahasiswa.class::cast).toList(); });
    }
    public List<QuestProgress> listSubmissions(int actorId) {
        return transaction(false,(c,s)-> { requireAsdos(s,actorId); return s.progresses.stream().filter(QuestProgress::hasSubmission)
            .sorted(Comparator.comparing(QuestProgress::isGraded).thenComparing(QuestProgress::getSubmittedAt)).toList(); });
    }
    public void seedDemo(String asdosPassword,String studentPassword) {
        transaction(true,(c,s)-> {
            for(String username:List.of("asdos","mahasiswa")) if(s.users.stream().noneMatch(u->u.getUsername().equals(username))) {
                String hash=BCrypt.hashpw(username.equals("asdos")?asdosPassword:studentPassword,BCrypt.gensalt(10));
                userDAO.insert(c,username.equals("asdos")?new Asdos(0,username,hash):new Mahasiswa(0,username,hash,"DEMO001"));
            }
            // Contoh quest hanya dibuat sekali. Tidak ada nilai/progres palsu.
            try(PreparedStatement st=c.prepareStatement("SELECT id FROM demo_seed WHERE id=1"); ResultSet r=st.executeQuery()) {
                if(!r.next()) {
                    Asdos creator=(Asdos)userDAO.findAll(c).stream().filter(u->u.getUsername().equals("asdos")).findFirst().orElseThrow();
                    if(s.quests.isEmpty()) {
                        questDAO.insert(c,new Quest(0,creator,"Gerbang Enkapsulasi","Buat class rekening dengan atribut private, constructor tervalidasi, dan operasi deposit serta tarik saldo.",Difficulty.EASY,clock.instant().plus(Duration.ofDays(7)),Skill.ENCAPSULATION,Skill.DISCIPLINE));
                        questDAO.insert(c,new Quest(0,creator,"Jejak Pewarisan","Rancang hierarki pengguna kampus. Tunjukkan inheritance dan overriding melalui contoh objek.",Difficulty.MEDIUM,clock.instant().plus(Duration.ofDays(10)),Skill.INHERITANCE,Skill.PROBLEM_SOLVING));
                        questDAO.insert(c,new Quest(0,creator,"Menara Polymorphism","Gunakan interface atau abstract class untuk mengolah beberapa jenis objek melalui satu kontrak.",Difficulty.HARD,clock.instant().plus(Duration.ofDays(14)),Skill.POLYMORPHISM,Skill.COLLABORATION));
                    }
                    try(PreparedStatement marker=c.prepareStatement("INSERT INTO demo_seed(id) VALUES (1)")) { marker.executeUpdate(); }
                }
            }
            return null;
        });
    }
}
