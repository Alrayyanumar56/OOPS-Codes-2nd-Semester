package Computer;

public class Deskstop extends Computer {
	String color;
	float monitorSize;
	String processorType;
	
	void show() 
	{
		System.out.println("Company Name: " + companyName + "\nPrice of Laptop:" + price);
		System.out.println("Color: " + color + "\n Monitor Size: " + monitorSize+ "\n Processor Type: " +processorType);
	}
}
