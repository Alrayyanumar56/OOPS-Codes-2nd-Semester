public class Main {


	public static void main(String[] args) {
		System.out.println("\n  Allied BANK ");
		Allied_Bank A1=new Allied_Bank(50000);

		A1.GetInterestRate(0.8);
		A1.displaySBP();

		System.out.println("\n   Silk BANK: ");
		Silk_Bank S1=new Silk_Bank(30000);
		S1.GetInterestRate(1);
		S1.displaySBP();

	}
}


