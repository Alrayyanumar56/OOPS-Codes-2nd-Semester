package PayrollSystem;

public class Part_time_Employees extends Employee {
	double No_of_Working_Hours;
	
void calculateSalary()
{
    System.out.println("\nEnter Your Working Hours (In Digits):\n");
    No_of_Working_Hours = sc.nextDouble(); // Taking input as double 
    Salary = No_of_Working_Hours * 500; // 500 is rate per hour
	System.out.println("Salary: "+ Salary);
}
}
