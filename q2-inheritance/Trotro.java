    //Name: Asare Kevin Sintim
    //Student ID: 22479606
    //Question: 2 - Inheritance


public class Trotro extends Vehicle {

    private String route;

    // Constructor
    public Trotro(String registrationNumber, int capacity,
                  double baseFare, String route) {

        super(registrationNumber, capacity, baseFare);

        this.route = route;
    }

    // Calculate Trotro fare
    @Override
    public double calculateFare(double km) {
        return baseFare + (0.80 * km);
    }

    // Display Trotro details
    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}
