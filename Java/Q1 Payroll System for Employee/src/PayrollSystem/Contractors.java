package PayrollSystem;

public class Contractors extends Employee {
int No_of_Projecets;
void calculateSalary()
{
	System.out.println("\nEnter Your No of Completed Projects (In Digits):\n");
    No_of_Projecets = sc.nextInt(); // Taking input as int 
    Salary = No_of_Projecets * 5000; // 5000 is rate per hour
	System.out.println("Salary: "+ Salary);
}
}

