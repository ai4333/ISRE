package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import analytics.AttemptHistory;
import analytics.PerformanceRecord;
import analytics.QuizResult;
import analytics.TopicStats;

public class Student extends User {
    private static final long serialVersionUID = 1L;

    private AttemptHistory attemptHistory = new AttemptHistory();
    private Map<String, TopicStats> topicStatsMap = new LinkedHashMap<String, TopicStats>();
    private List<String> recommendations = new ArrayList<String>();
    private Set<String> completedTopics = new HashSet<String>();

    public Student(String id, String name, String email) {
        super(id, name, email);
    }

    public synchronized void applyQuizResult(QuizResult result) {
        ensureCollections();
        for (QuizResult.QuestionEvaluation evaluation : result.getEvaluations()) {
            TopicStats stats = topicStatsMap.get(evaluation.getTopic());
            if (stats == null) {
                stats = new TopicStats(evaluation.getTopic());
                topicStatsMap.put(evaluation.getTopic(), stats);
            }
            stats.recordAttempt(evaluation.isCorrect());
            if (stats.getAccuracyPercentage() >= 80.0 && stats.getTotalAttempts() >= 3) {
                completedTopics.add(evaluation.getTopic());
            }
            attemptHistory.addRecord(new PerformanceRecord(
                getId(),
                evaluation.getTopic(),
                evaluation.isCorrect(),
                evaluation.getPointsAwarded(),
                evaluation.getMaxPoints()
            ));
        }
    }

    public synchronized Map<String, TopicStats> getTopicStatsMap() {
        ensureCollections();
        return Collections.unmodifiableMap(new LinkedHashMap<String, TopicStats>(topicStatsMap));
    }

    public AttemptHistory getAttemptHistory() {
        ensureCollections();
        return attemptHistory;
    }

    public synchronized void setRecommendations(List<String> newRecommendations) {
        ensureCollections();
        recommendations.clear();
        if (newRecommendations != null) {
            recommendations.addAll(newRecommendations);
        }
    }

    public synchronized List<String> getRecommendations() {
        ensureCollections();
        return Collections.unmodifiableList(new ArrayList<String>(recommendations));
    }

    public synchronized Set<String> getCompletedTopics() {
        ensureCollections();
        return Collections.unmodifiableSet(new HashSet<String>(completedTopics));
    }

    private synchronized void ensureCollections() {
        if (attemptHistory == null) {
            attemptHistory = new AttemptHistory();
        }
        if (topicStatsMap == null) {
            topicStatsMap = new LinkedHashMap<String, TopicStats>();
        }
        if (recommendations == null) {
            recommendations = new ArrayList<String>();
        }
        if (completedTopics == null) {
            completedTopics = new HashSet<String>();
        }
    }
}
