package Models;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Course {

    private String courseCode;
    private String courseName;
    private Instructor instructor;
    private List<Student> students;
    private List<CourseSession> courseSessions;

    public Course(String courseCode, String courseName, Instructor instructor) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new ArrayList<>();
        this.courseSessions = new ArrayList<>();
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public List<CourseSession> getCourseSessions() {
        return courseSessions;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void enrollStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
        }
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }

    public CourseSession createCourseSession(LocalDate sessionDate, LocalTime startTime) {
        CourseSession session = new CourseSession(this, sessionDate, startTime);
        courseSessions.add(session);
        return session;
    }

    public CourseSession createCourseSession(String venue, LocalDate sessionDate, LocalTime startTime) {
        CourseSession session = new CourseSession(this, venue, sessionDate, startTime);
        courseSessions.add(session);
        return session;
    }
}
