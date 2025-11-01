// GeneralPractitioner.java
public class GeneralPractitioner extends HealthProfessional {
    private String gpLicenseNumber; // Relevant variable to differentiate a GP

    // Default constructor
    public GeneralPractitioner() {
        super(); // Call base class default constructor
        this.gpLicenseNumber = "N/A";
    }

    // Second constructor that initialises all instance variables (including base class ones)
    public GeneralPractitioner(int id, String name, String department, String gpLicenseNumber) {
        super(id, name, department); // Call base class constructor
        this.gpLicenseNumber = gpLicenseNumber;
    }

    // Getter
    public String getGpLicenseNumber() {
        return gpLicenseNumber;
    }

    @Override
    public void printAllInstanceVariables() {
        System.out.println("The health professional details are:");
        super.printAllInstanceVariables(); // Print base class variables
        System.out.println("Type: General Practitioner");
        System.out.println("GP License Number: " + gpLicenseNumber);
    }
}