package models;

import java.io.Serializable;

import exceptions.InvalidAnswerException;

public abstract class Question implements Serializable, Evaluatable {
    private static final long serialVersionUID = 1L;

    private final String id;
    private final String prompt;
    private final String topic;
    private final int points;

    protected Question(String id, String prompt, String topic, int points) {
        this.id = requireText(id, "Question id");
        this.prompt = requireText(prompt, "Question prompt");
        this.topic = requireText(topic, "Question topic");
        if (points <= 0) {
            throw new IllegalArgumentException("Question points must be greater than zero.");
        }
        this.points = points;
    }

    public String getId() {
        return id;
    }

    public String getPrompt() {
        return prompt;
    }

    public String getTopic() {
        return topic;
    }

    public int getPoints() {
        return points;
    }

    public final boolean evaluateAnswer(String answer) {
        validateAnswerFormat(answer);
        return isCorrectAnswer(answer.trim());
    }

    protected abstract void validateAnswerFormat(String answer) throws InvalidAnswerException;

    protected abstract boolean isCorrectAnswer(String answer);

    protected String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
        return value.trim();
    }
}
