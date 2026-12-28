package com.campusquest.enums;
public enum SkillRank {
    UNRANKED, NOVICE, APPRENTICE, ADEPT;
    public static SkillRank fromPoints(int points) {
        if (points < 0) throw new IllegalArgumentException("Poin tidak boleh negatif.");
        return points >= 6 ? ADEPT : points >= 3 ? APPRENTICE : points >= 1 ? NOVICE : UNRANKED;
    }
}
