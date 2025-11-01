// AssignmentOne.java
import java.util.ArrayList;
import java.util.Iterator; // Used for safe removal during iteration

public class AssignmentOne {

    // Part 5 - Collection of appointments
    // Declare an ArrayList that can store instances (objects) of Appointment class.
    private static ArrayList<Appointment> appointments = new ArrayList<>();

    // Create a method named createAppointment to create a new booking and add it to the ArrayList.
    // Since inheritance is applied, the method should be able to handle if the appointment is to meet any different health professional types (think carefully).
    // Also, make sure all required information is supplied when creating a new appointment. Otherwise, the appointment can not be created.
    public static void createAppointment(String patientName, String patientMobile, String preferredTime, HealthProfessional doctor) {
        if (patientName != null && !patientName.isEmpty() &&
                patientMobile != null && !patientMobile.isEmpty() &&
                preferredTime != null && !preferredTime.isEmpty() &&
                doctor != null) {

            Appointment newAppointment = new Appointment(patientName, patientMobile, preferredTime, doctor);
            appointments.add(newAppointment);
            System.out.println("Appointment created successfully for " + patientName + " with " + doctor.getName());
        } else {
            System.out.println("Error: All required information (patient name, mobile, time, doctor) must be provided to create an appointment.");
        }
    }

    // Create a method named printExistingAppointments to display existing appointments in the ArrayList.
    // If there are no existing appointments, print a message to indicate this.
    public static void printExistingAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No existing appointments.");
            return;
        }
        System.out.println("\n--- Existing Appointments ---");
        for (int i = 0; i < appointments.size(); i++) {
            System.out.println("Appointment #" + (i + 1));
            appointments.get(i).printAllInstanceVariables();
            System.out.println("-----------------------------");
        }
    }

    // Create a method named cancelBooking to cancel a booking using a patient's mobile phone.
    // If the mobile phone is not found in the existing appointment, print a message to indicate this error.
    public static void cancelBooking(String mobileNumber) {
        Iterator<Appointment> iterator = appointments.iterator();
        boolean found = false;
        while (iterator.hasNext()) {
            Appointment appt = iterator.next();
            if (appt.getPatientMobile().equals(mobileNumber)) {
                iterator.remove();
                found = true;
                System.out.println("Appointment for mobile number " + mobileNumber + " cancelled successfully.");
                break;
            }
        }
        if (!found) {
            System.out.println("Error: No appointment found for mobile number " + mobileNumber + ".");
        }
    }

    public static void main(String[] args) {
        // Part 3 - Using classes and objects
        System.out.println("// Part 3 - Using classes and objects");
        System.out.println("Code demonstrating part 3");

        // Create three objects of GeneralPractitioner
        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Alice Smith", "Family Medicine", "GP001");
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. Bob Johnson", "Pediatrics", "GP002");
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Carol White", "Internal Medicine", "GP003");

        // Create two objects of the other health professional type (e.g., Specialist)
        Specialist sp1 = new Specialist(201, "Dr. David Lee", "Cardiology", "Cardiologist");
        Specialist sp2 = new Specialist(202, "Dr. Eva Green", "Dermatology", "Dermatologist");

        // Use the methods you created in the base and child classes to print the details of all the health professionals
        // you created in the above step (including the information from the base class).
        System.out.println("\n--- Health Professional Details ---");
        gp1.printAllInstanceVariables();
        System.out.println();
        gp2.printAllInstanceVariables();
        System.out.println();
        gp3.printAllInstanceVariables();
        System.out.println();
        sp1.printAllInstanceVariables();
        System.out.println();
        sp2.printAllInstanceVariables();

        // Add the following code - System.out.println("-----------------------------------");
        System.out.println("-----------------------------------");
        System.out.println("-----------------------------------"); // Added an extra line as in original prompt

        // Part 5 - Collection of appointments
        System.out.println("// Part 5 - Collection of appointments");
        System.out.println("Code demonstrating part 5");

        // Make 2 appointments with general practitioners.
        createAppointment("John Doe", "0412345678", "09:00", gp1);
        createAppointment("Jane Smith", "0487654321", "10:30", gp2);

        // Make another 2 appointments with the other type of health professional.
        createAppointment("Peter Jones", "0455112233", "14:00", sp1);
        createAppointment("Mary Brown", "0477889900", "16:00", sp2);

        // Print existing appointments.
        printExistingAppointments();

        // Cancel one of the existing appointments.
        cancelBooking("0487654321"); // Jane Smith's appointment with Dr. Bob Johnson
        cancelBooking("0499999999"); // Non-existent mobile number

        // Print again existing appointments to demonstrate the updated collection of appointments.
        printExistingAppointments();

        // Add the following code - System.out.println("-----------------------------------");
        System.out.println("-----------------------------------");
    }
}