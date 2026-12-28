package com.campusquest.achievement;
import com.campusquest.model.StudentProgress;
import com.campusquest.enums.AchievementCode;
public class SkillSpecialistAchievement implements Achievement {
    @Override public boolean isEarned(StudentProgress p) { return java.util.Arrays.stream(com.campusquest.enums.Skill.values()).anyMatch(s -> p.getSkillRank(s) == com.campusquest.enums.SkillRank.ADEPT); }
    @Override public AchievementCode getCode() { return AchievementCode.SKILL_SPECIALIST; }
}
