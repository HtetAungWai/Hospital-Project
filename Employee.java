import java.util.Scanner;

public class Employee {
	
	String [] DocNames={"Kelvin","Lane","Steven"};
	int[] DocEmpNo= {111,222,333};
	
public static void prescription(String a) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Dear Doc."+a+" Please write your prescription for the patient.");
	String presc=sc.nextLine();
	System.out.println("The prescription for patient *** is :"+presc);
	sc.close();
}

}
