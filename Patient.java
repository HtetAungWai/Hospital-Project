import java.util.Scanner;

public class Patient {
	static int[] patientIDs = new int[100]; // Create an array of 100 integers
	static {
	patientIDs[0] = 1;
	patientIDs[1]=2;
	patientIDs[2]=3;}  // Assign integer directly
	
	static String patientName[]=new String[100];
	static {patientName[0]="Htet";
	patientName[1]="Thitsar";
	patientName[2]="Aeri";
	}
	
	static int patientAge[]=new int[100];
	static {patientAge[0]=30;
	patientAge[1]=20;
	patientAge[2]=18;
	}
	
	static String patientPhno[]=new String[100];
	static {patientPhno[0]="095049924";
	patientPhno[1]="09268132970";
	patientPhno[2]="09983894498";
	}
	
	static String patientGender[]=new String[100];
	static {patientGender[0]="Male";
	patientGender[1]="Female";
	patientGender[2]="Female";
	}
	
	static String patientprescription[]=new String[100];
	static {patientprescription[0]="Drink more water";
	patientprescription[1]="Eat better";
	patientprescription[2]="Drink Vitamin E";
		
	}
    /*static String[][] patients = new String[100][5]; //[0]=id [1]=Name, [2]=Age, [3]=Sex, [4]=Phone
    static {//put some patients so nurse and doctors can access without patients without registering first in the database.
    	patients[0]=new String[] {"1","Htet","30","Male","09268132970"};
    	patients[1]=new String[] {"2","Thitsar","20","Female","099563456"};
    	patients[2]=new String[] {"3","Aeri","18","Female","0988976460"};
    }*/
    public static void prescriptionView(String name) {
    	   boolean found = false;
    	for (int i = 0; i < patientCount; i++) {
            if (patientName[i].equalsIgnoreCase(name)) {
            	System.out.println("Prescription for patient "+patientName[i]+" is : "+patientprescription[i]);}
        found=true;   
    	}
    	if(!found) {
    		   System.out.println("Patient not found.");
        }
        
    }
    

    static int patientCount = 3;

    public static void registerPatient() {
        Scanner sc = new Scanner(System.in);
        if (patientCount >= patientIDs.length) {
            System.out.println("Cannot register more patients.");
            return;
        }

       // String id = Integer.toString(patientCount + 1);
        //patients[patientCount][0] = id;
        patientIDs[patientCount]=patientCount+1;
        System.out.println("Your Patient ID: " +patientIDs[patientCount]);
       
        System.out.println("Enter Name:");
        patientName[patientCount] = sc.next();

        System.out.println("Enter Age:");
        patientAge[patientCount] = sc.nextInt();

        System.out.println("Enter Sex (M/F):");
        patientGender[patientCount] = sc.next();
        
        System.out.println("Enter Phone:");
        patientPhno[patientCount] = sc.next();
        

        System.out.println("Registered successfully!");
        patientCount++;
    }

    public static void loginPatient() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your patient ID:");
        int id = sc.nextInt();

        boolean found = false;
        for (int i = 0; i < patientCount; i++) {
            if (patientIDs[i]==id) {
                found = true;
                System.out.println("Welcome " + patientName[i]);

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
            if (patientName[i].equalsIgnoreCase(name)) {
                System.out.println("Name: " + patientName[i]);
                System.out.println("Age: " + patientAge[i]);
                System.out.println("Sex: " + patientGender[i]);
                System.out.println("Phone: " + patientPhno[i]);
                return;
            }
        }
        System.out.println("Patient not found.");
    }

    /*public static void viewAllPatients() {
        for (int i = 0; i < patientCount; i++) {
            System.out.println((i + 1) + ". " + patients[i][0] + " | " + patients[i][1] + " | " + patients[i][2]+ " | " + patients[i][3]+" | " + patients[i][4]);
        }
    }*/
    public static void viewAllPatients() {
    	 for (int i = 0; i < patientCount; i++) {
    		 System.out.println("Name: " + patientName[i]);
             System.out.println("Age: " + patientAge[i]);
             System.out.println("Sex: " + patientGender[i]);
             System.out.println("Phone: " + patientPhno[i]);
             System.out.println(" ");
            
    	 }
    }
}
