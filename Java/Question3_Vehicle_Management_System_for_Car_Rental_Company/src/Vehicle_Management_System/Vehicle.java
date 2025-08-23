package Vehicle_Management_System;

public class Vehicle {
String make;
String model;
int year;
double dailyRentalRate;
Vehicle(String M,String Mo,int y,double Rr)
{
	make=M;
	model=Mo;
	year=y;
	dailyRentalRate=Rr;	
}
void Display()
{
	System.out.println("\nVehicle Make: "+make+"\nVehicle Model: "+model+"\nVehicle Year of Manufacture: "+year+"\nVehicle Daily Rental Rate: "+dailyRentalRate);
}
}
