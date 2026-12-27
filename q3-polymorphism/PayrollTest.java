
    //Name: Asare Kevin Sintim
    //Student ID: 22479606
    //Question: 3 - Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        // Create different employee objects
        Employee[] employees = {
                new Employee("Kwame Mensah", "EMP001", 3000.00),

                new HourlyEmployee("Ama Boateng", "EMP002", 20.00, 180),

                new CommissionEmployee("Kojo Asante", "EMP003",
                        2000.00, 10000.00, 0.05),

                new Intern("Akosua Owusu", "EMP004")
        };

        // Display employee information
        System.out.println("===== STAFF PAYROLL SYSTEM =====");

        for (Employee employee : employees) {
            System.out.println(employee);
            System.out.println("--------------------------------");
        }

        // Calculate and display total payroll
        double total = Payroll.totalPayroll(employees);

        System.out.printf(
                "Total Payroll: GHS %.2f%n", total
        );

        // Demonstrate method overloading
        Employee selectedEmployee = employees[1];

        System.out.printf(
                "10%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(selectedEmployee)
        );

        System.out.printf(
                "15%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(selectedEmployee, 15)
        );

        // Describe each employee
        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : employees) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
