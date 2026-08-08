import Models.Instructor;
import Models.Student;
import UI.DataStore;
import UI.Menu;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final String STUDENT_DATA_FILE = "data/students.csv";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=====================================================");
        System.out.println("  Welcome to the Student Attendance Management System");
        System.out.println("=====================================================\n");
        System.out.println("Please register your Instructor profile to begin.");
        String firstName = prompt(scanner, "Enter First Name: ");
        String lastName = prompt(scanner, "Enter Last Name: ");
        String employeeId = prompt(scanner, "Enter Employee ID: ");
        String email = firstName.toLowerCase() + "." + lastName.toLowerCase() + "@ifm.ac.tz";

        Instructor instructor = new Instructor(firstName, lastName, email, employeeId);
        System.out.println("\n[SUCCESS] Instructor profile registered:");
        instructor.displayInformation();
        System.out.println();

        DataStore dataStore = new DataStore(STUDENT_DATA_FILE);
        List<Student> students = dataStore.loadStudents();
        if (students.isEmpty()) {
            System.out.println("[INFO] No saved students found. Loading default student list.");
            students = seedStudents();
        }

        Menu menu = new Menu(scanner, instructor, students);
        menu.run();

        dataStore.saveStudents(students);
        System.out.println("\n[SUCCESS] Student data saved to " + STUDENT_DATA_FILE + ".");
    }

    // Small helper so every prompt in main() follows the same
    // print-then-read pattern instead of repeating it inline.
    private static String prompt(Scanner scanner, String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    // Student names and registration numbers are hardcoded (mock data,
    // no registration menu in this system).

    private static List<Student> seedStudents() {
        List<Student> students = new ArrayList<>();
        students.add(new Student("John", "Mwakalinga", "john.mwakalinga@student.ifm.ac.tz", "IMC/BCS/2422674"));
        students.add(new Student("Aisha", "Juma", "aisha.juma@student.ifm.ac.tz", "IMC/BCS/2321564"));
        students.add(new Student("Peter", "Massawe", "peter.massawe@student.ifm.ac.tz", "IMC/BCS/2412765"));
        students.add(new Student("Grace", "Mushi", "grace.mushi@student.ifm.ac.tz", "IMC/BCS/2435678"));
        return students;
    }
}
