import java.util.Scanner;

public class Display {
	
	static Employee emp = new Employee();
	static Nurse nur = new Nurse(); //why?
	static Patient pat = new Patient(); 
	
	public static String docName;
	public static String NurseName;
	
	
	public static void welcome() {
		System.out.println("\n************************************\nWelcome to the Vibraham Hospital.\nPress 1 if you are a patient.\nPress 2 if you are a doctor.\nPress 3 if you are a nurse.\nPress 4 if you want to exit.\n***********************************");
	}

	public static void role(int a) {
	Scanner sc = new Scanner(System.in);
	int patchoice;
	if(a==1) {
		do{System.out.println("\nWelcome Dear Patient.\nHow can we help you? \n1. Register\n2. Log in\n3. Exit");
		patchoice = sc.nextInt(); 
		sc.nextLine();
		switch (patchoice) {
		    case 1: pat.registerPatient();
		    		pat.loginPatient();
		    	break;
		    case 2: pat.loginPatient();
		    	break;}}
		    while(patchoice!=3); {
		    	System.out.println("Exiting.....");
		    	System.exit(0);}
		    //need back option/loop
		}
	else if(a==2) {
		System.out.println("Welcome Dear Doctor.\nPlease enter your employee no.");
		int empno=sc.nextInt();
		EmpDocIdsearch(empno);
		//emp.prescription(EmpIdsearch(empno));	
		emp.docChoice();
	}
	else if(a==3) {
		System.out.println("Welcome Dear Nurse:\nPlease enter your employee no.");
		int nurseempno=sc.nextInt();
	
	/// to input method of nurse employee search:
		EmpNurseIdsearch(nurseempno);
		nur.NurseChoice();
		}
	else if(a==4) {
		System.out.println("We hope to see you again.\nBye :).");
		System.exit(0);
	}
	else {
		System.out.println("Wrong user input. Please try again.");
	}
//sc.close();	
}
	public static String EmpDocIdsearch(int a) {
		boolean found=false;
			for(int i=0;i<emp.DocEmpNo.length;i++) {
				
				if(emp.DocEmpNo[i]==a) {
					System.out.println("Hello Dr. "+emp.DocNames[i]+".\nAccess Granted.");
					found=true;
					docName=emp.DocNames[i];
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

