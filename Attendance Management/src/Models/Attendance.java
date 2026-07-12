package Models;

public class Attendance {

    private AttendanceStatus status;
    private Student student;
    private CourseSession courseSession;

    public Attendance(Student student, CourseSession courseSession, AttendanceStatus status) {
        this.student = student;
        this.courseSession = courseSession;
        this.status = status;
    }

    public AttendanceStatus getStatus() {
        return status;
    }

    public void setStatus(AttendanceStatus status) {
        this.status = status;
    }

    public Student getStudent() {
        return student;
    }

    public CourseSession getCourseSession() {
        return courseSession;
    }
}
