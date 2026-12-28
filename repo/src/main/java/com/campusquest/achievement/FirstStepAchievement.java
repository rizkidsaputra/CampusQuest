package com.campusquest.achievement;
import com.campusquest.model.StudentProgress;
import com.campusquest.enums.AchievementCode;
public class FirstStepAchievement implements Achievement {
    @Override public boolean isEarned(StudentProgress p) { return p.getGradedCount() >= 1; }
    @Override public AchievementCode getCode() { return AchievementCode.FIRST_STEP; }
}
