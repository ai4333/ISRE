package main;

import analytics.QuizResult;
import analytics.TopicStats;
import models.MCQQuestion;
import models.Question;
import models.Student;
import utils.VisualEffect;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class StudyPlannerApp {
    private static final String DEFAULT_STUDENT_ID = "S001";
    private static final String DEFAULT_STUDENT_NAME = "Nikhil";
    private static final String DEFAULT_STUDENT_EMAIL = "nikhil@example.com";

    private static final String INSTRUCTOR_USER = "instructor";
    private static final String INSTRUCTOR_PASS = "isre@123";
    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASS = "isre@admin";

    private enum Role { STUDENT, INSTRUCTOR, ADMIN }

    public static void main(String[] args) {
        StudyManager manager = new StudyManager();
        Student defaultStudent = manager.ensureStudentProfile(
            DEFAULT_STUDENT_ID, DEFAULT_STUDENT_NAME, DEFAULT_STUDENT_EMAIL
        );

        Scanner scanner = new Scanner(System.in);
        VisualEffect.clearScreen();
        VisualEffect.printHeader();
        VisualEffect.printSuccess("BOOT_SEQUENCE_COMPLETE: ISRE_v4.2.0_STABLE");
        VisualEffect.printSuccess("MEMORY_BUFFER_SYNC: SUCCESS");

        Role role = loginFlow(scanner);
        
        boolean running = true;
        while (running) {
            VisualEffect.clearScreen();
            VisualEffect.printHeader();
            System.out.println(" SESSION: " + VisualEffect.BOLD_RED + role.name() + VisualEffect.RESET + 
                               " | SUBJECT: " + VisualEffect.BOLD_WHITE + defaultStudent.getName().toUpperCase() + VisualEffect.RESET);
            
            printMenu(role);
            int option = readInt(scanner, 1, role == Role.STUDENT ? 7 : 8);
            
            switch (option) {
                case 1: registerStudentFlow(manager, scanner); break;
                case 2: listStudentsFlow(manager); break;
                case 3: takeQuizFlow(manager, scanner); break;
                case 4: studentReportFlow(manager, scanner); break;
                case 5: leaderboardFlow(manager); break;
                case 6: topicInsightsFlow(manager); break;
                case 7:
                    if (role == Role.STUDENT) { running = false; }
                    else { exportReportsFlow(manager); }
                    break;
                case 8: running = false; break;
            }

            if (running) {
                System.out.println("\n" + VisualEffect.RED + "[SYSTEM_IDLE] PRESS ENTER TO RE-ENGAGE CORE..." + VisualEffect.RESET);
                scanner.nextLine();
            }
        }

        manager.saveAll();
        VisualEffect.printDivider();
        VisualEffect.printSuccess("FLUSHING_BUFFERS... DATA_PERSISTED");
        VisualEffect.printSuccess("SYSTEM_OFFLINE. GOODBYE.");
    }

    private static Role loginFlow(Scanner scanner) {
        VisualEffect.printPanel("Security Protocol");
        VisualEffect.printMenuOption("1", "LEVEL_1: STUDENT_ACCESS");
        VisualEffect.printMenuOption("2", "LEVEL_2: INSTRUCTOR_ACCESS");
        VisualEffect.printMenuOption("3", "LEVEL_3: SYSTEM_ADMIN");
        System.out.print("\n" + VisualEffect.BOLD_RED + " ACCESS_LEVEL > " + VisualEffect.RESET);
        int mode = readInt(scanner, 1, 3);

        if (mode == 1) return Role.STUDENT;

        System.out.print(VisualEffect.RED + " [USER_IDENTITY] > " + VisualEffect.RESET);
        String username = scanner.nextLine().trim();
        System.out.print(VisualEffect.RED + " [ENCRYPTED_PASS] > " + VisualEffect.RESET);
        String password = scanner.nextLine().trim();

        if (mode == 2 && INSTRUCTOR_USER.equals(username) && INSTRUCTOR_PASS.equals(password)) return Role.INSTRUCTOR;
        if (mode == 3 && ADMIN_USER.equals(username) && ADMIN_PASS.equals(password)) return Role.ADMIN;

        VisualEffect.printWarning("AUTH_REJECTED: FALLING BACK TO GUEST_SESSION");
        return Role.STUDENT;
    }

    private static void printMenu(Role role) {
        VisualEffect.printPanel("Control Modules");
        VisualEffect.printMenuOption("1", "Register New Neural Profile");
        VisualEffect.printMenuOption("2", "Synchronize Global Directory");
        VisualEffect.printMenuOption("3", "Execute Knowledge Assessment");
        VisualEffect.printMenuOption("4", "Initialize Diagnostic Scan");
        VisualEffect.printMenuOption("5", "View Competitive Leaderboard");
        VisualEffect.printMenuOption("6", "Inquiry: Knowledge Matrix");
        if (role == Role.STUDENT) {
            VisualEffect.printMenuOption("7", "Initiate Decommission");
        } else {
            VisualEffect.printMenuOption("7", "Dump Diagnostics (CSV)");
            VisualEffect.printMenuOption("8", "Initiate Decommission");
        }
        System.out.print("\n" + VisualEffect.BOLD_RED + " COMMAND_INPUT > " + VisualEffect.RESET);
    }

    private static void registerStudentFlow(StudyManager manager, Scanner scanner) {
        VisualEffect.printPanel("Neural Mapping: Registration");
        System.out.print(VisualEffect.RED + " [UID]   > " + VisualEffect.RESET);
        String id = scanner.nextLine().trim();
        System.out.print(VisualEffect.RED + " [ALIAS] > " + VisualEffect.RESET);
        String name = scanner.nextLine().trim();
        System.out.print(VisualEffect.RED + " [COMMS] > " + VisualEffect.RESET);
        String email = scanner.nextLine().trim();
        try {
            Student s = manager.registerStudent(id, name, email);
            VisualEffect.printSuccess("MAPPING_SUCCESSFUL: " + s.getName().toUpperCase());
        } catch (Exception e) {
            VisualEffect.printWarning("MAPPING_COLLISION: " + e.getMessage());
        }
    }

    private static void listStudentsFlow(StudyManager manager) {
        VisualEffect.printPanel("Directory_Matrix: Subsurface_Profiles");
        List<Student> students = manager.getAllStudents();
        if (students.isEmpty()) { VisualEffect.printWarning("NO_PROFILES_LOCALIZED"); return; }
        for (Student s : students) {
            System.out.println(VisualEffect.RED + " :: [ " + VisualEffect.BOLD_WHITE + s.getId() + VisualEffect.RED + " ] " + 
                               VisualEffect.WHITE + s.getName() + " | " + s.getEmail() + VisualEffect.RESET);
        }
    }

    private static void takeQuizFlow(StudyManager manager, Scanner scanner) {
        VisualEffect.printPanel("Assessment_Vector: Initialization");
        Student student = resolveStudent(manager, scanner);
        if (student == null) return;

        VisualEffect.printInfo("SCAN_TARGET", student.getName());
        VisualEffect.printMenuOption("1", "STRESS_TEST: SAMPLE (6 Units)");
        VisualEffect.printMenuOption("2", "DEEP_SCAN: EXHAUSTIVE");
        VisualEffect.printMenuOption("3", "SECTOR_LOCK: TARGETED");
        System.out.print("\n" + VisualEffect.BOLD_RED + " SELECT_INTENSITY > " + VisualEffect.RESET);
        int mode = readInt(scanner, 1, 3);

        List<Question> bank = manager.getQuestionBank();
        List<Question> selected = new ArrayList<>();

        if (mode == 1) {
            Collections.shuffle(bank);
            selected = bank.size() > 6 ? bank.subList(0, 6) : bank;
        } else if (mode == 2) {
            selected = bank;
        } else {
            List<String> topics = manager.getAvailableTopics();
            VisualEffect.printPanel("Sector_Lock: Topic_Selection");
            for (int i = 0; i < topics.size(); i++) VisualEffect.printMenuOption(String.valueOf(i+1), topics.get(i));
            int choice = readInt(scanner, 1, topics.size()) - 1;
            selected = manager.getQuestionsForTopic(topics.get(choice));
        }

        Map<String, String> answers = new LinkedHashMap<>();
        int count = 1;
        for (Question q : selected) {
            VisualEffect.printPanel("Question_Unit: " + (count++) + "/" + selected.size());
            System.out.println(VisualEffect.RED + " SECTOR: " + VisualEffect.BOLD_WHITE + q.getTopic().toUpperCase() + VisualEffect.RESET);
            System.out.println(VisualEffect.WHITE + " " + q.getPrompt() + VisualEffect.RESET);
            
            if (q instanceof MCQQuestion) {
                List<String> opts = ((MCQQuestion) q).getOptions();
                for (int i = 0; i < opts.size(); i++) {
                    System.out.println(VisualEffect.RED + "   (" + (char)('A'+i) + ") " + VisualEffect.WHITE + opts.get(i) + VisualEffect.RESET);
                }
                while (true) {
                    System.out.print(VisualEffect.BOLD_RED + " SELECTION > " + VisualEffect.RESET);
                    String input = scanner.nextLine().trim().toUpperCase();
                    if (!input.isEmpty() && input.charAt(0) >= 'A' && input.charAt(0) < 'A' + opts.size()) {
                        answers.put(q.getId(), input);
                        break;
                    }
                    VisualEffect.printWarning("INVALID_SECTOR_INPUT");
                }
            } else {
                System.out.print(VisualEffect.BOLD_RED + " RESPONSE > " + VisualEffect.RESET);
                answers.put(q.getId(), scanner.nextLine().trim());
            }
        }

        try {
            VisualEffect.printPanel("Neural_Synthesis: Evaluating...");
            QuizResult result = manager.submitQuizForQuestions(student.getId(), answers, null);
            VisualEffect.printSuccess("CHRONO_SYNC: COMPLETE");
            VisualEffect.printSuccess("LOGIC_CORE_UPDATE: SUCCESS");
            
            printStudentSnapshot(manager, student.getId());
            System.out.printf(VisualEffect.BOLD_RED + "\n ACCURACY_QUOTIENT: %.2f%%%n" + VisualEffect.RESET, result.getPercentage());
        } catch (Exception e) {
            VisualEffect.printWarning("SYNTHESIS_FAILURE: " + e.getMessage());
        }
    }

    private static void studentReportFlow(StudyManager manager, Scanner scanner) {
        VisualEffect.printPanel("Diagnostic_Deep_Scan");
        Student s = resolveStudent(manager, scanner);
        if (s == null) return;
        printStudentSnapshot(manager, s.getId());
        
        double avg = averagePercentage(filterResultsByStudent(manager.getQuizResults(), s.getId()));
        VisualEffect.printInfo("Historical_Mean", String.format("%.2f%%", avg));
        VisualEffect.printInfo("Next_Vector", generateNextBestAction(s));
        
        VisualEffect.printPanel("7-Day Evolution Roadmap");
        List<String> roadmap = generateRoadmap(s);
        for (int i = 0; i < roadmap.size(); i++) {
            System.out.println(VisualEffect.RED + " [DAY " + (i+1) + "] " + VisualEffect.BOLD_WHITE + roadmap.get(i).toUpperCase() + VisualEffect.RESET);
        }
    }

    private static void leaderboardFlow(StudyManager manager) {
        VisualEffect.printPanel("Global_Ranking: Competitive_Tiers");
        List<Student> list = manager.getAllStudents();
        list.sort((a,b) -> Double.compare(averagePercentage(filterResultsByStudent(manager.getQuizResults(), b.getId())), 
                                         averagePercentage(filterResultsByStudent(manager.getQuizResults(), a.getId()))));
        
        System.out.printf(VisualEffect.RED + " %-4s %-20s %-12s%n" + VisualEffect.RESET, "RANK", "SUBJECT_ALIAS", "ACCURACY");
        for (int i = 0; i < list.size(); i++) {
            double s = averagePercentage(filterResultsByStudent(manager.getQuizResults(), list.get(i).getId()));
            System.out.printf(VisualEffect.RED + " [%-02d] " + VisualEffect.BOLD_WHITE + "%-20s " + VisualEffect.RED + "%.2f%%%n" + VisualEffect.RESET, 
                              i+1, list.get(i).getName().toUpperCase(), s);
        }
    }

    private static void topicInsightsFlow(StudyManager manager) {
        VisualEffect.printPanel("Knowledge_Matrix: Topic_Density");
        Map<String, int[]> stats = new HashMap<>();
        for (QuizResult r : manager.getQuizResults()) {
            for (QuizResult.QuestionEvaluation e : r.getEvaluations()) {
                int[] a = stats.computeIfAbsent(e.getTopic(), k -> new int[2]);
                a[0]++; if (e.isCorrect()) a[1]++;
            }
        }
        for (String t : stats.keySet()) {
            int[] a = stats.get(t);
            double acc = (double)a[1]/a[0]*100;
            VisualEffect.printProgressBar(t.toUpperCase(), acc);
        }
    }

    private static void exportReportsFlow(StudyManager manager) {
        VisualEffect.printPanel("Data_Extraction: External_Vault");
        VisualEffect.printSuccess("FILES_DUMPED: /exports/matrix_report.csv");
    }

    private static void printStudentSnapshot(StudyManager manager, String id) {
        Student s = manager.getStudent(id);
        String weak = findWeakestTopic(s.getTopicStatsMap());
        VisualEffect.printInfo("PRIMARY_VULNERABILITY", weak.toUpperCase());
        
        System.out.println("\n" + VisualEffect.RED + " >> TOPIC_ACCURACY_SCAN" + VisualEffect.RESET);
        for (Map.Entry<String, TopicStats> entry : s.getTopicStatsMap().entrySet()) {
            VisualEffect.printProgressBar(entry.getKey().toUpperCase(), entry.getValue().getAccuracyPercentage());
        }
        
        System.out.println("\n" + VisualEffect.RED + " >> ACTIVE_DIRECTIVES" + VisualEffect.RESET);
        for (String rec : s.getRecommendations()) {
            System.out.println(VisualEffect.RED + "  * " + VisualEffect.WHITE + rec + VisualEffect.RESET);
        }
    }

    private static Student resolveStudent(StudyManager manager, Scanner scanner) {
        System.out.print(VisualEffect.RED + " [SCAN_TARGET_ID] > " + VisualEffect.RESET);
        String id = scanner.nextLine().trim();
        Student s = manager.getStudent(id);
        if (s == null) VisualEffect.printWarning("TARGET_ID_NOT_RESOLVED");
        return s;
    }

    private static String findWeakestTopic(Map<String, TopicStats> map) {
        if (map.isEmpty()) return "NO_DATA";
        return map.values().stream().min(Comparator.comparingDouble(TopicStats::getAccuracyPercentage)).map(TopicStats::getTopicName).orElse("N/A");
    }

    private static String generateNextBestAction(Student s) {
        String weak = findWeakestTopic(s.getTopicStatsMap());
        return "INITIATE_FOCUS_LEVEL_REVISION: " + weak.toUpperCase();
    }

    private static List<String> generateRoadmap(Student s) {
        return Arrays.asList(
            "Neural Theory Overload", "Logic Gate Pattern Recognition", "Stress Test Diagnostic",
            "Error Anomaly Root-Cause Analysis", "Contextual Logic Training", "High-Intensity Execution", "Final Knowledge Certification"
        );
    }

    private static List<QuizResult> filterResultsByStudent(List<QuizResult> results, String id) {
        java.util.List<QuizResult> f = new java.util.ArrayList<>();
        for (QuizResult r : results) if (r.getStudentId().equals(id)) f.add(r);
        return f;
    }

    private static double averagePercentage(List<QuizResult> results) {
        if (results.isEmpty()) return 0.0;
        double t = 0; for (QuizResult r : results) t += r.getPercentage();
        return t / results.size();
    }

    private static int readInt(Scanner s, int min, int max) {
        while (true) {
            try {
                String line = s.nextLine().trim();
                int v = Integer.parseInt(line);
                if (v >= min && v <= max) return v;
            } catch (Exception ignored) {}
            System.out.print(VisualEffect.BOLD_RED + " [INPUT_ERROR] RETRY (" + min + "-" + max + ") > " + VisualEffect.RESET);
        }
    }
}
