    // Name: Kevin Asare Sintim
    // Student ID: 22479606
    // Question 2: Inheritance (test program)

public class VehicleTest {

    public static void main(String[] args) {
        double km = 20;

        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 5.00, "Madina - Accra"),
                new Taxi("GT-5678-23", 10.00, true),
                new IntercityBus("AS-2468-22", 50, 40.00, "Adom Transport"),
                new VipBus("GN-1357-25", 30, 60.00, "Royal Coaches", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare: GHS %.2f%n%n", v.calculateFare(km));
        }

        // Same taxi fare without A/C
        Taxi noAc = new Taxi("GW-9012-21", 10.00, false);
        System.out.println(noAc.getDetails());
        System.out.printf("Fare: GHS %.2f%n%n", noAc.calculateFare(km));

        // Methods that VipBus inherits
        VipBus vip = new VipBus("GN-8642-25", 30, 60.00, "Royal Coaches", false);
        System.out.println("Registration: " + vip.getRegistrationNumber());
        System.out.println("Capacity: " + vip.getCapacity());
        System.out.println("Company: " + vip.getCompany());
    }
}