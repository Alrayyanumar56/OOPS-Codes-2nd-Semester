package PayrollSystem;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Scanner Obj
		int Position;
		System.out.println("Enter Your Position(1-3):\n1.Full Time Employee\n2.Part Time Employee\n3.Contractor\n");
		Position=sc.nextInt();
		
		if(Position==1)
		{
			Employee E1 = new Fulltime_Employees();
			((Fulltime_Employees)E1).calculateSalary();
		}
		else if(Position==2)
		{
			Employee E2 = new Part_time_Employees();
			((Part_time_Employees)E2).calculateSalary();
		}
		else if(Position==3)
		{
			Employee E3 = new Contractors();
			((Contractors)E3).calculateSalary();
		}
		else {
            System.out.println("Invalid Position Entered!");
        }
		sc.close();
	}
}
