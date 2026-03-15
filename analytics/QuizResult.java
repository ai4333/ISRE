package analytics;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizResult implements Serializable {
    private static final long serialVersionUID = 1L;

    public static class QuestionEvaluation implements Serializable {
        private static final long serialVersionUID = 1L;

        private final String questionId;
        private final String topic;
        private final boolean correct;
        private final int pointsAwarded;
        private final int maxPoints;

        public QuestionEvaluation(String questionId, String topic, boolean correct, int pointsAwarded, int maxPoints) {
            this.questionId = questionId;
            this.topic = topic;
            this.correct = correct;
            this.pointsAwarded = pointsAwarded;
            this.maxPoints = maxPoints;
        }

        public String getQuestionId() {
            return questionId;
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
    }

    private final String studentId;
    private final int totalScore;
    private final int maxScore;
    private final LocalDateTime attemptedAt;
    private final List<QuestionEvaluation> evaluations;

    public QuizResult(String studentId, int totalScore, int maxScore, List<QuestionEvaluation> evaluations) {
        this.studentId = studentId;
        this.totalScore = totalScore;
        this.maxScore = maxScore;
        this.attemptedAt = LocalDateTime.now();
        this.evaluations = new ArrayList<QuestionEvaluation>(evaluations);
    }

    public String getStudentId() {
        return studentId;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public int getMaxScore() {
        return maxScore;
    }

    public double getPercentage() {
        if (maxScore == 0) {
            return 0.0;
        }
        return ((double) totalScore / maxScore) * 100.0;
    }

    public LocalDateTime getAttemptedAt() {
        return attemptedAt;
    }

    public List<QuestionEvaluation> getEvaluations() {
        return Collections.unmodifiableList(evaluations);
    }
}
