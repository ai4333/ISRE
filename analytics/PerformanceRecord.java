package analytics;

import java.io.Serializable;
import java.time.LocalDateTime;

public class PerformanceRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String studentId;
    private final String topic;
    private final boolean correct;
    private final int pointsAwarded;
    private final int maxPoints;
    private final LocalDateTime attemptedAt;

    public PerformanceRecord(String studentId, String topic, boolean correct, int pointsAwarded, int maxPoints) {
        this.studentId = studentId;
        this.topic = topic;
        this.correct = correct;
        this.pointsAwarded = pointsAwarded;
        this.maxPoints = maxPoints;
        this.attemptedAt = LocalDateTime.now();
    }

    public String getStudentId() {
        return studentId;
    }

    public String getTopic() {
        return topic;
    }

    public boolean isCorrect() {
        return correct;
    }

    public int getPointsAwarded() {
        return pointsAwarded;
    }

    public int getMaxPoints() {
        return maxPoints;
    }

    public LocalDateTime getAttemptedAt() {
        return attemptedAt;
    }
}
