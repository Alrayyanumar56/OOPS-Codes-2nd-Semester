package Vehicle_Management_System;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int Vehicle_type;
		System.out.println("\t \tWelcome to Vehicle Rental Services");
		System.out.println("\nChoose Which Kind of Car are you looking for: ");
		System.out.println("\n1.Sedan \n2.SUV \n3.Luxury Car\n");
		Vehicle_type=sc.nextInt();
		if(Vehicle_type==1)
		{
			Vehicle V1=new Sedan("Honda","Civic Rs",2018,7000.0);
			((Sedan)V1).display();
			((Sedan)V1).calculateRentalCost(10);
		}
		else if(Vehicle_type==2)
		{
			Vehicle V2=new SUV("Toyota","Land Crusier",2018,30000.0);
			((SUV)V2).display();
			((SUV)V2).calculateRentalCost(5);
		}
		else if(Vehicle_type==3)
		{
			Vehicle V3=new Luxury_Car("Mercedes","X Class",2023,300000.0,true,true,true);
			((Luxury_Car)V3).display();
			((Luxury_Car)V3).calculateRentalCost(3);
		}
	}
}
