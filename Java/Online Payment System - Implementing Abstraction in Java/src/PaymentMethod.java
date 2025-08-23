public abstract class PaymentMethod {
public abstract void processPayment(double amount);
public abstract void generateReceipt();
void startTransaction()
{
	System.out.println("\nTransaction started.");}
}
