package Vehicle_Management_System;

public class Sedan extends Vehicle{
Sedan(String M,String Mo,int y,double Rr)
{
	super(M,Mo,y,Rr);
}
void calculateRentalCost(int days)
{
	double Total_Rental_Cost=dailyRentalRate*days;
	System.out.println("\nNo of Days: "+days+"\nTotal Rental Cost: "+Total_Rental_Cost);
}
void display()
{
	super.Display();
}
}
