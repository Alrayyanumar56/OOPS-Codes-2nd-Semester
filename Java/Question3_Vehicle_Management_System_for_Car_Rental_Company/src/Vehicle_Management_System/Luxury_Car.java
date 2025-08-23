package Vehicle_Management_System;

public class Luxury_Car extends Vehicle {
	boolean leatherSeats;
	boolean GPS;
	boolean premiumSoundSystem;
	Luxury_Car(String M,String Mo,int y,double Rr,boolean l, boolean G, boolean P)
	{
		super(M,Mo,y,Rr);
		leatherSeats=l;
		GPS=G;
		premiumSoundSystem=P;
	}
	void calculateRentalCost(int days)
	{
		double Total_Rental_Cost=dailyRentalRate*days;
		System.out.println("\nNo of Days: "+days+"\nTotal Rental Cost: "+Total_Rental_Cost);
	}
	void display()
	{
		super.Display();
		System.out.println("\nLeather Seats: "+leatherSeats+"\nGPS: "+GPS+"\nPremium Sound System: "+premiumSoundSystem);
	}
	
}
