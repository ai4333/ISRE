package main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import analytics.QuizResult;
import engine.QuizEngine;
import engine.RecommendationEngine;
import exceptions.DuplicateStudentException;
import models.Question;
import models.Student;
import storage.FileManager;

public class StudyManager {
    private static final String STUDENTS_FILE = "students.dat";
    private static final String QUIZ_RESULTS_FILE = "quiz_results.dat";
    private static final String RECOMMENDATIONS_FILE = "recommendations.dat";
    private static final String TOPICS_FILE = "topics.dat";

    private final FileManager fileManager;
    private final QuizEngine quizEngine;
    private final RecommendationEngine recommendationEngine;

    private final Map<String, Student> students;
    private final List<QuizResult> quizResults;
    private final Map<String, List<String>> recommendationsByStudent;
    private final Set<String> topicsSeen;

    @SuppressWarnings("unchecked")
    public StudyManager() {
        this.fileManager = new FileManager();
        this.quizEngine = new QuizEngine();
        this.recommendationEngine = new RecommendationEngine();

        this.students = new ConcurrentHashMap<String, Student>(
            fileManager.loadObject(STUDENTS_FILE, new LinkedHashMap<String, Student>())
        );
        this.quizResults = Collections.synchronizedList(
            (List<QuizResult>) fileManager.loadObject(QUIZ_RESULTS_FILE, new ArrayList<QuizResult>())
        );
        this.recommendationsByStudent = new ConcurrentHashMap<String, List<String>>(
            (Map<String, List<String>>) fileManager.loadObject(RECOMMENDATIONS_FILE, new LinkedHashMap<String, List<String>>())
        );
        this.topicsSeen = Collections.synchronizedSet(
            new HashSet<String>((List<String>) fileManager.loadObject(TOPICS_FILE, new ArrayList<String>()))
        );
    }

    public Student registerStudent(String id, String name, String email) {
        Student student = new Student(id, name, email);
        Student existing = students.putIfAbsent(student.getId(), student);
        if (existing != null) {
            throw new DuplicateStudentException("Student id already exists: " + id);
        }
        saveAll();
        return student;
    }

    public Student ensureStudentProfile(String id, String name, String email) {
        Student existing = students.get(id);
        if (existing == null) {
            return registerStudent(id, name, email);
        }
        existing.setName(name);
        existing.setEmail(email);
        saveAll();
        return existing;
    }

    public QuizResult submitQuiz(String studentId, Map<String, String> answers) {
        return submitQuizForQuestions(studentId, answers, null);
    }

    public QuizResult submitQuizForQuestions(String studentId, Map<String, String> answers, List<String> questionIds) {
        Student student = students.get(studentId);
        if (student == null) {
            throw new IllegalArgumentException("Student not found: " + studentId);
        }

        QuizResult result;
        if (questionIds == null) {
            result = quizEngine.evaluateQuiz(studentId, answers);
        } else {
            result = quizEngine.evaluateQuizForQuestionIds(studentId, answers, questionIds);
        }
        student.applyQuizResult(result);
        quizResults.add(result);

        List<String> recommendations = recommendationEngine.generateRecommendations(student.getTopicStatsMap());
        student.setRecommendations(recommendations);
        recommendationsByStudent.put(studentId, new ArrayList<String>(recommendations));

        for (QuizResult.QuestionEvaluation evaluation : result.getEvaluations()) {
            topicsSeen.add(evaluation.getTopic());
        }

        saveAll();
        return result;
    }

    public Map<String, String> defaultWeakGraphAnswers() {
        return quizEngine.sampleAnswerSetWeakGraph();
    }

    public Map<String, String> defaultStrongAnswers() {
        return quizEngine.sampleAnswerSetMostlyCorrect();
    }

    public Student getStudent(String studentId) {
        return students.get(studentId);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<Student>(students.values());
    }

    public List<Question> getQuestionBank() {
        return quizEngine.getQuestionBank();
    }

    public List<String> getAvailableTopics() {
        return quizEngine.getAvailableTopics();
    }

    public List<Question> getQuestionsForTopic(String topic) {
        return quizEngine.getQuestionsForTopic(topic);
    }

    public Question getQuestionById(String questionId) {
        return quizEngine.getQuestionById(questionId);
    }

    public List<QuizResult> getQuizResults() {
        synchronized (quizResults) {
            return new ArrayList<QuizResult>(quizResults);
        }
    }

    public void saveAll() {
        fileManager.saveObject(STUDENTS_FILE, new LinkedHashMap<String, Student>(students));
        fileManager.saveObject(QUIZ_RESULTS_FILE, new ArrayList<QuizResult>(quizResults));
        fileManager.saveObject(RECOMMENDATIONS_FILE, new LinkedHashMap<String, List<String>>(recommendationsByStudent));
        fileManager.saveObject(TOPICS_FILE, new ArrayList<String>(topicsSeen));
    }
}
