import java.util.Scanner;

public class Nurse {
	Display dis = new Display();
	
String [] NurseName= {"Amanda","Bobby","Chirstina"};
int[] NurseEmpNo= {123,456,789};
public static void NurseChoice() {
    Scanner sc = new Scanner(System.in);
    int NurseNo = 0; // initialize with a default value

   do  {
        System.out.println("\nChoose an option:");
        System.out.println("1 - See patient's history");
        System.out.println("2 - See patient's prescription");
        System.out.println("3 - See room availability");
        System.out.println("4 - Update room sign");
        System.out.println("5 - Display room assignments");
        System.out.println("9 - Exit");

        NurseNo = sc.nextInt(); // <- this must be inside the loop

        switch (NurseNo) {
            case 1:
            	System.out.println("Please enter the patient Name : ");
        		String name=sc.next();
        		Patient.viewSelf(name);
        		Appointment.viewAppointmentsByPatient(name);
        		;
                break;
            case 2:
            	System.out.println("Please enter the patient Name : ");
        		String name1=sc.next();
        		Patient.prescriptionView(name1);
            	// prescription(dis.docName);
                break;
            case 3:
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
                break;
            case 4:
               
            	Scanner sc1=new Scanner(System.in);
            	System.out.println("Please enter the room no you want to change : .\nWe have the room No 1 to 7.");
            	int roomNo=sc1.nextInt();
            	Room room=new Room(roomNo);
            	System.out.println("Please enter the Doctor name that will be sitting in that room.");
            	String docName=sc1.next();
            	Room room01=new Room(roomNo,docName);
            
            	//Room.roomupdate();
                break;
            case 5:
            
                Room.displayroom();
                break;
            case 9:
                System.out.println("Goodbye.");
                break;
            default:
                System.out.println("Invalid input. Please try again.");
        }
    }
   		while(NurseNo!=9);
}

public static void prescription(String a) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Dear Doc."+a+" Please write your prescription for the patient.");
	String presc=sc.nextLine();
	System.out.println("The prescription for patient *** is :"+presc);
	//sc.close();
}

/*public static void PatHistory() {
	Scanner sc=new Scanner(System.in);
	System.out.println("Please enter the ID of the patient you want history : ");
	int PatID=sc.nextInt();//to match with patient class and display the output.
	//sc.close();
}*/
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









