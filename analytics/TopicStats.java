package analytics;

import java.io.Serializable;

public class TopicStats implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String topicName;
    private int totalAttempts;
    private int correctAnswers;

    public TopicStats(String topicName) {
        if (topicName == null || topicName.trim().isEmpty()) {
            throw new IllegalArgumentException("Topic name cannot be empty for stats.");
        }
        this.topicName = topicName.trim();
    }

    public synchronized void recordAttempt(boolean isCorrect) {
        totalAttempts++;
        if (isCorrect) {
            correctAnswers++;
        }
    }

    public String getTopicName() {
        return topicName;
    }

    public synchronized int getTotalAttempts() {
        return totalAttempts;
    }

    public synchronized int getCorrectAnswers() {
        return correctAnswers;
    }

    public synchronized double getAccuracyPercentage() {
        if (totalAttempts == 0) {
            return 0.0;
        }
        double accuracy = ((double) correctAnswers / totalAttempts) * 100.0;
        if (accuracy < 0.0) {
            return 0.0;
        }
        if (accuracy > 100.0) {
            return 100.0;
        }
        return accuracy;
    }
}
