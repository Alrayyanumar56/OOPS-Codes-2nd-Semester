import java.util.Scanner;

public class Customer {
String name;
String address;
long phone;
Customer(){	
	Scanner scan=new Scanner(System.in);
	System.out.println("Enter Name: ");
	name=scan.nextLine();
	System.out.println("\nEnter Address: ");
	address=scan.nextLine();
	System.out.println("\nEnter Phone: ");
	phone=scan.nextLong();
}
void display_cust() {
	System.out.println("Name: "+name+"\nAddress: "+address+"\nPhone: "+phone);
}
}