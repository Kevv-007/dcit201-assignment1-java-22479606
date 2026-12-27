    //Name: Asare Kevin Sintim
    //Student ID: 22479606
    //Question: 3 - Polymorphism

public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    // Constructor
    public HourlyEmployee(String name, String staffId,
                          double hourlyRate, double hoursWorked) {

        super(name, staffId, 0);

        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    // Calculate hourly employee pay
    @Override
    public double calculatePay() {

        if (hoursWorked <= 160) {
            return hourlyRate * hoursWorked;
        }

        double normalPay = hourlyRate * 160;
        double overtimePay = (hoursWorked - 160) * hourlyRate * 1.5;

        return normalPay + overtimePay;
    }

    // Identify employee role
    @Override
    public String getRole() {
        return "Hourly";
    }

    //New getter HoursWorked
    public double getHoursWorked() {
        return hoursWorked;
    }


}
