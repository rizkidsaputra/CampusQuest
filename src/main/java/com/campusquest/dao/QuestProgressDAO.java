package com.campusquest.dao;
import com.campusquest.model.*;
import java.sql.*;
import java.util.*;

public class QuestProgressDAO {
    public ArrayList<QuestProgress> findAll(Connection c, List<User> users, List<Quest> quests) throws SQLException {
        Map<Integer,User> people = new HashMap<>(); users.forEach(u->people.put(u.getId(),u));
        Map<Integer,Quest> tasks = new HashMap<>(); quests.forEach(q->tasks.put(q.getId(),q));
        ArrayList<QuestProgress> result = new ArrayList<>();
        try(PreparedStatement s=c.prepareStatement("SELECT * FROM quest_progress ORDER BY id"); ResultSet r=s.executeQuery()) {
            while(r.next()) {
                Integer score=(Integer)r.getObject("score");
                Assessment assessment=score==null ? null : new Assessment(score,(Asdos)people.get(r.getInt("graded_by")),Jdbc.instant(r,"graded_at"));
                result.add(new QuestProgress(r.getInt("id"),(Mahasiswa)people.get(r.getInt("student_id")),tasks.get(r.getInt("quest_id")),
                    Jdbc.instant(r,"started_at"),r.getString("drive_url"),Jdbc.instant(r,"submitted_at"),assessment));
            }
        }
        return result;
    }
    public int insert(Connection c, QuestProgress p) throws SQLException {
        try(PreparedStatement s=c.prepareStatement("INSERT INTO quest_progress(student_id,quest_id,started_at,drive_url,submitted_at,score,graded_by,graded_at) VALUES (?,?,?,?,?,?,?,?)",Statement.RETURN_GENERATED_KEYS)) {
            bind(s,p); s.executeUpdate(); return Jdbc.generatedId(s);
        }
    }
    public void update(Connection c, QuestProgress p) throws SQLException {
        try(PreparedStatement s=c.prepareStatement("UPDATE quest_progress SET student_id=?,quest_id=?,started_at=?,drive_url=?,submitted_at=?,score=?,graded_by=?,graded_at=? WHERE id=?")) {
            bind(s,p); s.setInt(9,p.getId()); Jdbc.requireOne(s.executeUpdate());
        }
    }
    public void save(Connection c, QuestProgress p) throws SQLException { if(p.getId()==0) insert(c,p); else update(c,p); }
    private void bind(PreparedStatement s, QuestProgress p) throws SQLException {
        s.setInt(1,p.getStudent().getId()); s.setInt(2,p.getQuest().getId()); Jdbc.instant(s,3,p.getStartedAt());
        s.setString(4,p.getDriveUrl()); Jdbc.instant(s,5,p.getSubmittedAt());
        Assessment a=p.getAssessment();
        if(a==null) { s.setNull(6,Types.INTEGER); s.setNull(7,Types.INTEGER); s.setNull(8,Types.TIMESTAMP); }
        else { s.setInt(6,a.getScore()); s.setInt(7,a.getGradedBy().getId()); Jdbc.instant(s,8,a.getGradedAt()); }
    }
    public void delete(Connection c,int id) throws SQLException {
        try(PreparedStatement s=c.prepareStatement("DELETE FROM quest_progress WHERE id=?")) { s.setInt(1,id); Jdbc.requireOne(s.executeUpdate()); }
    }
}
