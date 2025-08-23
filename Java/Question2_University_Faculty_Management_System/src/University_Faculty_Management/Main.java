package University_Faculty_Management;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int Choice;
		System.out.println("\nPress 1 for Professor \n2 for AdjunctInstructor\n" );
		Choice=sc.nextInt();
		if(Choice==1)
		{

			FacultyMember F1 = new Professors(1111, "Alrayyan", 4, "CS", "Assistant Professor", true, 300000.0, 5);
			((Professors)F1).displayInfo();

		}
		else if(Choice==2)

		{

			FacultyMember F2 = new AdjunctInstructor(2222, "Ahmed", 2, "IT", 30, 3, 50000.0, 150000.0, "12/2/2025");
			((AdjunctInstructor)F2).displayInfo();
		}

		else
		{
			System.out.println("\nWrong Input" );
		}
}
}