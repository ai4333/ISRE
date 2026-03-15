package rules;

import java.io.Serializable;

import analytics.TopicStats;

public class Rule implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String id;
    private final String description;
    private final int minAttempts;
    private final double maxAccuracyExclusive;
    private final String recommendationTemplate;

    public Rule(String id, String description, int minAttempts, double maxAccuracyExclusive, String recommendationTemplate) {
        this.id = id;
        this.description = description;
        this.minAttempts = minAttempts;
        this.maxAccuracyExclusive = maxAccuracyExclusive;
        this.recommendationTemplate = recommendationTemplate;
    }

    public boolean matches(TopicStats stats) {
        return stats.getTotalAttempts() >= minAttempts && stats.getAccuracyPercentage() < maxAccuracyExclusive;
    }

    public String buildRecommendation(String topicName) {
        return recommendationTemplate.replace("{topic}", topicName);
    }

    public String getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }
}
