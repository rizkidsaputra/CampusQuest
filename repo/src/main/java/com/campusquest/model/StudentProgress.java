package com.campusquest.model;
import com.campusquest.enums.*;
import com.campusquest.achievement.*;
import java.util.*;

public class StudentProgress {
    private final Mahasiswa student;
    private final ArrayList<QuestProgress> questProgresses;
    public StudentProgress(Mahasiswa student, List<QuestProgress> progresses) {
        this.student = Objects.requireNonNull(student);
        this.questProgresses = new ArrayList<>(progresses.stream().filter(p -> p.getStudent().getId() == student.getId()).toList());
    }
    public Mahasiswa getStudent() { return student; }
    public int getTotalExp() {
        return questProgresses.stream().filter(QuestProgress::isGraded)
            .mapToInt(p -> p.getAssessment().calculateExp(p.getQuest().getDifficulty())).sum();
    }
    public int getLevel() { return getTotalExp() / 100 + 1; }
    public int getSkillPoints(Skill skill) {
        return questProgresses.stream().filter(QuestProgress::isGraded)
            .filter(p -> p.getQuest().getPboSkill() == skill || p.getQuest().getAdventurerSkill() == skill)
            .mapToInt(p -> p.getAssessment().calculateSkillPoints()).sum();
    }
    public SkillRank getSkillRank(Skill skill) { return SkillRank.fromPoints(getSkillPoints(skill)); }
    public int getGradedCount() { return (int) questProgresses.stream().filter(QuestProgress::isGraded).count(); }
    public int getOnTimeGradedCount() { return (int) questProgresses.stream().filter(p -> p.isGraded() && p.isOnTime()).count(); }
    public ArrayList<AchievementCode> getAchievements() {
        ArrayList<AchievementCode> result = new ArrayList<>();
        for (Achievement achievement : List.of(new FirstStepAchievement(), new QuestHunterAchievement(),
                new DeadlineMasterAchievement(), new SkillSpecialistAchievement())) {
            if (achievement.isEarned(this)) result.add(achievement.getCode());
        }
        return result;
    }
    public List<QuestProgress> getQuestProgresses() { return List.copyOf(questProgresses); }
}
