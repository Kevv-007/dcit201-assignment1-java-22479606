
    //Name: Asare Kevin Sintim
    //Student ID: 22479606
    //Question: 3 - Polymorphism

public class Intern extends Employee {

    // Constructor
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.00);
    }

    // Identify employee role
    @Override
    public String getRole() {
        return "Intern";
    }

}
