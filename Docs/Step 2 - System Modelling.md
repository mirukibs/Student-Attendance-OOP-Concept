# Step 2 - System Modelling: What does the problem domain look like?

## Objectives
- Model the domain using natural language
- Translate natural language into UML diagrams

## Notes
**Use cases:**
- Actor: Instructor
	1. Register instructor profile
	2. Enroll student
	2. Record attendance
	3. View student attendance history
	4. Register course
	5. Create course session
	6. Calculate attendance percentage
	7. View course students

![Conceptual Use Case Diagram](<../out/Docs/Conceptual use case diagram/Conceptual Use Case Diagram.svg>)

**Use case flow:**
1. Register instructor profile
    1. System prompts the user to register as an instructor on startup.
    2. Instructor inputs their employee ID, first name, last name, and email.
    3. System records the instructor profile and proceeds to the main menu.
2. Record attendance
    1. Instructor selects a course
    2. System displays available course session
    3. Instructor selects a course session
    4. System displays enrolled students
    5. Instructor selects a student
    6. Instructor marks the student either as either present or absent
    7. System records the attendance
    8. System confirms successful attendance recording
2. Enroll student
    1. System displays available courses
    2. Instructor selects a course
    3. System displays the student enrollment form.
    4. Instructor inputs a student's registration number
    5. System displays the student's details
    6. Instructor confirms enrollment of student
    7. System records the student to the course
    8. System confirms successful student enrollment
3. View student attendance history
    1. System displays available courses
    2. Instructor selects a course
    3. System displays enrolled students
    4. Instructor selects a student
    5. System displays the student's attendance history and attendance percentage.
4. Register course
    1. Instructor selects Register Course
    2. System displays the course registration form.
    3. Instructor enters the course details
    4. System records the course
    5. System confirms successful course registration
5. Create course session
    1. Instructor selects a course
    2. System displays the course session creation form.
    3. Instructor enters the course session details
    4. System records the newly created course session
    5. System confirms successful course session registration
6. View course students
    1. Instructor selects a course.
    2. System displays available functions.
    3. Instructor selects View Course Students.
    4. System displays the enrolled students.
7. View student attendance percentage
    1. Instructor selects a student enrolled in a course.
    2. System retrieves the student's attendance records.
    3. System calculates the student's attendance percentage.
    4. System displays the attendance percentage.

**Entities:**
1. Person (abstract):
    - first_name
    - last_name
    - email
2. Student:
    - registration_number
3. Instructor:
    - employee_id
4. Course:
    - course_code
    - course_name
5. Course_Session
    - session_date
    - session_venue
    - start_time
6. Attendance
    - status {Present, Absent}
7. Attendance_Status (Enum)
    - Present
    - Absent

**Entity relationships:**
1. Student --- Course : Many-to-Many
2. Course --- Course_Session : One-to-Many
3. Course_Session --- Attendance : One-to-Many
4. Student --- Attendance : One-to-Many
5. Instructor --- Course : One-to-Many

![Conceptual Class Diagram](<../out/Docs/Conceptual class diagram/Conceptual Class Diagram.svg>)