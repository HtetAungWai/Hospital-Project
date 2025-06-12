import java.util.Scanner;

public class Patient {
    static String[][] patients = new String[100][5]; // [0]=Name, [1]=Age, [2]=Sex, [3]=Phone
    static int patientCount = 0;

    public static void registerPatient() {
        Scanner sc = new Scanner(System.in);
        if (patientCount >= patients.length) {
            System.out.println("Cannot register more patients.");
            return;
        }

        String id = Integer.toString(patientCount + 1);
        patients[patientCount][0] = id;
        System.out.println("Your Patient ID: " + id);
       
        System.out.println("Enter Name:");
        patients[patientCount][1] = sc.nextLine();

        System.out.println("Enter Age:");
        patients[patientCount][2] = sc.nextLine();

        System.out.println("Enter Sex (M/F):");
        patients[patientCount][3] = sc.nextLine();
        
        System.out.println("Enter Phone:");
        patients[patientCount][4] = sc.nextLine();

        System.out.println("Registered successfully!");
        patientCount++;
    }

    public static void loginPatient() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your patient ID:");
        String id = sc.nextLine();

        boolean found = false;
        for (int i = 0; i < patientCount; i++) {
            if (patients[i][0].equals(id)) {
                found = true;
                System.out.println("Welcome " + patients[i][1]);

                int choice;
                do {
                    System.out.println("1. Request Appointment\n2. View My Appointments\n3. Log Out");
                    choice = sc.nextInt();
                    sc.nextLine(); // consume newline

                    if (choice == 1) {
                        Appointment.requestAppointment(id);
                    } else if (choice == 2) {
                        Appointment.viewAppointmentsByPatient(id);
                    }

                } while (choice != 3);
                return;
            }
        }

        if (!found) {
            System.out.println("Patient not found.");
        }
    }

    
    public static void viewSelf(String name) {
        for (int i = 0; i < patientCount; i++) {
            if (patients[i][0].equalsIgnoreCase(name)) {
                System.out.println("Name: " + patients[i][0]);
                System.out.println("Age: " + patients[i][1]);
                System.out.println("Sex: " + patients[i][2]);
                System.out.println("Phone: " + patients[i][3]);
                return;
            }
        }
        System.out.println("Patient not found.");
    }

    public static void viewAllPatients() {
        for (int i = 0; i < patientCount; i++) {
            System.out.println((i + 1) + ". " + patients[i][0] + " | " + patients[i][1] + " | " + patients[i][2]+ " | " + patients[i][3]+" | " + patients[i][4]);
        }
    }
}
