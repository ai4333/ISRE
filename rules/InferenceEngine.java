package rules;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

import analytics.TopicStats;

public class InferenceEngine implements Serializable {
    private static final long serialVersionUID = 1L;

    private static class RankedRecommendation {
        private final int priority;
        private final String text;

        private RankedRecommendation(int priority, String text) {
            this.priority = priority;
            this.text = text;
        }
    }

    public List<String> inferRecommendations(Map<String, TopicStats> topicStats, List<Rule> rules) {
        PriorityQueue<RankedRecommendation> queue = new PriorityQueue<RankedRecommendation>(
            (a, b) -> Integer.compare(a.priority, b.priority)
        );
        Set<String> seenTopics = new HashSet<String>();
        for (TopicStats stats : topicStats.values()) {
            for (Rule rule : rules) {
                if (rule.matches(stats)) {
                    String topic = stats.getTopicName();
                    if (seenTopics.add(topic)) {
                        int priority = (int) Math.round(stats.getAccuracyPercentage());
                        queue.offer(new RankedRecommendation(priority, rule.buildRecommendation(topic)));
                    }
                    break;
                }
            }
        }

        Set<String> results = new LinkedHashSet<String>();
        while (!queue.isEmpty()) {
            results.add(queue.poll().text);
        }

        if (results.isEmpty() && !topicStats.isEmpty()) {
            results.add("Keep momentum: attempt advanced mixed-topic quizzes.");
        }
        return new ArrayList<String>(results);
    }
}
