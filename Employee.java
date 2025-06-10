import java.util.Scanner;

public class Employee {
	//Display dis=new Display();
	String [] DocNames={"Kelvin","Lane","Steven"};
	int[] DocEmpNo= {111,222,333};
public static void docChoice() {
	Scanner sc=new Scanner(System.in);
	System.out.println("To see the patient's history Press : 1.\nTo write the prescription for the patient Press : 2.\nTo see the availability of the room Press :3.");
	int docNo=sc.nextInt();
	if (docNo==1) {
		PatHistory();
	}
	else if(docNo==2) {
		prescription(Display.docName);
	}
	else if(docNo==3) {
		roomAvaialbe();
	}
	else {
		System.out.println("Wrong input. Bye bye");
		System.exit(0);
	}
}	
public static void prescription(String a) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Dear Doc."+a+" Please write your prescription for the patient.");
	String presc=sc.nextLine();
	System.out.println("The prescription for patient *** is :"+presc);
	//sc.close();
}

public static void PatHistory() {
	Scanner sc=new Scanner(System.in);
	System.out.println("Please enter the ID of the patient you want history : ");
	int PatID=sc.nextInt();//to match with patient class and display the output.
	//sc.close();
}
public static void roomAvaialbe() {
	Scanner sc=new Scanner(System.in);
	System.out.println("Please enter the room no you want to use : ");
	int roomNo=sc.nextInt();//to align with room class if available the doctor can use.
	boolean roomava=true;
	if( roomava==true) {
		System.out.println("You can use the room no "+roomNo+".\nThe room is now booked.");	
	}
	else if(roomava==false) {
		System.out.println("Sorry the room is not available at the moment.");
	}
	//sc.close();
}
}
