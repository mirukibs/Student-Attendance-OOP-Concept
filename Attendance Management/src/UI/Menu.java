package UI;

import Models.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {

    private Scanner scanner;
    private Instructor instructor;
    private List<Student> allStudents;
    private List<Course> courses;

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

    // Menu holds the live in-memory state for the session: the shared
    // scanner, the instructor running the system, all seeded students,

    public Menu(Scanner scanner, Instructor instructor, List<Student> allStudents) {
        this.scanner = scanner;
        this.instructor = instructor;
        this.allStudents = allStudents;
        this.courses = new ArrayList<>();
    }

    // Main application loop. Keeps showing the menu and dispatching to
    // the matching handler until the user chooses to exit (0).
    public void run() {
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Please select an option: ");

            switch (choice) {
                case 1:
                    registerCourse();
                    break;
                case 2:
                    viewAllCourses();
                    break;
                case 3:
                    registerStudent();
                    break;
                case 4:
                    viewAllStudents();
                    break;
                case 5:
                    enrollStudentInCourse();
                    break;
                case 6:
                    createCourseSession();
                    break;
                case 7:
                    recordAttendanceForSession();
                    break;
                case 8:
                    viewCourseStudents();
                    break;
                case 9:
                    viewStudentAttendanceHistory();
                    break;
                case 0:
                    System.out.println("\nExiting system. Goodbye!");
                    running = false;
                    continue; // Skip the pause
                default:
                    System.out.println("\n[ERROR] Invalid option, please try again.");
            }
            pause();
        }
        scanner.close();
    }

    // Prints the menu options shown on every loop iteration.
    private void printMainMenu() {
        System.out.println("\n========================================");
        System.out.println("               MAIN MENU                ");
        System.out.println("========================================");
        System.out.println("1. Register a new Course");
        System.out.println("2. View all Courses");
        System.out.println("3. Register a new Student");
        System.out.println("4. View all Students");
        System.out.println("5. Enroll Student in a Course");
        System.out.println("6. Create a Course Session");
        System.out.println("7. Record Attendance for a Session");
        System.out.println("8. View Course Students");
        System.out.println("9. View Student Attendance History");
        System.out.println("0. Exit");
        System.out.println("----------------------------------------");
    }

    // 1. Register a new Course

    private void registerCourse() {
        System.out.println("\n--- Register a New Course ---");
        String courseCode = readLine("Enter Course Code: ");
        String courseName = readLine("Enter Course Name: ");
        Course course = new Course(courseCode, courseName, instructor);
        courses.add(course);
        System.out.println("\n[SUCCESS] Course successfully registered.");
    }

    // 2. View all Courses

    private void viewAllCourses() {
        System.out.println("\n--- All Registered Courses ---");
        if (courses.isEmpty()) {
            System.out.println("No courses registered yet.");
            return;
        }
        for (Course course : courses) {
            System.out.println(course.getCourseCode() + " - " + course.getCourseName());
        }
    }

    // 3. Register a new Student

    private void registerStudent() {
        System.out.println("\n--- Register a New Student ---");
        String firstName = readNonEmptyLine("Enter First Name: ");
        String lastName = readNonEmptyLine("Enter Last Name: ");
        String email = readNonEmptyLine("Enter Email: ");
        String registrationNumber = readNonEmptyLine("Enter Registration Number: ");

        if (findStudentByRegNumber(registrationNumber) != null) {
            System.out.println("A student already exists with that registration number.");
            return;
        }

        Student student = new Student(firstName, lastName, email, registrationNumber);
        allStudents.add(student);
        System.out.println("\n[SUCCESS] Student registered successfully.");
    }

    // 4. View all Students

    private void viewAllStudents() {
        System.out.println("\n--- All Registered Students ---");
        if (allStudents.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }
        for (Student student : allStudents) {
            student.displayInformation();
        }
    }

    // 5. Enroll Student in a Course

    private void enrollStudentInCourse() {
        System.out.println("\n--- Enroll Student in a Course ---");
        printAvailableStudents();
        if (allStudents.isEmpty()) {
            System.out.println("No students available for enrollment.");
            return;
        }

        Course course = selectCourseByCode();
        if (course == null)
            return;

        String regNumber = readLine("Enter Student Registration Number to enroll: ");
        Student student = findStudentByRegNumber(regNumber);
        if (student == null) {
            System.out.println("No student found with that registration number.");
            return;
        }

        course.enrollStudent(student);
        System.out.println("\n[SUCCESS] Student enrolled successfully.");
    }

    // 4. Create a Course Session

    private void createCourseSession() {
        System.out.println("\n--- Create a Course Session ---");
        Course course = selectCourseByCode();
        if (course == null)
            return;

        LocalDate date = readDate("Enter Date (YYYY-MM-DD): ");
        if (date == null)
            return;

        LocalTime time = readTime("Enter Start Time (HH:MM): ");
        if (time == null)
            return;

        String venue = readLine("Enter Venue (or leave blank for TBD): ");

        if (venue == null || venue.trim().isEmpty()) {
            course.createCourseSession(date, time); // overload without venue
        } else {
            course.createCourseSession(venue, date, time); // overload with venue
        }
        System.out.println("\n[SUCCESS] Session created successfully.");
    }

    // 5. Record Attendance for a Session

    private void recordAttendanceForSession() {
        System.out.println("\n--- Record Attendance ---");
        Course course = selectCourseByCode();
        if (course == null)
            return;

        CourseSession session = selectSession(course);
        if (session == null)
            return;

        if (course.getStudents().isEmpty()) {
            System.out.println("No students enrolled in this course.");
            return;
        }

        for (Student student : course.getStudents()) {
            String response = readLine("Is " + student.getFullName() + " Present? (Y/N): ");
            AttendanceStatus status = response.trim().equalsIgnoreCase("Y")
                    ? AttendanceStatus.PRESENT
                    : AttendanceStatus.ABSENT;
            session.recordAttendance(student, status);
        }
        System.out.println("\n[SUCCESS] Attendance recorded successfully.");
    }

    // 6. View Course Students

    private void viewCourseStudents() {
        System.out.println("\n--- View Enrolled Students ---");
        Course course = selectCourseByCode();
        if (course == null)
            return;

        if (course.getStudents().isEmpty()) {
            System.out.println("No students enrolled in this course.");
            return;
        }
        for (Student student : course.getStudents()) {
            student.displayInformation();
        }
    }

    // 7. View Student Attendance History

    private void viewStudentAttendanceHistory() {
        System.out.println("\n--- View Student Attendance History ---");
        Course course = selectCourseByCode();
        if (course == null)
            return;

        if (course.getStudents().isEmpty()) {
            System.out.println("No students enrolled in this course.");
            return;
        }
        for (Student student : course.getStudents()) {
            System.out.println(student.getRegistrationNumber() + " - " + student.getFullName());
        }

        String regNumber = readLine("Enter Student Registration Number: ");
        Student student = findStudentInCourse(course, regNumber);
        if (student == null) {
            System.out.println("No enrolled student found with that registration number.");
            return;
        }

        double percentage = student.calculateAttendancePercentage(course);
        System.out.printf("Attendance percentage for %s in %s: %.2f%%%n",
                student.getFullName(), course.getCourseName(), percentage);

        System.out.println("Session-by-session attendance:");
        for (CourseSession session : course.getCourseSessions()) {
            String status = "No record";
            for (Attendance record : session.getAttendanceEntries()) {
                if (record.getStudent().equals(student)) {
                    status = record.getStatus().toString();
                    break;
                }
            }
            System.out.println(session.getSessionDate() + " " + session.getStartTime() +
                    " @ " + session.getVenue() + " -> " + status);
        }
    }

    // Helpers

    private void printAvailableStudents() {
        System.out.println("Available Students:");
        if (allStudents.isEmpty()) {
            return;
        }

        for (Student student : allStudents) {
            student.displayInformation();
        }
    }

    private Course selectCourseByCode() {
        if (courses.isEmpty()) {
            System.out.println("No courses registered yet.");
            return null;
        }

        System.out.println("Available Courses:");
        for (Course course : courses) {
            System.out.println(" - " + course.getCourseCode() + ": " + course.getCourseName());
        }
        System.out.println();

        String code = readLine("Enter Course Code to select: ");
        for (Course course : courses) {
            if (course.getCourseCode().equalsIgnoreCase(code)) {
                return course;
            }
        }
        System.out.println("No course found with that code.");
        return null;
    }

    private CourseSession selectSession(Course course) {
        List<CourseSession> sessions = course.getCourseSessions();
        if (sessions.isEmpty()) {
            System.out.println("This course has no sessions yet.");
            return null;
        }
        System.out.println("Available sessions:");
        for (int i = 0; i < sessions.size(); i++) {
            CourseSession session = sessions.get(i);
            System.out.println((i + 1) + ". " + session.getSessionDate() + " " +
                    session.getStartTime() + " @ " + session.getVenue());
        }
        int choice = readInt("Select Session by number: ");
        if (choice < 1 || choice > sessions.size()) {
            System.out.println("Invalid selection.");
            return null;
        }
        return sessions.get(choice - 1);
    }

    private Student findStudentByRegNumber(String regNumber) {
        for (Student student : allStudents) {
            if (student.getRegistrationNumber().trim().equalsIgnoreCase(regNumber.trim())) {
                return student;
            }
        }
        return null;
    }

    private Student findStudentInCourse(Course course, String regNumber) {
        for (Student student : course.getStudents()) {
            if (student.getRegistrationNumber().trim().equalsIgnoreCase(regNumber.trim())) {
                return student;
            }
        }
        return null;
    }

    // Input helpers

    private void pause() {
        System.out.print("\nPress Enter to return to the main menu...");
        scanner.nextLine();
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private String readNonEmptyLine(String prompt) {
        String input = readLine(prompt);
        while (input == null || input.trim().isEmpty()) {
            System.out.print("This field cannot be empty. ");
            input = readLine(prompt);
        }
        return input.trim();
    }

    private int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private LocalDate readDate(String prompt) {
        String input = readLine(prompt);
        try {
            return LocalDate.parse(input.trim(), DATE_FORMAT);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            return null;
        }
    }

    private LocalTime readTime(String prompt) {
        String input = readLine(prompt);
        try {
            return LocalTime.parse(input.trim(), TIME_FORMAT);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid time format. Please use HH:MM.");
            return null;
        }
    }
}
