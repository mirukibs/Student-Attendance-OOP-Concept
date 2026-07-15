package Models;

public class Instructor extends Person {

    private String employeeId;

    public Instructor(String firstName, String lastName, String email, String employeeId) {
        super(firstName, lastName, email);
        this.employeeId = employeeId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    @Override
    public void displayInformation() {
        System.out.println("Instructor: " + getFullName() +
                " | Employee ID: " + employeeId +
                " | Email: " + getEmail());
    }
}
