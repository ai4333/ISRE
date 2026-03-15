# System Architecture (Updated)

ISRE uses a modular layered architecture for enterprise-grade CLI operation.

## High-Level Flow

User Session
-> Terminal UI Layer
-> Access Control
-> Study Manager Orchestration
-> Quiz / Analytics / Recommendation Engines
-> Storage + Export

## Layer Breakdown

### 1) Terminal UI Layer

Responsibilities:

- theme selection (OpenCode Neon / Enterprise Minimal)
- density selection (Compact / Comfortable)
- structured screen rendering (sections, cards, progress bars)

Key class:

- `main/TerminalUi.java`

### 2) Session and Access Layer

Responsibilities:

- role selection and credential checks
- role-based command visibility

Roles:

- Student
- Instructor
- Admin

Key class:

- `main/StudyPlannerApp.java`

### 3) Orchestration Layer

Responsibilities:

- coordinate student operations and quiz submissions
- update persistence and recommendation outputs

Key class:

- `main/StudyManager.java`

### 4) Quiz Engine Layer

Responsibilities:

- question bank management
- adaptive quiz selection (Quick, Full, Topic Focus)
- difficulty filtering
- multithreaded answer evaluation

Key classes:

- `engine/QuizEngine.java`
- `engine/QuizEvaluator.java`

### 5) Analytics Layer

Responsibilities:

- quiz result aggregation
- topic accuracy tracking
- attempt history maintenance
- weighted score support
- readiness and trend metrics support

Key classes:

- `analytics/QuizResult.java`
- `analytics/TopicStats.java`
- `analytics/PerformanceRecord.java`
- `analytics/AttemptHistory.java`

### 6) Recommendation and Rule Layer

Responsibilities:

- apply inference rules over topic stats
- generate personalized recommendations

Key classes:

- `rules/Rule.java`
- `rules/KnowledgeBase.java`
- `rules/InferenceEngine.java`
- `engine/RecommendationEngine.java`

### 7) Domain Model Layer

Responsibilities:

- user and student abstractions
- question polymorphism and validation

Key classes:

- `models/User.java`, `models/Student.java`, `models/Instructor.java`
- `models/Question.java`, `models/MCQQuestion.java`, `models/CodingQuestion.java`, `models/TrueFalseQuestion.java`

### 8) Storage and Export Layer

Responsibilities:

- serialize and load system state (`.dat`)
- export operational analytics to CSV

Key class:

- `storage/FileManager.java`

Persistent files:

- `students.dat`
- `quiz_results.dat`
- `recommendations.dat`
- `topics.dat`

Export files:

- `exports/leaderboard_<timestamp>.csv`
- `exports/topic_insights_<timestamp>.csv`
