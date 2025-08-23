public class JazzCashPayment extends PaymentMethod {
	public void processPayment(double amount)
	{
		System.out.println("Processing JazzCash payment of Rs. "+amount);
	}
	public void generateReceipt()
	{
		System.out.println("Receipt: Paid using JazzCash.");
	}
}
