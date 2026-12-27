
    //Name: Asare Kevin Sintim
    //Student ID: 22479606
    //Question: 3 - Polymorphism

public class CommissionEmployee extends Employee {

    private double totalSales;
    private double commissionRate;

    // Constructor
    public CommissionEmployee(String name, String staffId,
                              double baseSalary, double totalSales,
                              double commissionRate) {

        super(name, staffId, baseSalary);

        this.totalSales = totalSales;
        this.commissionRate = commissionRate;
    }

    // Calculate total pay
    @Override
    public double calculatePay() {
        return super.calculatePay() + (totalSales * commissionRate);
    }

    // Identify employee role
    @Override
    public String getRole() {
        return "Commission";
    }

    //New getter getTotalSales
    public double getTotalSales() {
        return totalSales;
    }

}
