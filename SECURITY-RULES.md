# Security Rules (Updated)

This document defines enforced security and safety constraints.

## Access Control

- Student mode: basic learning features
- Instructor/Admin modes: privileged reporting/export features
- invalid credentials fall back to Student mode

Current credentials (demo-only):

- Instructor: `instructor` / `isre@123`
- Admin: `admin` / `isre@admin`

## Input Validation

- student name and ID cannot be empty
- email cannot be empty
- quiz answers must match expected format
- invalid question IDs must throw controlled exceptions
- menu input must stay within valid option ranges

## Data Integrity

- student IDs must be unique
- quiz results must belong to an existing student
- topic accuracy must remain within 0-100
- score aggregation must not exceed computed bounds

## File and Persistence Safety

- missing data files must use fallback defaults
- buffered streams required for file I/O
- corrupted data should be handled gracefully
- exports must be written to controlled `exports/` directory

## Thread Safety

- question evaluation uses bounded thread pools
- shared mutable state must be synchronized or protected collections
- concurrent writes must avoid corruption of student/topic state

## Error Handling

- invalid answers -> `InvalidAnswerException`
- invalid question IDs -> `InvalidQuestionException`
- duplicate student IDs -> `DuplicateStudentException`
- user-facing flows should show readable error messages

## Operational Recommendations

- rotate/override demo credentials before production usage
- add password masking and credential hashing for hardened deployments
- add audit logging for admin/instructor actions
