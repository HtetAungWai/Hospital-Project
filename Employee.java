import java.util.Scanner;

public class Employee {
	//Display dis=new Display();
	
	String [] DocNames={"Kelvin","Lane","Steven"};
	int[] DocEmpNo= {111,222,333};
public static void docChoice() {
	Scanner sc=new Scanner(System.in);
	int docNo;
	do {System.out.println("\nTo see the patient's history Press : 1.\nTo write the prescription for the patient Press : 2.\nTo see the availability of the room Press :3.\nTo exit Press :4");
	docNo=sc.nextInt();
	if (docNo==1) {
		System.out.println("Please enter the patient Name : ");
		String name=sc.next();
		Patient.viewSelf(name);
		Appointment.viewAppointmentsByPatient(name);
		
	}
	else if(docNo==2) {
		prescription(Display.docName);
	}
	else if(docNo==3) {
		System.out.println("Please enter the room no you want to use : ");
    	int roomNo1=sc.nextInt();
    	
    	if( Room.roomAvailabe[roomNo1-1]==true) {
    		System.out.println("You can use the room no "+roomNo1+".\nThe room is now booked.");	
    	Room rm=new Room(roomNo1, false);
    	}
    	else if(Room.roomAvailabe[roomNo1-1]==false) {
    		System.out.println("Sorry the room is not available at the moment.");
    	}
		//roomAvaialbe();
	}
	 else if (docNo == 4) {
         System.out.println("Exiting Doctor Menu.");
         System.exit(0);}
	else {
		System.out.println("Wrong input.Try agin.");
		
	}
}	while(docNo!=4);}


public static void prescription(String a) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Dear Doc."+a+" Please write the patient name : ");
	String pname=sc.next();
	for(int i=0 ; i< Patient.patientCount;i++) {
		if (Patient.patientName[i].equalsIgnoreCase(pname)) {
			System.out.println("Dear Doc."+a+" Please write your prescription for the patient.");
			sc.nextLine();
			String presc=sc.nextLine();
			Patient.patientprescription[i]=presc;
			System.out.println("The prescription for patient "+Patient.patientName[i]+" is :"+presc);
		}
	}
	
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
