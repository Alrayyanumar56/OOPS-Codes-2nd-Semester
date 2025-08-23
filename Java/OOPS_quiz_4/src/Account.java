import java.util.Scanner;

public class Account {
long Account_no;
String IBAN;


Account()

{

	Scanner scan =new Scanner(System.in);

	System.out.println("\nEnter Account Number: ");

	Account_no=scan.nextLong();

	scan.nextLine();

	System.out.println("\nEnter IBAN: ");

	IBAN=scan.nextLine();

}

void Acc_display()

{

	System.out.println("\nAccount No: "+Account_no+"\nIBAN: "+IBAN+"\n");

}
}
