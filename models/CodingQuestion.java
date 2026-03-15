package models;

import exceptions.InvalidAnswerException;

public class CodingQuestion extends Question {
    private static final long serialVersionUID = 1L;

    private final String expectedSnippet;

    public CodingQuestion(String id, String prompt, String topic, int points, String expectedSnippet) {
        super(id, prompt, topic, points);
        if (expectedSnippet == null || expectedSnippet.trim().isEmpty()) {
            throw new IllegalArgumentException("Expected snippet cannot be empty for coding question.");
        }
        this.expectedSnippet = expectedSnippet.trim().toLowerCase();
    }

    @Override
    protected void validateAnswerFormat(String answer) throws InvalidAnswerException {
        if (answer == null || answer.trim().isEmpty()) {
            throw new InvalidAnswerException("Coding answer cannot be empty.");
        }
    }

    @Override
    protected boolean isCorrectAnswer(String answer) {
        return answer.toLowerCase().contains(expectedSnippet);
    }
}
