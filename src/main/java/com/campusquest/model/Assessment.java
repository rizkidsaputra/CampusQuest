package com.campusquest.model;
import com.campusquest.enums.Difficulty;
import java.time.Instant;
import java.util.Objects;
public class Assessment {
    private int score;
    private Asdos gradedBy;
    private Instant gradedAt;
    public Assessment(int score, Asdos grader, Instant now) { correctScore(score, grader, now); }
    public void correctScore(int score, Asdos grader, Instant now) {
        validateScore(score);
        this.gradedBy = Objects.requireNonNull(grader); this.gradedAt = Objects.requireNonNull(now); this.score = score;
    }
    private void validateScore(int score) {
        if (score < 0 || score > 100) throw new IllegalArgumentException("Nilai harus 0 sampai 100.");
    }
    // Sesuai laporan: nilai bukan pengali EXP maupun skill point.
    public int calculateExp(Difficulty difficulty) { return Objects.requireNonNull(difficulty).getBaseExp(); }
    public int calculateSkillPoints() { return 1; }
    public int getScore() { return score; }
    public Asdos getGradedBy() { return gradedBy; }
    public Instant getGradedAt() { return gradedAt; }
}
