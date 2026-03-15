package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import exceptions.InvalidAnswerException;

public class MCQQuestion extends Question {
    private static final long serialVersionUID = 1L;

    private final List<String> options;
    private final char correctOption;

    public MCQQuestion(String id, String prompt, String topic, int points, List<String> options, char correctOption) {
        super(id, prompt, topic, points);
        if (options == null || options.size() < 2) {
            throw new IllegalArgumentException("MCQ question requires at least two options.");
        }
        this.options = new ArrayList<String>(options);
        char normalized = Character.toUpperCase(correctOption);
        int index = normalized - 'A';
        if (index < 0 || index >= options.size()) {
            throw new IllegalArgumentException("Correct option must map to available choices.");
        }
        this.correctOption = normalized;
    }

    public List<String> getOptions() {
        return Collections.unmodifiableList(options);
    }

    @Override
    protected void validateAnswerFormat(String answer) throws InvalidAnswerException {
        if (answer == null || answer.trim().isEmpty()) {
            throw new InvalidAnswerException("Answer cannot be empty for question " + getId());
        }
        String trimmed = answer.trim();
        if (trimmed.length() != 1 || !Character.isLetter(trimmed.charAt(0))) {
            throw new InvalidAnswerException("MCQ answer must be one letter (A/B/C/...).");
        }
        char option = Character.toUpperCase(trimmed.charAt(0));
        int index = option - 'A';
        if (index < 0 || index >= options.size()) {
            throw new InvalidAnswerException("MCQ answer option is out of range.");
        }
    }

    @Override
    protected boolean isCorrectAnswer(String answer) {
        return Character.toUpperCase(answer.charAt(0)) == correctOption;
    }
}
