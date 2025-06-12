
import java.util.Scanner;

public class Appointment {
    static String[][] appointments = new String[100][4]; // [0]=PatientID, [1]=Date, [2]=Notes, [3]=Status
    static int count = 0;

    public static void requestAppointment(String patientID) {
        if (count >= appointments.length) {
            System.out.println("Cannot add more appointments.");
            return;
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Appointment Date (e.g., 2025-06-15):");
        String date = sc.nextLine();

        System.out.println("Enter Notes (reason for visit, symptoms, etc):");
        String notes = sc.nextLine();

        appointments[count][0] = patientID;
        appointments[count][1] = date;
        appointments[count][2] = notes;
        appointments[count][3] = "Requested";

        System.out.println("Appointment requested successfully.");
        count++;
    }

    public static void viewAppointmentsByPatient(String patientID) {
        boolean found = false;
        System.out.println("Your Appointments:");
        for (int i = 0; i < count; i++) {
            if (appointments[i][0].equals(patientID)) {
                System.out.println("Date: " + appointments[i][1] +
                                   " | Notes: " + appointments[i][2] +
                                   " | Status: " + appointments[i][3]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No appointments found.");
        }
    }

    public static void cancelAppointment(String patientID, String date) {
        for (int i = 0; i < count; i++) {
            if (appointments[i][0].equals(patientID) && appointments[i][1].equals(date)) {
                appointments[i][3] = "Cancelled";
                System.out.println("Appointment on " + date + " has been cancelled.");
                return;
            }
        }
        System.out.println("No matching appointment found.");
    }
}
