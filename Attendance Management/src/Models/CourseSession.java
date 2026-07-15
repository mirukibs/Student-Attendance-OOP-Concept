package Models;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class CourseSession {

    private String venue;
    private LocalDate sessionDate;
    private LocalTime startTime;
    private Course course;
    private List<Attendance> attendanceEntries;

    public CourseSession(Course course, LocalDate sessionDate, LocalTime startTime) {
        this(course, "TBD", sessionDate, startTime);
    }

    public CourseSession(Course course, String venue, LocalDate sessionDate, LocalTime startTime) {
        this.course = course;
        this.venue = venue;
        this.sessionDate = sessionDate;
        this.startTime = startTime;
        this.attendanceEntries = new ArrayList<>();
    }

    public String getVenue() {
        return venue;
    }

    public LocalDate getSessionDate() {
        return sessionDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public List<Attendance> getAttendanceEntries() {
        return attendanceEntries;
    }

    public void recordAttendance(Student student, AttendanceStatus status) {
        if (!course.getStudents().contains(student)) {
            System.out.println("Cannot record attendance: " + student.getFullName() +
                    " is not enrolled in " + course.getCourseName() + ".");
            return;
        }

        for (Attendance existing : attendanceEntries) {
            if (existing.getStudent().equals(student)) {
                System.out.println("Attendance already recorded for " + student.getFullName() +
                        " in this session. Duplicate entry rejected.");
                return;
            }
        }

        attendanceEntries.add(new Attendance(student, this, status));
    }
}
