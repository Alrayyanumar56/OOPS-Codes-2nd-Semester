package PayrollSystem;

public class Fulltime_Employees extends Employee {
double No_Working_Months;

void calculateSalary()
{
   System.out.println("\nEnter Your No Working Months:\n ");
   No_Working_Months = sc.nextDouble(); // Taking input as double 
   Salary = Salary * No_Working_Months; // Salary Based on No of working Months
	System.out.println("Salary: "+ Salary);
}
}
