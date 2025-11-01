// Specialist.java
// This is the "another type of health professional" child class
public class Specialist extends HealthProfessional {
    private String specialization; // Relevant variable to differentiate a Specialist

    // Default constructor
    public Specialist() {
        super(); // Call base class default constructor
        this.specialization = "N/A";
    }

    // Second constructor that initialises all instance variables (including base class ones)
    public Specialist(int id, String name, String department, String specialization) {
        super(id, name, department); // Call base class constructor
        this.specialization = specialization;
    }

    // Getter
    public String getSpecialization() {
        return specialization;
    }

    @Override
    public void printAllInstanceVariables() {
        System.out.println("The health professional details are:");
        super.printAllInstanceVariables(); // Print base class variables
        System.out.println("Type: Specialist");
        System.out.println("Specialization: " + specialization);
    }
}