# ISRE Quick Start

This guide explains how the project works and how to run it end to end.

## What This Project Does

ISRE (Intelligent Study Recommendation Engine) is a rule-based academic assistant.

Flow:

1. Student attempts quiz
2. System evaluates answers
3. Topic performance is updated
4. Rule engine generates recommendations
5. Data is saved to `.dat` files

The app now runs in interactive menu mode.

## Project Structure (Important Packages)

- `main/` -> app entry and orchestration
  - `StudyPlannerApp.java`
  - `StudyManager.java`
- `models/` -> core domain classes (Student, Question types, User)
- `engine/` -> quiz + recommendation engines
- `analytics/` -> performance tracking and quiz result objects
- `rules/` -> rule definitions and inference logic
- `storage/` -> file serialization/deserialization
- `exceptions/` -> custom validation/runtime exceptions

## Requirements

- Java JDK 11+ (JDK 17 installed and used in this project)

## Build and Run

From `ISRE` directory:

```bash
javac */*.java
java main.StudyPlannerApp
```

If Git Bash does not detect `java`/`javac`, use full paths:

```bash
"/c/Program Files/Eclipse Adoptium/jdk-17.0.18.8-hotspot/bin/javac.exe" */*.java
"/c/Program Files/Eclipse Adoptium/jdk-17.0.18.8-hotspot/bin/java.exe" main.StudyPlannerApp
```

## Expected Output (Example)

The app prints a section like:

- `Student: Nikhil`
- `Weak Topic: Graph Traversal`
- `Recommendation: Practice BFS problems`

It also prints topic accuracy, mastered topics, and full recommendation list.

## Interactive Menu

When app starts, you can choose:

1. Register student
2. List students
3. Take adaptive quiz (quick/full/topic focus)
4. View student report
5. Leaderboard
6. Topic insights
7. Exit (Student mode)
8. Export reports (CSV) and Exit (Instructor/Admin mode)

`Full + Mixed` is the long enterprise benchmark (24 questions).

Startup UX options:

- theme: OpenCode Neon or Enterprise Minimal
- density: Compact or Comfortable

## Login Modes

- Student mode: no credentials required
- Instructor mode:
  - username: `instructor`
  - password: `isre@123`
- Admin mode:
  - username: `admin`
  - password: `isre@admin`

## Persistence Files

These files are auto-created in the project root after running:

- `students.dat`
- `quiz_results.dat`
- `recommendations.dat`
- `topics.dat`

## How to Confirm Everything Is Functional

Use this checklist:

1. Compile command succeeds with no errors
2. Run command starts and prints student output
3. Recommendation block appears in output
4. `.dat` files exist after run
5. Re-run still works and loads saved students

If all 5 pass, the project is functional.

## Current Status

- Full system implementation is completed
- Build and run are successful
- Rule engine, concurrency, and persistence are working
- Enterprise-style terminal UX, adaptive quiz modes, leaderboard, and topic analytics are working
- Extended topic coverage and futuristic report intelligence are working
