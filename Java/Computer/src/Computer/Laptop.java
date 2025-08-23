package Computer;

public class Laptop extends Computer {
String Color;
double size;
double weight;
String processortype;

void show() 
{
	System.out.println("Company Name: " + companyName + "\nPrice of Laptop:" + price);
	System.out.println("Color: " + Color + "\nSize: " + size+"cm"+ "\nWeight: "+weight +  "\nProcessor Type: " +processortype);
}
}
