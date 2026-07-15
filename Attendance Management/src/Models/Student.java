package Models;

public class Student extends Person {

    private String registrationNumber;

    public Student(String firstName, String lastName, String email, String registrationNumber) {
        super(firstName, lastName, email);
        this.registrationNumber = registrationNumber;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    @Override
    public void displayInformation() {
        System.out.println("Student: " + getFullName() +
                " | Reg No: " + registrationNumber +
                " | Email: " + getEmail());
    }

    public double calculateAttendancePercentage(Course course) {
        int totalSessions = course.getCourseSessions().size();
        if (totalSessions == 0) {
            return 0.0;
        }

        int presentCount = 0;
        for (CourseSession session : course.getCourseSessions()) {
            for (Attendance record : session.getAttendanceEntries()) {
                if (record.getStudent().getRegistrationNumber().equals(this.registrationNumber)
                        && record.getStatus() == AttendanceStatus.PRESENT) {
                    presentCount++;
                }
            }
        }

        return (presentCount / (double) totalSessions) * 100;
    }
}
