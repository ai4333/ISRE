# Project Requirements (Updated)

## Functional Requirements

The system must be able to:

1. register and manage student profiles
2. support role-based login modes (Student, Instructor, Admin)
3. allow students to attempt quizzes in multiple modes
4. evaluate answers concurrently
5. calculate base and weighted scores
6. track topic performance and attempt history
7. identify weak topics and generate recommendations
8. compute readiness analytics and next-best action
9. generate a 7-day personalized study roadmap
10. persist data and load it on restart
11. export instructor/admin reports to CSV

## Non-Functional Requirements

### Performance
- must support multithreaded question evaluation
- should remain responsive in interactive terminal flows

### Scalability
- should support multiple students and increasing quiz records
- question bank should scale to more topics without architecture changes

### Reliability
- must recover from missing/corrupt serialized files safely
- must validate user inputs and invalid menu selections

### Maintainability
- modular package boundaries
- clear separation of UI, domain, engine, rules, and storage

### Usability
- clear terminal UX with themed output
- progress feedback during long quiz flows

### Security
- role-based access gates for privileged features (exports)
- strong input validation and controlled error handling

## Technology Requirements

- Language: Java
- Java Version: 11+
- Runtime tested: JDK 17 (Temurin)
- Persistence: file-based serialization (`.dat`)
- Data export: CSV
