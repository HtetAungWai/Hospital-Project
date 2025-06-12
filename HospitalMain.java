import java.util.Scanner;

public class HospitalMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		boolean running = true;
		do {
		Display.welcome(); //Show welcome screen and options
		int no=sc.nextInt(); //Read user role input
		Display.role(no); ////Choose corresponding role option 
		} while(running==true);
		sc.close();
			

	}
}
