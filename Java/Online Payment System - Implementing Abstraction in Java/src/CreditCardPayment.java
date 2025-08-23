public class CreditCardPayment extends PaymentMethod {
	public void processPayment(double amount)
	{
		System.out.println("Processing credit card payment of Rs. "+amount);
	}
	public void generateReceipt()
	{
		System.out.println("Receipt: Paid using Credit Card.");
	}
}
