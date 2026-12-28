package com.campusquest.achievement;
import com.campusquest.model.StudentProgress;
import com.campusquest.enums.AchievementCode;
public interface Achievement {
    boolean isEarned(StudentProgress progress);
    AchievementCode getCode();
}
