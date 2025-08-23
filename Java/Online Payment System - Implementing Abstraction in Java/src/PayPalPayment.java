public class PayPalPayment extends PaymentMethod {
	public void processPayment(double amount)
	{
		System.out.println("Processing PayPal payment of Rs. "+amount);
	}
	public void generateReceipt()
	{
		System.out.println("Receipt: Paid using PayPal.");
	}
}
