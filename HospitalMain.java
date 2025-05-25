import java.util.Scanner;

public class HospitalMain {
public static void main(String[] arguments) {
	Scanner sc=new Scanner(System.in);
Display display=new Display();
display.welcome();
int no=sc.nextInt();
display.role(no);



sc.close();
}
}
