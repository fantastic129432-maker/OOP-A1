// Appointment.java
public class Appointment {
    private String patientName;
    private String patientMobile;
    private String preferredTimeSlot;
    private HealthProfessional selectedDoctor; // Object of the child class

    // Default constructor
    public Appointment() {
        this.patientName = "Unknown Patient";
        this.patientMobile = "N/A";
        this.preferredTimeSlot = "N/A";
        this.selectedDoctor = null; // No doctor selected by default
    }

    // Second constructor that initialises all the instance variables
    public Appointment(String patientName, String patientMobile, String preferredTimeSlot, HealthProfessional selectedDoctor) {
        this.patientName = patientName;
        this.patientMobile = patientMobile;
        this.preferredTimeSlot = preferredTimeSlot;
        this.selectedDoctor = selectedDoctor;
    }

    // Getters (useful for operations like cancelling by mobile number)
    public String getPatientName() {
        return patientName;
    }

    public String getPatientMobile() {
        return patientMobile;
    }

    public String getPreferredTimeSlot() {
        return preferredTimeSlot;
    }

    public HealthProfessional getSelectedDoctor() {
        return selectedDoctor;
    }

    // Method that prints all instance variables
    public void printAllInstanceVariables() {
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient Mobile: " + patientMobile);
        System.out.println("Preferred Time Slot: " + preferredTimeSlot);
        System.out.println("Doctor Details:");
        if (selectedDoctor != null) {
            // Using polymorphism here: the correct print method will be called based on the actual type of selectedDoctor
            selectedDoctor.printAllInstanceVariables();
        } else {
            System.out.println("No doctor assigned.");
        }
    }
}