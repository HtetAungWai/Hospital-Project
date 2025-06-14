import java.util.Scanner;

public class Room {
static int Roomno[]=  {1,2,3,4,5,6,7};

static String [] docSit= new String[7];
static boolean[] roomAvailabe= {true,true,true,true,true,true,false};
public Room(int Roomno) {
	this.Roomno[Roomno-1]=Roomno;
}
public Room(int Roomno,String docSit) {
	this.docSit[Roomno-1]=docSit;
	roomSign(Roomno-1, docSit);
}
public Room(int Rno,boolean available) {
	roomAvailabe[Rno]=available;
}
/*public static void roomupdate() {
Scanner sc1=new Scanner(System.in);
System.out.println("Please enter the room no you want to change : .\nWe have the room No 1 to 7.");
int roomNo=sc1.nextInt();
Roomno[roomNo]=roomNo;
System.out.println("Please enter the Doctor name that will be sitting in that room.");
String docName=sc1.next();
docSit[roomNo-1]=docName;
roomSign(roomNo-1, docName);
//sc1.close();
}*/
public static void roomSign(int a,String b) {
	
	System.out.println("\n*******************\nRoom No : "+(a+1)+"\nDoc Name : "+b+"\n*******************");
}
public static void displayroom() {
	for (int i=0;i<Roomno.length;i++) {
	System.out.println("\nRoom no :"+Roomno[i]+"\nDoc name :"+docSit[i]+"\nRoom available :"+roomAvailabe[i]);
}
}
}

