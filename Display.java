import java.util.Scanner;

public class Display {
	static Employee emp=new Employee();
	
public static void welcome() {
	System.out.println("\n************************************\nWelcome to the Vibraham Hospital.\nPress 1 if you are a patient.\nPress 2 if you are an employee.\nPress 3 if you want to exit.\n***********************************");
}
public static String EmpIdsearch(int a) {
	boolean found=false;
	for(int i=0;i<emp.DocEmpNo.length;i++) {
		if(emp.DocEmpNo[i]==a) {
			System.out.println("Hello Dr. "+emp.DocNames[i]+".\nAccess Granted.");
		found=true;
		return(emp.DocNames[i]);
		//break;
		}
	}
	if(!found) {
		System.out.println("\nEmployee number not found.");
		role(2);
		
	}
	return null;
}
public static void role(int a) {
	Scanner sc=new Scanner(System.in);
	if(a==1) {
		System.out.println("\nWelcome Dear Patient.\nHow can we help you?");
	}
	else if(a==2) {
		System.out.println("Welcome Dear Employee.\nPlease enter your employee no.");
		int empno=sc.nextInt();
		EmpIdsearch(empno);
		emp.prescription(EmpIdsearch(empno));
		
		
		
	}
	else if(a==3) {
		System.out.println("We hope to see you again.\nBye :).");
		System.exit(0);
	}
	else {
		System.out.println("Wrong user input. Please try again.");
	}
sc.close();	
}
}
