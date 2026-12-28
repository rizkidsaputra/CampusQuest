package com.campusquest.achievement;
import com.campusquest.model.StudentProgress;
import com.campusquest.enums.AchievementCode;
public class DeadlineMasterAchievement implements Achievement {
    @Override public boolean isEarned(StudentProgress p) { return p.getOnTimeGradedCount() >= 5; }
    @Override public AchievementCode getCode() { return AchievementCode.DEADLINE_MASTER; }
}
