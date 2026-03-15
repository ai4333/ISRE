package models;

import exceptions.InvalidAnswerException;

public class TrueFalseQuestion extends Question {
    private static final long serialVersionUID = 1L;

    private final boolean correctAnswer;

    public TrueFalseQuestion(String id, String prompt, String topic, int points, boolean correctAnswer) {
        super(id, prompt, topic, points);
        this.correctAnswer = correctAnswer;
    }

    @Override
    protected void validateAnswerFormat(String answer) throws InvalidAnswerException {
        if (answer == null || answer.trim().isEmpty()) {
            throw new InvalidAnswerException("True/False answer cannot be empty.");
        }
        String normalized = answer.trim().toLowerCase();
        if (!("true".equals(normalized) || "false".equals(normalized) || "t".equals(normalized) || "f".equals(normalized))) {
            throw new InvalidAnswerException("True/False answer must be true/false or t/f.");
        }
    }

    @Override
    protected boolean isCorrectAnswer(String answer) {
        String normalized = answer.trim().toLowerCase();
        boolean parsed = "true".equals(normalized) || "t".equals(normalized);
        return parsed == correctAnswer;
    }
}
