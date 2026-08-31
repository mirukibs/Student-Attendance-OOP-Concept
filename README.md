# Student Attendance Management System

This repository contains the design artifacts and implementation setup for the **Student Attendance Management System** console application. The project is designed to help instructors register their profile, enroll students in courses, create course sessions, and efficiently record daily attendance.

## 📂 Project Structure

The project is divided into two main sections:

1. **`Docs/`**: Contains the full lifecycle of the software design.
   * `Step 1 - Requirement Engineering and Domain Discovery.md`: System objectives, domain rules, and scope.
   * `Step 2 - System Modelling.md`: Use cases and natural language models.
   * `Step 3 - Object-Oriented Design.md`: OOP principles (Encapsulation, Inheritance, Polymorphism, etc.) and responsibility assignment.
   * `Step 4 - Implementation Guidelines.md`: The exact blueprint for the Java implementation, including Dependency Chains, Object Lifecycle, and UI flow.
   * `*.puml`: PlantUML source files for conceptual and detailed class/use-case diagrams.

2. **`Attendance Management/`**: The Java source code directory.
   * Developed using standard Java and the `Scanner` class for interactive CLI inputs.
   * `src/`: Contains the Java source files (`Models`, `UI`, and `Main.java` entry point).

## 🚀 Getting Started

### Prerequisites
- **Java Development Kit (JDK)**: Ensure you have JDK 11 or higher installed on your machine.
- **IDE (Recommended)**: Visual Studio Code with the "Extension Pack for Java" installed, or IntelliJ IDEA / Eclipse.

### Running the Application (VS Code)
1. Open the folder `Attendance Management` in Visual Studio Code.
2. Navigate to `src/Main.java`.
3. Click the **Run** button above the `main` method, or press `F5` to start debugging, or *Right Click* to access the editor menu the click **Run Java**.
4. Interact with the application via the integrated terminal.

### Running via Terminal
Alternatively, you can compile and run directly from the command line:

```bash
cd "Attendance Management/src"
javac Models/* UI/* Main.java
java Main.java
```

## 🚀 New Contribution Added
This contribution is now documented in the project README and includes the following new functionality:

- Registered new students from the application menu
- Added a `View all Students` option
- Enabled student enrollment into courses via registration number
- Added persistent storage for students in `data/students.csv`
- Automatically loads saved students on startup and saves them on exit

## ✅ Contribution: Student Registration and Persistence
This project now includes a new contribution that adds:
- Student registration from the application menu
- A new `View all Students` menu item
- Student enrollment into courses using registration numbers
- Persistent storage for registered students in `data/students.csv`
- Automatic loading of saved students at startup and saving on exit

## 🧠 Object-Oriented Concepts Implemented
The design models and subsequent implementation demonstrate:
- **Encapsulation**: Using `private` instance variables accessed via getters/setters.
- **Inheritance**: `Student` and `Instructor` classes inheriting from the abstract `Person` superclass.
- **Polymorphism**:
  - *Overriding*: E.g., `displayInformation()` in subclasses.
  - *Overloading*: `Course.createCourseSession()` and `CourseSession` constructors.
- **Composition/Aggregation**: A `Course` *contains* `CourseSession`s (Composition), and *aggregates* `Student`s.
- **Abstract Classes**: The `Person` class serves as the abstract parent.
