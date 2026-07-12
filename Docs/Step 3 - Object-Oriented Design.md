# Step 3 - Detailed Object-Oriented Design: How will we organize the software to solve that problem?

## Objectives

* Assign responsibilities to domain entities.
* Apply object-oriented design principles.
* Refine the conceptual model into an implementable software design.
* Define class attributes, methods, constructors, and relationships.
* Prepare the system for implementation.

## Notes

### Responsibility Assignment

Responsibilities were derived directly from the system use cases using the principle that **behavior belongs to the object that owns the information required to perform that behavior.**

| Use Case                        | Responsible Class | Responsibility                                                                 |
| ------------------------------- | ----------------- | ------------------------------------------------------------------------------ |
| Register Course                 | Course            | Create and represent a course.                                                 |
| Enroll Student                  | Course            | Manage enrolled students.                                                      |
| Create Course Session           | Course            | Create and maintain course sessions.                                           |
| Record Attendance               | CourseSession     | Record attendance for students attending a specific session.                   |
| View Course Students            | Course            | Provide access to enrolled students.                                           |
| View Student Attendance History | Student           | Calculate and expose attendance history through associated attendance records. |
| Calculate Attendance Percentage | Student           | Calculate attendance percentage for a selected course.                         |

---

### Object-Oriented Design Decisions

The following object-oriented concepts were incorporated into the system design.

#### Abstraction

A common abstract class (`Person`) captures information shared by both students and instructors.

#### Inheritance

`Student` and `Instructor` inherit from `Person`, eliminating duplicated attributes.

#### Encapsulation

All attributes are private and accessed through public methods, preserving object integrity.

#### Polymorphism

`displayInformation()` is declared abstract in `Person` and overridden by both `Student` and `Instructor`.

#### Method Overloading

The `Course` class overloads the `createCourseSession()` method to allow creating a session with a specified venue or with a default "TBD" venue. The `CourseSession` constructor is identically overloaded to support this.

#### Composition

* A `Course` owns one or more `CourseSession` objects.
* A `CourseSession` owns multiple `Attendance` records.

The lifetime of these objects depends on their parent objects.

#### Aggregation

Students exist independently of courses. Enrollment is represented through aggregation because students continue to exist even if removed from a course.

---

### Class Responsibilities

#### Person

Represents the common characteristics shared by all people within the system.

#### Student

Represents a university student and provides attendance-related calculations.

#### Instructor

Represents the instructor responsible for teaching courses.

#### Course

Maintains enrolled students and manages course sessions.

#### CourseSession

Represents an individual meeting of a course and records attendance for that session.

#### Attendance

Represents the attendance status of one student during one course session.

---

### Business Rules Implemented During Design

The detailed design introduces several behavioral rules that guide implementation.

1. A student must be enrolled in a course before attendance can be recorded.
2. A student may have only one attendance record per course session.
3. Attendance records are created exclusively through `CourseSession.recordAttendance()`.
4. Attendance percentage is calculated using the number of attended sessions divided by the total number of course sessions for the selected course.
5. Every course session belongs to exactly one course.
6. Attendance records belong to exactly one student and one course session.

---

### Implementation Notes

The detailed class diagram serves as the implementation blueprint.

During implementation:

* Constructors initialize all mandatory object state.
* `Course.createCourseSession()` is responsible for creating and storing new course sessions.
* `Course.enrollStudent()` manages student enrollment.
* `CourseSession.recordAttendance()` validates business rules before creating attendance records.
* Attendance percentage is computed dynamically from attendance records rather than stored.
* Students are assumed to exist before enrollment; therefore, student registration is outside the system scope.
* The system starts by prompting the user to register their `Instructor` profile, which is then assigned to all subsequently registered courses.

---

### Detailed Class Diagram

![Detailed Class Diagram](<../out/Docs/Detailed class diagram/Detailed Class Diagram.svg>)
