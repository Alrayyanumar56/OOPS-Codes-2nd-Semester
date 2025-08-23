package PayrollSystem;
import java.util.Scanner;

public class Employee {

	Scanner sc = new Scanner(System.in); // Scanner Obj

	int EmployeeID;
	String Name;
	double Salary;

	Employee()
	{
	System.out.println("Enter Your Employee ID:\n");
	EmployeeID = sc.nextInt(); // Taking input as int
	sc.nextLine(); 
	System.out.println("Enter Your Employee Name:\n");
	Name = sc.nextLine(); // Taking input as string
	}


void calculateSalary() {}
}
