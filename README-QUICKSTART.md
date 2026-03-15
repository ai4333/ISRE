# Quick Start Guide

Run ISRE in under 2 minutes.

## 1) Requirements

- Java JDK 11+
- Terminal (PowerShell, CMD, Git Bash) or IDE

## 2) Compile

Inside `ISRE`:

```bash
javac */*.java
```

If `javac` is not found:

```bash
"/c/Program Files/Eclipse Adoptium/jdk-17.0.18.8-hotspot/bin/javac.exe" */*.java
```

## 3) Run

```bash
java main.StudyPlannerApp
```

If `java` is not found:

```bash
"/c/Program Files/Eclipse Adoptium/jdk-17.0.18.8-hotspot/bin/java.exe" main.StudyPlannerApp
```

## 4) Login Modes

- Student -> no credentials
- Instructor -> `instructor` / `isre@123`
- Admin -> `admin` / `isre@admin`

## 5) Recommended Demo Path

1. Login as Student
2. Select `OpenCode Neon` theme and `Comfortable` density
3. Register student (optional)
4. Take adaptive quiz -> `Full` + `Mixed`
5. View student report
6. Open leaderboard + topic insights
7. Exit and rerun to verify persistence

## 6) Output Example

`Student: Nikhil`

`Weak Topic: Graph Traversal`

`Recommendation: Practice BFS problems`

## 7) Files Created

- `students.dat`
- `quiz_results.dat`
- `recommendations.dat`
- `topics.dat`

Instructor/Admin export files:

- `exports/leaderboard_<timestamp>.csv`
- `exports/topic_insights_<timestamp>.csv`
