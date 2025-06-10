import java.util.Scanner;

public class Room {
static int[] Roomno= new int[7];
static String [] docSit= new String[7];
public static void roomupdate() {
Scanner sc1=new Scanner(System.in);
System.out.println("Please enter the room no you want to change : .\nWe have the room No 1 to 6.");
int roomNo=sc1.nextInt();
Roomno[roomNo]=roomNo;
System.out.println("Please enter the Doctor name that will be sitting in that room.");
String docName=sc1.next();
docSit[roomNo-1]=docName;
roomSign(roomNo-1, docName);
//sc1.close();
}
public static void roomSign(int a,String b) {
	
	System.out.println("\n*******************\nRoom No : "+(a+1)+"\nDoc Name : "+b+"\n*******************");
}
public static void displayroom() {
	for (int i=0;i<Roomno.length;i++) {
	System.out.println("\nRoom no :"+Roomno[i]+"\nDoc name :"+docSit[i]);
}
}
}
