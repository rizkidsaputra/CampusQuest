package com.campusquest.model;
import com.campusquest.enums.QuestStatus;
import com.campusquest.exception.InvalidSubmissionException;
import java.net.URI;
import java.time.Instant;
import java.util.Objects;
import java.util.Set;

public class QuestProgress {
    private final int id;
    private final Mahasiswa student;
    private final Quest quest;
    private Instant startedAt;
    private String driveUrl;
    private Instant submittedAt;
    private Assessment assessment;
    public QuestProgress(int id, Mahasiswa student, Quest quest) {
        this(id, student, quest, null, null, null, null);
    }
    public QuestProgress(int id, Mahasiswa student, Quest quest, Instant startedAt, String driveUrl, Instant submittedAt, Assessment assessment) {
        if (id < 0) throw new IllegalArgumentException("ID progress tidak valid.");
        this.id = id; this.student = Objects.requireNonNull(student); this.quest = Objects.requireNonNull(quest);
        this.startedAt = startedAt; this.driveUrl = driveUrl; this.submittedAt = submittedAt; this.assessment = assessment;
    }
    public void start(Instant now) {
        if (!quest.isActive() || quest.isPastDeadline(now)) throw new IllegalArgumentException("Quest tidak dapat dimulai.");
        if (startedAt == null) startedAt = now;
    }
    public void submit(String url, Instant now) {
        if (quest.isPastDeadline(now)) throw new InvalidSubmissionException("Deadline pengumpulan sudah lewat.");
        if (isGraded()) throw new InvalidSubmissionException("Tugas yang sudah dinilai tidak dapat diubah.");
        if (!quest.isActive() && startedAt == null) throw new InvalidSubmissionException("Quest tidak aktif.");
        String normalized = url == null ? "" : url.trim();
        validateDriveLink(normalized);
        if (startedAt == null) startedAt = now;
        driveUrl = normalized; submittedAt = now;
    }
    private void validateDriveLink(String url) {
        try {
            URI uri = new URI(url);
            if (url.length() > 2048 || !"https".equalsIgnoreCase(uri.getScheme()) || uri.getHost() == null
                || !Set.of("drive.google.com", "docs.google.com").contains(uri.getHost().toLowerCase(java.util.Locale.ROOT))
                || uri.getUserInfo() != null || (uri.getPort() != -1 && uri.getPort() != 443)
                || uri.getRawPath() == null || uri.getRawPath().length() <= 1)
                throw new Exception();
        } catch (Exception ex) { throw new InvalidSubmissionException("Gunakan tautan HTTPS dokumen Google Drive yang valid."); }
    }
    public void grade(int score, Asdos grader, Instant now) {
        if (!hasSubmission()) throw new IllegalArgumentException("Tugas belum dikumpulkan.");
        if (assessment == null) assessment = new Assessment(score, grader, now);
        else assessment.correctScore(score, grader, now);
    }
    public QuestStatus getStatus(Instant now) {
        if (isGraded()) return QuestStatus.GRADED;
        if (hasSubmission()) return QuestStatus.SUBMITTED;
        if (quest.isPastDeadline(now)) return QuestStatus.FAILED;
        return startedAt != null ? QuestStatus.IN_PROGRESS : QuestStatus.AVAILABLE;
    }
    public boolean hasSubmission() { return submittedAt != null && driveUrl != null; }
    public boolean isGraded() { return assessment != null; }
    public boolean isOnTime() { return hasSubmission() && !submittedAt.isAfter(quest.getDeadlineAt()); }
    public int getId() { return id; }
    public Mahasiswa getStudent() { return student; }
    public Quest getQuest() { return quest; }
    public Instant getStartedAt() { return startedAt; }
    public String getDriveUrl() { return driveUrl; }
    public Instant getSubmittedAt() { return submittedAt; }
    public String getSubmittedLabel() {
        return submittedAt == null ? "" : java.time.format.DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm 'WIB'")
            .withZone(java.time.ZoneId.of("Asia/Jakarta")).format(submittedAt);
    }
    public Assessment getAssessment() { return assessment; }
}
