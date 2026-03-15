package engine;

import java.util.List;
import java.util.Map;

import analytics.TopicStats;
import rules.InferenceEngine;
import rules.KnowledgeBase;

public class RecommendationEngine {
    private final KnowledgeBase knowledgeBase;
    private final InferenceEngine inferenceEngine;

    public RecommendationEngine() {
        this.knowledgeBase = new KnowledgeBase();
        this.inferenceEngine = new InferenceEngine();
    }

    public List<String> generateRecommendations(Map<String, TopicStats> topicStats) {
        return inferenceEngine.inferRecommendations(topicStats, knowledgeBase.getRules());
    }
}
