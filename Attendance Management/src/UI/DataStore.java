package UI;

import Models.Student;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class DataStore {

    private final Path filePath;

    public DataStore(String filePath) {
        this.filePath = Paths.get(filePath);
    }

    public List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        if (!Files.exists(filePath)) {
            return students;
        }

        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length < 4) {
                    continue;
                }
                String firstName = parts[0].trim();
                String lastName = parts[1].trim();
                String email = parts[2].trim();
                String registrationNumber = parts[3].trim();
                students.add(new Student(firstName, lastName, email, registrationNumber));
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Failed to load students from " + filePath + ": " + e.getMessage());
        }
        return students;
    }

    public void saveStudents(List<Student> students) {
        try {
            if (filePath.getParent() != null) {
                Files.createDirectories(filePath.getParent());
            }
            try (BufferedWriter writer = Files.newBufferedWriter(filePath, StandardCharsets.UTF_8)) {
                for (Student student : students) {
                    writer.write(formatStudent(student));
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Failed to save students to " + filePath + ": " + e.getMessage());
        }
    }

    private String formatStudent(Student student) {
        return String.join(",",
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getRegistrationNumber());
    }
}
