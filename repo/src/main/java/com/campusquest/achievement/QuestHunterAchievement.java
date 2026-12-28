package com.campusquest.achievement;
import com.campusquest.model.StudentProgress;
import com.campusquest.enums.AchievementCode;
public class QuestHunterAchievement implements Achievement {
    @Override public boolean isEarned(StudentProgress p) { return p.getGradedCount() >= 10; }
    @Override public AchievementCode getCode() { return AchievementCode.QUEST_HUNTER; }
}
