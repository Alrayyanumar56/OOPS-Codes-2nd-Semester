package Computer;

public class Main {

	public static void main(String[] args) {
		System.out.println("Dekstop\n");
		Computer comp1= new Deskstop();
		comp1.price=700;
		comp1.companyName="Lenovo";
		((Deskstop)comp1).color="Pink";
		((Deskstop)comp1).monitorSize=72;
		((Deskstop)comp1).processorType="8 Core\n";
		((Deskstop)comp1).show(); 
		
		System.out.println("Laptop:\n");
		Computer comp2=new Laptop();
		comp2.price=900;
		comp2.companyName="Ryzen";
		((Laptop)comp2).Color="White";
		((Laptop)comp2).size=155;
		((Laptop)comp2).weight=2;
		((Laptop)comp2).processortype="32 core";
		((Laptop)comp2).show();
	}
}
