# Step 1 – Requirements Engineering: What problem are we solving?

## Objectives
- Understanding the project domain
- Setting up the project scope

## Notes
Problem observed:
> Universities commonly rely on paper-based attendance registers. This process is time-consuming, error-prone, and makes it difficult to maintain accurate attendance records or analyze student attendance over time. An automated attendance management system is therefore required to efficiently record, manage, and retrieve attendance information for students across different courses.

System objectives:
1. Record student attendance for course sessions.
2. Maintain attendance history for every student.
3. Manage student enrollment in courses.
4. Manage course sessions.
5. Calculate student attendance percentages.
6. Provide instructors with quick access to attendance information.

Project scope:
> The Student Attendance Management System is intended for use by instructors to manage attendance records for university courses. The system supports course registration, student enrollment, creation of course sessions, attendance recording, attendance history viewing, and attendance percentage calculation. The system does not include student admission, authentication, grading, timetable management, or database persistence.

Domain description and business rules:
1. Person - Abstract
2. Student - Entity
    - A student **enrolls in one or more courses.**
    - Students must exist before they can be enrolled into courses.
    - A student cannot have attendance recorded for a course they are not enrolled in.
3. Instructor - Entity
    - An instructor **teaches one or more courses.**
    - The program user acts as the instructor and must register their profile on startup.
    - Only the instructor assigned to a course may record attendance for that course.
4. Course - Entity
    - A course is **taught by one instructor** and **has many enrolled students.**
    - A course is conducted through one or more course sessions.
5. Course_Session - Entity
    - A course session represents a **single meeting of a course** on a specific date.
    - Attendance is recorded **during a course session.**
    - Every course session belongs to exactly one course.
6. Attendance - Entity
    - Attendance records whether a student was **present or absent** during a particular course session.
    - Every attendance record belongs to one student.
    - Every attendance record belongs to one course session.
    - A student can have only one attendance record per course session.
    - Attendance cannot be recorded more than once for the same student in the same course session.
7. Attendance_Status - Enum {PRESENT, ABSENT}