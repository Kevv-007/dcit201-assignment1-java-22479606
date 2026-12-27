
    //Name: Asare Kevin Sintim
    //Student ID: 22479606
    //Question: 3 - Polymorphism
public class Payroll {

    // Calculate total payroll for all employees
    public static double totalPayroll(Employee[] employees) {

        double total = 0;

        for (Employee employee : employees) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Calculate a bonus of 10%
    public static double calculateBonus(Employee employee) {
        return employee.calculatePay() * 0.10;
    }

    // Calculate a bonus using a specified percentage
    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * (percent / 100);
    }

    // Describe an employee based on their actual type
    public static String describe(Employee employee) {

        if (employee instanceof HourlyEmployee hourly) {
            return employee.getName()
                    + " works " + hourly.getHoursWorked() + " hours.";

        } else if (employee instanceof CommissionEmployee commission) {
            return employee.getName()
                    + " made GHS " + commission.getTotalSales()
                    + " in sales.";

        } else if (employee instanceof Intern) {
            return employee.getName()
                    + " receives a fixed monthly stipend.";

        } else {
            return employee.getName()
                    + " is a salaried employee.";
        }
    }
}
