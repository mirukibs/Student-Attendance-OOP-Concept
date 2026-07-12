# Step 4 - Implementation Guidelines: How to build the system

## Objectives
- Provide a clear implementation path for developers.
- Define class dependency chains for compilation.
- Establish object instantiation responsibilities (lifecycle).
- Detail the console UI flow and user interactions.

## 1. Class Dependency Chain (Implementation Order)

To avoid compilation errors due to missing dependencies, implement the classes in the following order:

1. `AttendanceStatus` (Enum)
2. `Person` (Abstract)
3. `Student` and `Instructor` (Inherit from Person)
4. `Course` (Depends on Student)
5. `CourseSession` (Depends on Course)
6. `Attendance` (Depends on Student, CourseSession, and AttendanceStatus)
7. `Menu` (UI layer)
8. `Main` (Application entry point)

---

## 2. Runtime Object Lifecycle (Instantiation Ownership)

The following defines which classes are responsible for instantiating objects during runtime execution:

- **`Main`**: 
  - Prompts the user to register their `Instructor` profile on startup.
  - Instantiates the initial mock data (in-memory storage) for `Student` objects, as students are assumed to exist before the system is used.
  - Instantiates the `Menu` object to start the application loop, giving it access to the registered `Instructor`.
- **`Menu`**: 
  - Instantiates `Course` objects based on user input.
- **`Course`**: 
  - Instantiates `CourseSession` objects via `createCourseSession()`.
- **`CourseSession`**: 
  - Instantiates `Attendance` objects via `recordAttendance()`.

*Note: Use standard in-memory storage (e.g., `List` or `Map`) within `Main` or `Menu` to hold the collections of available courses and the pre-seeded students.*

---

## 3. UI Navigation Flow

The application will use a text-based console interface utilizing the standard Java `Scanner` class for input and `System.out.println` for output. 

### 3.1 Startup Flow (Instructor Registration)

Before displaying the main menu, the system prompts the user (the instructor) to set up their profile:

*   **System:** "Welcome! Please register your Instructor profile."
*   **System:** Prompts "Enter First Name: ", "Enter Last Name: ", "Enter Employee ID: "
*   **User:** Inputs details.
*   **System:** Instantiates the `Instructor` object and saves it in memory for the session.

### 3.2 Main Menu

The entry point will display the following options in a loop until the user chooses to exit:

```text
--- Student Attendance Management System ---
1. Register a new Course
2. View all Courses
3. Enroll Student in a Course
4. Create a Course Session
5. Record Attendance for a Session
6. View Course Students
7. View Student Attendance History
0. Exit
Please select an option: 
```

### 3.3 Detailed Flows

**1. Register a new Course**
*   **System:** Prompts "Enter Course Code: "
*   **User:** Inputs course code.
*   **System:** Prompts "Enter Course Name: "
*   **User:** Inputs course name.
*   **System:** Instantiates a new `Course`, automatically assigning the registered `Instructor` to it, and adds it to the in-memory list. Prints "Course successfully registered."

**2. View all Courses**
*   **System:** Iterates through the list of courses and prints their code and name.

**3. Enroll Student in a Course**
*   **System:** Displays available courses. Prompts "Enter Course Code to select: "
*   **User:** Inputs course code.
*   **System:** Prompts "Enter Student Registration Number to enroll: "
*   **User:** Inputs registration number.
*   **System:** Locates the `Student` from the pre-seeded in-memory list and calls `course.enrollStudent(student)`. Prints "Student enrolled successfully."

**4. Create a Course Session**
*   **System:** Displays available courses. Prompts "Enter Course Code to select: "
*   **User:** Inputs course code.
*   **System:** Prompts "Enter Date (YYYY-MM-DD): ", "Enter Start Time (HH:MM): "
*   **User:** Inputs date and time.
*   **System:** Prompts "Enter Venue (or leave blank for TBD): "
*   **User:** Inputs venue or presses Enter.
*   **System:** Calls the appropriate overloaded `course.createCourseSession(...)` method depending on whether a venue was provided. Prints "Session created successfully."

**5. Record Attendance for a Session**
*   **System:** Displays available courses. Prompts "Enter Course Code to select: "
*   **User:** Inputs course code.
*   **System:** Displays available sessions for the selected course. Prompts "Select Session by Date/Time: "
*   **User:** Selects the session.
*   **System:** Retrieves enrolled students for the course. For each student, prompts: "Is [Student Name] Present? (Y/N): "
*   **User:** Inputs 'Y' or 'N'.
*   **System:** Calls `session.recordAttendance(student, status)`. Prints "Attendance recorded successfully."

**6. View Course Students**
*   **System:** Displays available courses. Prompts "Enter Course Code to select: "
*   **User:** Inputs course code.
*   **System:** Iterates through `course.getStudents()` and prints student details.

**7. View Student Attendance History**
*   **System:** Displays available courses. Prompts "Enter Course Code to select: "
*   **User:** Inputs course code.
*   **System:** Displays students enrolled in the course. Prompts "Enter Student Registration Number: "
*   **User:** Inputs registration number.
*   **System:** Calculates and prints the attendance percentage using `student.calculateAttendancePercentage(course)`, and lists individual session attendance statuses.

**0. Exit**
*   **System:** Prints "Exiting system. Goodbye!" and terminates the program.
