package engine;

import java.util.concurrent.Callable;

import analytics.QuizResult;
import models.Question;

public class QuizEvaluator implements Callable<QuizResult.QuestionEvaluation> {
    private final Question question;
    private final String submittedAnswer;

    public QuizEvaluator(Question question, String submittedAnswer) {
        this.question = question;
        this.submittedAnswer = submittedAnswer;
    }

    @Override
    public QuizResult.QuestionEvaluation call() {
        boolean correct = question.evaluateAnswer(submittedAnswer);
        int awarded = correct ? question.getPoints() : 0;
        return new QuizResult.QuestionEvaluation(
            question.getId(),
            question.getTopic(),
            correct,
            awarded,
            question.getPoints()
        );
    }
}
