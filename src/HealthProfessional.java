// HealthProfessional.java
public class HealthProfessional {
    private int id;
    private String name;
    private String department; // Another instance variable to describe basic information

    // Default constructor
    public HealthProfessional() {
        this.id = 0;
        this.name = "Unknown";
        this.department = "General";
    }

    // Second constructor that initialises all the instance variables
    public HealthProfessional(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    // Getters for instance variables (useful for child classes and Appointment class)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    // Method that prints all instance variables
    public void printAllInstanceVariables() {
        System.out.println("Health Professional ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}