package engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import analytics.QuizResult;
import exceptions.InvalidQuestionException;
import models.CodingQuestion;
import models.MCQQuestion;
import models.Question;
import models.TrueFalseQuestion;

public class QuizEngine {
    private final List<Question> questionBank;

    public QuizEngine() {
        this.questionBank = loadDefaultQuestions();
    }

    public List<Question> getQuestionBank() {
        return new ArrayList<Question>(questionBank);
    }

    public QuizResult evaluateQuiz(String studentId, Map<String, String> submittedAnswers) {
        List<String> allIds = new ArrayList<String>();
        for (Question question : questionBank) {
            allIds.add(question.getId());
        }
        return evaluateQuizForQuestionIds(studentId, submittedAnswers, allIds);
    }

    public QuizResult evaluateQuizForQuestionIds(String studentId, Map<String, String> submittedAnswers, List<String> questionIds) {
        if (submittedAnswers == null) {
            submittedAnswers = new HashMap<String, String>();
        }
        validateQuestionIds(submittedAnswers);

        List<Question> selectedQuestions = selectQuestionsById(questionIds);
        if (selectedQuestions.isEmpty()) {
            throw new IllegalArgumentException("No questions selected for quiz evaluation.");
        }

        int poolSize = Math.max(1, Math.min(4, selectedQuestions.size()));
        ExecutorService executor = Executors.newFixedThreadPool(poolSize);
        List<Future<QuizResult.QuestionEvaluation>> futures = new ArrayList<Future<QuizResult.QuestionEvaluation>>();

        try {
            for (Question question : selectedQuestions) {
                String answer = submittedAnswers.get(question.getId());
                if (answer == null) {
                    answer = defaultFallbackAnswer(question);
                }
                futures.add(executor.submit(new QuizEvaluator(question, answer)));
            }

            List<QuizResult.QuestionEvaluation> evaluations = new ArrayList<QuizResult.QuestionEvaluation>();
            int totalScore = 0;
            int maxScore = 0;
            for (Future<QuizResult.QuestionEvaluation> future : futures) {
                QuizResult.QuestionEvaluation evaluation = future.get();
                evaluations.add(evaluation);
                totalScore += evaluation.getPointsAwarded();
                maxScore += evaluation.getMaxPoints();
            }

            return new QuizResult(studentId, totalScore, maxScore, evaluations);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Quiz evaluation interrupted.", ex);
        } catch (ExecutionException ex) {
            Throwable cause = ex.getCause();
            if (cause instanceof RuntimeException) {
                throw (RuntimeException) cause;
            }
            throw new RuntimeException("Quiz evaluation failed.", cause);
        } finally {
            executor.shutdown();
        }
    }

    public List<String> getAvailableTopics() {
        Set<String> topics = new LinkedHashSet<String>();
        for (Question question : questionBank) {
            topics.add(question.getTopic());
        }
        return new ArrayList<String>(topics);
    }

    public List<Question> getQuestionsForTopic(String topic) {
        List<Question> questions = new ArrayList<Question>();
        if (topic == null) {
            return questions;
        }
        for (Question question : questionBank) {
            if (question.getTopic().equalsIgnoreCase(topic.trim())) {
                questions.add(question);
            }
        }
        return questions;
    }

    public Question getQuestionById(String id) {
        for (Question question : questionBank) {
            if (question.getId().equalsIgnoreCase(id)) {
                return question;
            }
        }
        return null;
    }

    private void validateQuestionIds(Map<String, String> submittedAnswers) {
        Map<String, Question> byId = new HashMap<String, Question>();
        for (Question question : questionBank) {
            byId.put(question.getId(), question);
        }
        for (String submittedId : submittedAnswers.keySet()) {
            if (!byId.containsKey(submittedId)) {
                throw new InvalidQuestionException("Invalid question id: " + submittedId);
            }
        }
    }

    private List<Question> loadDefaultQuestions() {
        List<Question> questions = new ArrayList<Question>();
        questions.add(new MCQQuestion(
            "Q1",
            "What is the time complexity of binary search on a sorted array?",
            "Binary Search",
            10,
            Arrays.asList("O(n)", "O(log n)", "O(n log n)", "O(1)"),
            'B'
        ));
        questions.add(new TrueFalseQuestion(
            "Q2",
            "Recursion must always have a base condition.",
            "Recursion",
            10,
            true
        ));
        questions.add(new CodingQuestion(
            "Q3",
            "Write one line that updates minimum distance in BFS.",
            "Graph Traversal",
            10,
            "queue"
        ));
        questions.add(new MCQQuestion(
            "Q4",
            "Which data structure is best for BFS traversal?",
            "Graph Traversal",
            10,
            Arrays.asList("Stack", "Queue", "Priority Queue", "Set"),
            'B'
        ));
        questions.add(new MCQQuestion(
            "Q5",
            "Which recurrence relation models merge sort?",
            "Recursion",
            15,
            Arrays.asList("T(n)=T(n-1)+1", "T(n)=2T(n/2)+n", "T(n)=T(n/2)+1", "T(n)=n^2"),
            'B'
        ));
        questions.add(new TrueFalseQuestion(
            "Q6",
            "Memoization stores previously computed subproblem results.",
            "Dynamic Programming",
            10,
            true
        ));
        questions.add(new MCQQuestion(
            "Q7",
            "Which principle allows subclasses to override behavior?",
            "Object Oriented Programming",
            10,
            Arrays.asList("Encapsulation", "Inheritance", "Polymorphism", "Composition"),
            'C'
        ));
        questions.add(new MCQQuestion(
            "Q8",
            "Which Java collection guarantees unique values?",
            "Collections",
            10,
            Arrays.asList("ArrayList", "HashSet", "LinkedList", "Vector"),
            'B'
        ));
        questions.add(new TrueFalseQuestion(
            "Q9",
            "ConcurrentHashMap is designed for safe concurrent access.",
            "Concurrency",
            10,
            true
        ));
        questions.add(new MCQQuestion(
            "Q10",
            "What is average time complexity of quicksort?",
            "Sorting",
            15,
            Arrays.asList("O(log n)", "O(n)", "O(n log n)", "O(n^2)"),
            'C'
        ));
        questions.add(new CodingQuestion(
            "Q11",
            "Write one line to initialize a DP array for n+1 states.",
            "Dynamic Programming",
            10,
            "new int"
        ));
        questions.add(new CodingQuestion(
            "Q12",
            "Write one line to lock a critical section in Java.",
            "Concurrency",
            15,
            "synchronized"
        ));
        questions.add(new MCQQuestion(
            "Q13",
            "Which SQL clause is used to aggregate rows by category?",
            "Databases",
            10,
            Arrays.asList("GROUP BY", "ORDER BY", "HAVING", "DISTINCT"),
            'A'
        ));
        questions.add(new TrueFalseQuestion(
            "Q14",
            "A B-Tree index generally improves point lookup performance in relational databases.",
            "Databases",
            12,
            true
        ));
        questions.add(new MCQQuestion(
            "Q15",
            "Which pattern separates read and write models for scalability?",
            "System Design",
            15,
            Arrays.asList("MVC", "CQRS", "Factory", "Singleton"),
            'B'
        ));
        questions.add(new TrueFalseQuestion(
            "Q16",
            "Horizontal scaling increases capacity by adding more machines.",
            "System Design",
            10,
            true
        ));
        questions.add(new MCQQuestion(
            "Q17",
            "Which principle limits user permissions to the minimum needed?",
            "Security",
            10,
            Arrays.asList("Defense in depth", "Least privilege", "Open policy", "Fail-open"),
            'B'
        ));
        questions.add(new CodingQuestion(
            "Q18",
            "Write one line to hash a password securely in pseudocode.",
            "Security",
            15,
            "bcrypt"
        ));
        questions.add(new MCQQuestion(
            "Q19",
            "Which CI/CD stage typically runs unit tests automatically?",
            "DevOps",
            10,
            Arrays.asList("Build pipeline", "Production rollback", "DNS routing", "Blue/green switch"),
            'A'
        ));
        questions.add(new TrueFalseQuestion(
            "Q20",
            "Container images should be immutable between environments.",
            "DevOps",
            12,
            true
        ));
        questions.add(new MCQQuestion(
            "Q21",
            "Which test type validates interaction between modules/services?",
            "Testing",
            10,
            Arrays.asList("Unit test", "Integration test", "Mutation test", "Snapshot test"),
            'B'
        ));
        questions.add(new TrueFalseQuestion(
            "Q22",
            "A flaky test is a test that randomly passes or fails without code changes.",
            "Testing",
            10,
            true
        ));
        questions.add(new MCQQuestion(
            "Q23",
            "Which scheduling strategy can cause starvation of long jobs?",
            "Operating Systems",
            15,
            Arrays.asList("Round Robin", "Shortest Job First", "FIFO", "Multilevel feedback queue"),
            'B'
        ));
        questions.add(new MCQQuestion(
            "Q24",
            "In TCP/IP, which layer is primarily responsible for end-to-end delivery?",
            "Computer Networks",
            12,
            Arrays.asList("Application", "Transport", "Data Link", "Physical"),
            'B'
        ));
        return questions;
    }

    private List<Question> selectQuestionsById(List<String> questionIds) {
        List<Question> selectedQuestions = new ArrayList<Question>();
        if (questionIds == null) {
            return selectedQuestions;
        }

        Set<String> added = new LinkedHashSet<String>();
        for (String id : questionIds) {
            if (id == null || id.trim().isEmpty()) {
                continue;
            }
            Question question = getQuestionById(id.trim());
            if (question == null) {
                throw new InvalidQuestionException("Invalid question id in selection: " + id);
            }
            if (added.add(question.getId())) {
                selectedQuestions.add(question);
            }
        }
        return selectedQuestions;
    }

    private String defaultFallbackAnswer(Question question) {
        if (question instanceof MCQQuestion) {
            return "A";
        }
        if (question instanceof TrueFalseQuestion) {
            return "false";
        }
        return "not answered";
    }

    public Map<String, String> sampleAnswerSetMostlyCorrect() {
        Map<String, String> answers = new LinkedHashMap<String, String>();
        answers.put("Q1", "B");
        answers.put("Q2", "true");
        answers.put("Q3", "use queue.offer(next)");
        answers.put("Q4", "B");
        return answers;
    }

    public Map<String, String> sampleAnswerSetWeakGraph() {
        Map<String, String> answers = new LinkedHashMap<String, String>();
        answers.put("Q1", "B");
        answers.put("Q2", "true");
        answers.put("Q3", "use recursion");
        answers.put("Q4", "A");
        return answers;
    }
}
