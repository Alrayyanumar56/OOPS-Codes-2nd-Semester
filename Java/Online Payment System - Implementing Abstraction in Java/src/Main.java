
public class Main {

	public static void main(String[] args) {
		CreditCardPayment Credit=new CreditCardPayment();
		Credit.startTransaction();
		Credit.processPayment(2000.0);
		Credit.generateReceipt();
		
		PayPalPayment Paypal=new PayPalPayment();
		Paypal.startTransaction();
		Paypal.processPayment(3500.0);
		Paypal.generateReceipt();
		
		JazzCashPayment JazzCash=new JazzCashPayment();
		JazzCash.startTransaction();
		JazzCash.processPayment(1000.0);
		JazzCash.generateReceipt();
	}

}
