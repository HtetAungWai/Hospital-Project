
import java.util.Scanner;

public class Appointment {
    static String[][] appointments = new String[100][5]; // [0]=PatientID, [1]=Date, [2]=Notes, [3]=Status
    static {//put some patients so nurse and doctors can access without patients without registering first in the database.
    	appointments[0]=new String[] {"1","Htet","2025-07-13","Headache","Requested"};
    	appointments[1]=new String[] {"2","Thitsar","2025-07-14","Stomache","Requested"};
    	appointments[2]=new String[] {"3","Aeri","2025-07-15","Vomitting","Requested"};
    }
    static int count = 3;

    public static void requestAppointment(int patientID) {
        if (count >= appointments.length) {
            System.out.println("Cannot add more appointments.");
            return;
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Appointment Date (e.g., 2025-06-15):");
        String date = sc.nextLine();

        System.out.println("Enter Notes (reason for visit, symptoms, etc):");
        String notes = sc.nextLine();
        
        String pID = Integer.toString(patientID);//type conversion int to sting

        appointments[count][0] = pID;
        appointments[count][1]= Patient.patientName[patientID-1];
        appointments[count][2] = date;
        appointments[count][3] = notes;
        appointments[count][4] = "Requested";

        System.out.println("Appointment requested successfully.");
        count++;
    }

    public static void viewAppointmentsByPatient(int ID) {
        boolean found = false;
        String id=Integer.toString(ID);//type conversion
        System.out.println("Your Appointments:");
        for (int i = 0; i < count; i++) {
            if (appointments[i][0].equals(id)) {
                System.out.println("Date: " + appointments[i][2] +
                                   " | Notes: " + appointments[i][3] +
                                   " | Status: " + appointments[i][4]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No appointments found.");
        }
    }
    
    
   public static void viewAppointmentsByPatient(String patientName) {//method overload
        boolean found = false;
        System.out.println("Your Appointments:");
        for (int i = 0; i < count; i++) {
            if (appointments[i][1].equalsIgnoreCase(patientName)) {
                System.out.println("Date: " + appointments[i][2] +
                                   " | Notes: " + appointments[i][3] +
                                   " | Status: " + appointments[i][4]);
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
