package UI;

import Models.Instructor;
import Models.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome! Please register your Instructor profile.");
        String firstName = prompt(scanner, "Enter First Name: ");
        String lastName = prompt(scanner, "Enter Last Name: ");
        String employeeId = prompt(scanner, "Enter Employee ID: ");
        String email = firstName.toLowerCase() + "." + lastName.toLowerCase() + "@ifm.ac.tz";

        Instructor instructor = new Instructor(firstName, lastName, email, employeeId);
        System.out.println("Instructor profile registered:");
        instructor.displayInformation();

        List<Student> seededStudents = seedStudents();

        Menu menu = new Menu(scanner, instructor, seededStudents);
        menu.run();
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
        students.add(new Student("John", "Mwakalinga", "john.mwakalinga@ifm.ac.tz", "IMC/BCS/2422674"));
        students.add(new Student("Aisha", "Juma", "aisha.juma@ifm.ac.tz", "IMC/BCS/2321564"));
        students.add(new Student("Peter", "Massawe", "peter.massawe@ifm.ac.tz", "IMC/BCS/2412765"));
        students.add(new Student("Grace", "Mushi", "grace.mushi@ifm.ac.tz", "IMC/BCS/2435678"));
        return students;
    }
}
