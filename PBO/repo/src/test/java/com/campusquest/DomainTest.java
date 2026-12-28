package com.campusquest;
import com.campusquest.enums.*;
import com.campusquest.model.*;
import com.campusquest.exception.*;
import org.junit.jupiter.api.*;
import org.mindrot.jbcrypt.BCrypt;
import java.time.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class DomainTest {
    static final String HASH=BCrypt.hashpw("TestPassword1!",BCrypt.gensalt(4));
    final Instant deadline=Instant.parse("2026-12-01T12:00:00Z");
    final Asdos asdos=new Asdos(1,"asdos",HASH);
    final Mahasiswa student=new Mahasiswa(2,"student",HASH,"123");
    Quest quest(int id,Difficulty difficulty) { return new Quest(id,asdos,"Quest "+id,"Instruksi",difficulty,deadline,Skill.INHERITANCE,Skill.PROBLEM_SOLVING); }
    QuestProgress graded(int id,int score) {
        QuestProgress p=new QuestProgress(id,student,quest(id,Difficulty.HARD));
        p.submit("https://drive.google.com/file/d/example",deadline.minusSeconds(1));
        p.grade(score,asdos,deadline); return p;
    }
    @Test void rolePolymorphismAndEncapsulation() {
        User user=student; assertEquals(Role.MAHASISWA,user.getRole()); assertEquals(Role.ASDOS,asdos.getRole());
        assertThrows(IllegalArgumentException.class,()->new Asdos(1,"bad name",HASH));
        assertThrows(IllegalArgumentException.class,()->new Mahasiswa(1,"a",HASH,""));
        assertThrows(IllegalArgumentException.class,()->new Asdos(1,"a","plaintext"));
    }
    @Test void inclusiveDeadlineAndComputedStatus() {
        QuestProgress p=new QuestProgress(1,student,quest(1,Difficulty.EASY));
        assertEquals(QuestStatus.AVAILABLE,p.getStatus(deadline));
        p.start(deadline.minusSeconds(2)); assertEquals(QuestStatus.IN_PROGRESS,p.getStatus(deadline));
        p.submit("https://docs.google.com/document/d/example",deadline);
        assertTrue(p.isOnTime()); assertEquals(QuestStatus.SUBMITTED,p.getStatus(deadline.plusSeconds(1)));
        p.grade(0,asdos,deadline.plusSeconds(2)); assertEquals(QuestStatus.GRADED,p.getStatus(deadline.plusSeconds(3)));
        QuestProgress missing=new QuestProgress(2,student,quest(2,Difficulty.EASY));
        assertEquals(QuestStatus.FAILED,missing.getStatus(deadline.plusNanos(1)));
        assertThrows(InvalidSubmissionException.class,()->missing.submit("https://drive.google.com/file/d/x",deadline.plusNanos(1)));
    }
    @Test void driveHostValidationAndEditingBoundaries() {
        for(String invalid:List.of("http://drive.google.com/file/d/a","https://drive.google.com.evil.test/file/d/a",
                "https://drive.google.com@evil.test/a","https://a@drive.google.com/file/d/a","https://drive.google.com/",
                "https://drive.google.com:8080/file/d/a","javascript:alert(1)","bad")) {
            QuestProgress p=new QuestProgress(1,student,quest(1,Difficulty.EASY));
            assertThrows(InvalidSubmissionException.class,()->p.submit(invalid,deadline),invalid);
        }
        QuestProgress p=graded(1,50);
        assertThrows(InvalidSubmissionException.class,()->p.submit("https://drive.google.com/file/d/new",deadline));
    }
    @Test void rewardComesFromDifficultyEvenAtScoreZeroAndCorrectionsDoNotDuplicate() {
        for(Difficulty d:Difficulty.values()) {
            Assessment a=new Assessment(80,asdos,deadline); assertEquals(d.getBaseExp(),a.calculateExp(d));
            a.correctScore(0,asdos,deadline.plusSeconds(1));
            assertEquals(d.getBaseExp(),a.calculateExp(d)); assertEquals(1,a.calculateSkillPoints());
        }
        QuestProgress p=graded(1,80); Assessment original=p.getAssessment();
        p.grade(50,asdos,deadline.plusSeconds(1)); p.grade(0,asdos,deadline.plusSeconds(2));
        assertSame(original,p.getAssessment());
        StudentProgress summary=new StudentProgress(student,List.of(p));
        assertEquals(100,summary.getTotalExp()); assertEquals(2,summary.getLevel());
        assertEquals(1,summary.getSkillPoints(Skill.INHERITANCE));
        assertThrows(IllegalArgumentException.class,()->p.grade(101,asdos,deadline));
        assertThrows(IllegalArgumentException.class,()->p.grade(-1,asdos,deadline));
    }
    @Test void ranksAndAllFourAchievementsIncludingAdventurerSkill() {
        assertEquals(SkillRank.UNRANKED,SkillRank.fromPoints(0));
        for(int p:new int[]{1,2}) assertEquals(SkillRank.NOVICE,SkillRank.fromPoints(p));
        for(int p:new int[]{3,5}) assertEquals(SkillRank.APPRENTICE,SkillRank.fromPoints(p));
        assertEquals(SkillRank.ADEPT,SkillRank.fromPoints(6));
        ArrayList<QuestProgress> list=new ArrayList<>();
        for(int i=1;i<=10;i++) list.add(graded(i,0));
        StudentProgress summary=new StudentProgress(student,list);
        assertEquals(1000,summary.getTotalExp()); assertEquals(11,summary.getLevel());
        assertEquals(Set.of(AchievementCode.values()),new HashSet<>(summary.getAchievements()));
        assertEquals(0,new StudentProgress(new Mahasiswa(3,"other",HASH,"456"),list).getTotalExp());
    }
    @Test void inactiveQuestKeepsStartedProgressButRejectsNewStartsAndConfigurationCategories() {
        Quest q=quest(1,Difficulty.EASY); QuestProgress p=new QuestProgress(1,student,q);
        p.start(deadline.minusSeconds(5)); q.deactivate();
        p.submit("https://drive.google.com/file/d/a",deadline); assertTrue(p.hasSubmission());
        assertThrows(IllegalArgumentException.class,()->new QuestProgress(2,student,q).start(deadline));
        assertThrows(IllegalArgumentException.class,()->q.updateConfiguration(Difficulty.EASY,deadline,Skill.DISCIPLINE,Skill.COLLABORATION));
    }
}
