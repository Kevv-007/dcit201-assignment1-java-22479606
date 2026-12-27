
    //Name: Asare Kevin Sintim
    //Student ID: 22479606
    //Question: 3 - Polymorphism

public class Employee {

    private String name;
    private String staffId;
    private double monthlySalary;

    // Constructor
    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    // Calculate employee pay
    public double calculatePay() {
        return monthlySalary;
    }

    // Identify employee role
    public String getRole() {
        return "Salaried";
    }

    // Display employee information
    @Override
    public String toString() {
        return "Staff ID: " + staffId
                + " | Name: " + name
                + " | Role: " + getRole()
                + " | Pay: GHS " + String.format("%.2f", calculatePay());
    }
}
