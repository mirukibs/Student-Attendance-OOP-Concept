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

    private static String prompt(Scanner scanner, String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    private static List<Student> seedStudents() {
        List<Student> students = new ArrayList<>();
        students.add(new Student("John", "Mwakalinga", "john.mwakalinga@ifm.ac.tz", "2024-CS-001"));
        students.add(new Student("Aisha", "Juma", "aisha.juma@ifm.ac.tz", "2024-CS-002"));
        students.add(new Student("Peter", "Massawe", "peter.massawe@ifm.ac.tz", "2024-CS-003"));
        students.add(new Student("Grace", "Mushi", "grace.mushi@ifm.ac.tz", "2024-CS-004"));
        return students;
    }
}
