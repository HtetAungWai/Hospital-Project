import java.util.Scanner;

public class Display {
	static Doctor doc = new Doctor();
	static Nurse nur = new Nurse(); //why?
	static Patient pat = new Patient(); 
	public static String docName;
	public static String NurseName;
	
	
	static Scanner sc = new Scanner(System.in);
	public static void welcome() {
        System.out.println("\n************************************");
        System.out.println("Welcome to the Vibraham Hospital.");
        System.out.println("Press 1 if you are a patient.");
        System.out.println("Press 2 if you are a doctor.");
        System.out.println("Press 3 if you are a nurse.");
        System.out.println("Press 4 if you want to exit.");
        System.out.println("************************************");
    }
	public static void role(int a) {
		switch(a) {
			case 1:
				callPatient(sc);
				break;
			case 2:
				callDoctor();
				break;
			case 3:
				callNurse();
				break;
			case 4:
				System.out.println("We hope to see you again.\nBye :).");
				System.exit(0);
				break;
			default:
				System.out.println("Wrong user input. Please try again.");
				break;
			
		}
	}



static void callPatient(Scanner sc){
	int choice;
    do {
        System.out.println("\nWelcome Dear Patient.");
        System.out.println("1. Register\n2. Log in\n3. Back");
        choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1: {
                Patient.registerPatient();
                Patient.loginPatient();
            	}
            	break;
            case 2 : Patient.loginPatient();
            	break;
            case 3: System.out.println("Go back to role selection");
            	break;
            default : System.out.println("Invalid input. Try again.");
            break;
        }
    } while (choice != 3);
}



public static void callDoctor() {
    System.out.println("\nDoctor Login");
    System.out.print("Enter your employee number: ");
    int empNo = sc.nextInt();
    sc.nextLine();

    String docName = EmpDocIdsearch(empNo);
    if (docName != null) {
        doc.docChoice();
    }
}

static void callNurse(){
	System.out.println("Welcome Dear Nurse:\nPlease enter your employee no.");
	int nurseempno=sc.nextInt();

/// to input method of nurse employee search:
	EmpNurseIdsearch(nurseempno);
	nur.NurseChoice();
    }


public static String EmpDocIdsearch(int a) {
	boolean found=false;
		for(int i=0;i<doc.DocEmpNo.length;i++) {
			
			if(doc.DocEmpNo[i]==a) {
				System.out.println("Hello Dr. "+doc.DocNames[i]+".\nAccess Granted.");
				found=true;
				docName=doc.DocNames[i];
				return(docName);
			}
		}

		if(!found) {
		System.out.println("\nEmployee number not found.");
		role(2);
		}
		
	return null;
}	

public static String EmpNurseIdsearch(int a) {
	boolean found=false;
	for(int i=0;i<nur.NurseEmpNo.length;i++) {
		if(nur.NurseEmpNo[i]==a) {
		System.out.println("Hello Nurse. "+nur.NurseName[i]+".\nAccess Granted.");
		found=true;
		NurseName=nur.NurseName[i];
		return(NurseName);
		}
	}
	if(!found) {
		System.out.println("\nEmployee number not found.");
		role(3);
		
	}
	return null;
}


}
