package com.campusquest.enums;
public enum AchievementCode {
    FIRST_STEP("First Step", "Selesaikan 1 quest yang dinilai."),
    QUEST_HUNTER("Quest Hunter", "Selesaikan 10 quest yang dinilai."),
    DEADLINE_MASTER("Deadline Master", "Kumpulkan 5 quest tepat waktu dan dinilai."),
    SKILL_SPECIALIST("Skill Specialist", "Capai rank Adept pada salah satu skill.");
    private final String label;
    private final String description;
    AchievementCode(String label, String description) { this.label = label; this.description = description; }
    public String getLabel() { return label; }
    public String getDescription() { return description; }
}
