# Intelligent Study Recommendation Engine (ISRE)

Enterprise-style, rule-driven academic assistant in Java.

ISRE analyzes quiz performance, identifies weak areas, generates recommendations, and persists learning history across sessions.

## Why This Project Exists

Traditional study systems store scores but do not guide next actions.

ISRE solves this by combining:

- performance analytics per topic
- rule-based reasoning for recommendations
- adaptive quiz experiences
- persistent longitudinal learning history

## Current Capabilities

### 1) Enterprise CLI UX
- color-themed terminal interface
- structured panels, status badges, and progress bars
- clean dashboards for leaderboard and topic insights
- startup theme selector (OpenCode Neon / Enterprise Minimal)
- layout density selector (Compact / Comfortable)
- startup boot animation and card-style report blocks

### 2) Student and Access Management
- register multiple students
- persistent profile loading/saving
- role-based login modes:
  - Student (no credentials)
  - Instructor (`instructor` / `isre@123`)
  - Admin (`admin` / `isre@admin`)

### 3) Adaptive Quiz Engine
- multithreaded evaluation via worker tasks
- quiz modes:
  - Quick (prioritizes weak topic)
  - Full (entire bank)
  - Topic Focus (selected topic)
- difficulty filters:
  - Easy / Medium / Hard / Mixed
- weighted scoring based on difficulty

### 4) Large Topic Coverage
Question bank now includes these topic domains:

- Binary Search
- Recursion
- Graph Traversal
- Dynamic Programming
- Object Oriented Programming
- Collections
- Concurrency
- Sorting
- Databases
- System Design
- Security
- DevOps
- Testing
- Operating Systems
- Computer Networks

### 5) Performance Intelligence
- track attempts and accuracy per topic
- maintain full attempt history
- detect weakest topic
- compute AI Readiness Score (0-100)
- classify risk level (High/Medium/Low)
- produce Next Best Action
- generate a 7-day personalized study roadmap

### 6) Recommendation Engine
- rule + inference architecture (`Rule`, `KnowledgeBase`, `InferenceEngine`)
- threshold-based personalized guidance
- primary recommendation output example:
  - `Student: Nikhil`
  - `Weak Topic: Graph Traversal`
  - `Recommendation: Practice BFS problems`

### 7) Analytics + Export
- leaderboard ranked by average performance
- topic insight dashboard (attempts/correct/accuracy)
- Instructor/Admin CSV exports:
  - `exports/leaderboard_<timestamp>.csv`
  - `exports/topic_insights_<timestamp>.csv`

## Architecture

Flow:

User -> Study Manager -> Quiz Engine -> Performance Tracking -> Recommendation Engine -> File Storage

Key packages:

- `main/` -> app entry, orchestration, terminal UX
- `models/` -> user/question domain model
- `engine/` -> quiz + recommendation orchestration
- `analytics/` -> result and performance objects
- `rules/` -> inference and rule definitions
- `storage/` -> serialization and persistence
- `exceptions/` -> validation exceptions

## Data Persistence

Automatically generated and reused:

- `students.dat`
- `quiz_results.dat`
- `recommendations.dat`
- `topics.dat`

## Build and Run

From `ISRE` directory:

```bash
javac */*.java
java main.StudyPlannerApp
```

If your shell cannot resolve Java in PATH (common in Git Bash):

```bash
"/c/Program Files/Eclipse Adoptium/jdk-17.0.18.8-hotspot/bin/javac.exe" */*.java
"/c/Program Files/Eclipse Adoptium/jdk-17.0.18.8-hotspot/bin/java.exe" main.StudyPlannerApp
```

## Menu (Current)

Student mode:

1. Register student
2. List students
3. Take adaptive quiz
4. View student report
5. Leaderboard
6. Topic insights
7. Exit

Instructor/Admin mode adds:

7. Export reports (CSV)
8. Exit

## Enterprise/Futuristic Features Implemented

- role-based access paths
- adaptive difficulty and weighted scoring
- weak-topic prioritization
- readiness scoring and risk segmentation
- actionable 7-day roadmap generation
- operational report export workflow

## Status

- implementation: complete
- compile: passing
- runtime: passing
- persistence: passing
- interactive UX: passing
- export workflows: passing
