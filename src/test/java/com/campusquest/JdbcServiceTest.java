package com.campusquest;
import com.campusquest.config.*;
import com.campusquest.dao.*;
import com.campusquest.model.*;
import com.campusquest.enums.*;
import com.campusquest.exception.*;
import com.campusquest.service.CampusQuest;
import org.junit.jupiter.api.*;
import org.mindrot.jbcrypt.BCrypt;
import java.sql.*;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import static org.junit.jupiter.api.Assertions.*;

class JdbcServiceTest {
    ConnectionFactory db;
    CampusQuest app;
    Instant now=Instant.parse("2026-11-16T00:00:00Z");
    int asdos,student,other;
    @BeforeEach void setup() throws Exception {
        String url="jdbc:h2:mem:"+UUID.randomUUID()+";MODE=MySQL;DB_CLOSE_DELAY=-1";
        db=()->DriverManager.getConnection(url,"sa","");
        Schema.initialize(db); app=new CampusQuest(db,Clock.fixed(now,ZoneOffset.UTC));
        String hash=BCrypt.hashpw("TestPassword1!",BCrypt.gensalt(4));
        asdos=app.addUser(new Asdos(0,"asdos",hash));
        student=app.addUser(new Mahasiswa(0,"student",hash,"123"));
        other=app.addUser(new Mahasiswa(0,"other",hash,"456"));
    }
    int quest() { return app.createQuest(asdos,"Quest","Instruksi",Difficulty.HARD,now.plusSeconds(3600),Skill.INHERITANCE,Skill.PROBLEM_SOLVING); }
    @Test void fullJourneyPersistsAcrossServiceInstancesAndCorrections() {
        int q=quest(); app.startQuest(student,q); app.submit(student,q,"https://drive.google.com/file/d/a");
        app.grade(asdos,student,q,80); app.grade(asdos,student,q,0);
        CampusQuest reloaded=new CampusQuest(db,Clock.fixed(now,ZoneOffset.UTC));
        StudentProgress p=reloaded.getStudentProgress(student,student);
        assertEquals(100,p.getTotalExp()); assertEquals(1,p.getGradedCount());
        assertEquals(0,p.getQuestProgresses().get(0).getAssessment().getScore());
        assertEquals(1,reloaded.listSubmissions(asdos).size());
    }
    @Test void roleOwnerDeadlineAndEditGuardsAreServerSide() {
        int q=quest();
        assertThrows(UnauthorizedException.class,()->app.createQuest(student,"x","x",Difficulty.EASY,now.plusSeconds(1),Skill.INHERITANCE,Skill.DISCIPLINE));
        assertThrows(UnauthorizedException.class,()->app.getStudentProgress(student,other));
        assertThrows(UnauthorizedException.class,()->app.grade(student,student,q,80));
        app.submit(student,q,"https://drive.google.com/file/d/a");
        assertThrows(IllegalArgumentException.class,()->app.editQuestConfiguration(asdos,q,Difficulty.EASY,now.plusSeconds(3600),Skill.INHERITANCE,Skill.PROBLEM_SOLVING));
        app.editQuestContent(asdos,q,"Judul baru","Deskripsi baru");
        assertEquals("Judul baru",app.getQuest(asdos,q).getTitle());
        CampusQuest late=new CampusQuest(db,Clock.fixed(now.plusSeconds(3601),ZoneOffset.UTC));
        assertThrows(InvalidSubmissionException.class,()->late.submit(other,q,"https://drive.google.com/file/d/a"));
        assertEquals(1,app.listSubmissions(asdos).size());
    }
    @Test void failedWriteRollsBackAndDuplicateNimIsRejected() throws Exception {
        int q=quest(); app.submit(student,q,"https://drive.google.com/file/d/a");
        app.grade(asdos,student,q,75);
        assertThrows(IllegalArgumentException.class,()->app.grade(asdos,student,q,101));
        assertEquals(75,app.getStudentProgress(student,student).getQuestProgresses().get(0).getAssessment().getScore());
        assertThrows(DataAccessException.class,()->app.addUser(new Mahasiswa(0,"duplicate",DomainTest.HASH,"123")));
        try(Connection c=db.open()) {
            c.setAutoCommit(false);
            UserDAO users=new UserDAO(); int id=users.insert(c,new Asdos(0,"rollback-user",DomainTest.HASH));
            assertTrue(id>0); c.rollback();
            assertTrue(users.findAll(c).stream().noneMatch(u->u.getUsername().equals("rollback-user")));
        }
    }
    @Test void concurrentSubmissionAndGradingRemainUnique() throws Exception {
        int q=quest();
        try(ExecutorService executor=Executors.newFixedThreadPool(2)) {
            List<Callable<Void>> submits=List.of(()->{app.submit(student,q,"https://drive.google.com/file/d/a");return null;},()->{app.submit(student,q,"https://drive.google.com/file/d/b");return null;});
            for(Future<Void> f:executor.invokeAll(submits)) f.get();
            List<Callable<Void>> grades=List.of(()->{app.grade(asdos,student,q,80);return null;},()->{app.grade(asdos,student,q,50);return null;});
            for(Future<Void> f:executor.invokeAll(grades)) f.get();
        }
        assertEquals(1,app.listSubmissions(asdos).size()); assertEquals(100,app.getStudentProgress(student,student).getTotalExp());
    }
    @Test void daoCrudAndDemoSeedAreIdempotent() throws Exception {
        app.seedDemo("TestPassword1!","TestPassword1!"); app.seedDemo("DifferentPassword!","DifferentPassword!");
        assertEquals(3,app.listQuests(asdos).size());
        assertNotNull(app.authenticate("asdos","TestPassword1!"));
        try(Connection c=db.open()) {
            UserDAO users=new UserDAO(); int id=users.insert(c,new Asdos(0,"temporary",DomainTest.HASH));
            users.update(c,new Asdos(id,"renamed",DomainTest.HASH)); users.delete(c,id);
            QuestDAO quests=new QuestDAO(); Quest q=new Quest(0,(Asdos)app.getUser(asdos),"Temporary","Desc",Difficulty.EASY,now.plusSeconds(5),Skill.ABSTRACTION,Skill.DISCIPLINE);
            int qid=quests.insert(c,q); quests.delete(c,qid);
            assertTrue(quests.findAll(c,users.findAll(c)).stream().noneMatch(x->x.getId()==qid));
        }
    }
    @Test void deleteQuestOnlyAllowedForAsdosWhenUnused() {
        int unused=quest();
        assertThrows(UnauthorizedException.class,()->app.deleteQuest(student,unused));
        assertTrue(app.canDeleteQuest(asdos,unused));
        app.deleteQuest(asdos,unused);
        assertThrows(IllegalArgumentException.class,()->app.getQuest(asdos,unused));

        int started=quest();
        app.startQuest(student,started);
        assertFalse(app.canDeleteQuest(asdos,started));
        assertThrows(IllegalArgumentException.class,()->app.deleteQuest(asdos,started));
        assertEquals(started,app.getQuest(asdos,started).getId());
    }
}
