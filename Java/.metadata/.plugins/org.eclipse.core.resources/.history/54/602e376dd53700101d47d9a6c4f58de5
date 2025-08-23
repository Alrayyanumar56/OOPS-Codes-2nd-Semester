public class SBP {
Customer Cust=new Customer();
Account Acc=new Account();
protected double interest;
protected double interest_rate;
protected int mini_bal_allowed=100;
protected double withdraw_lim=50000.0;
protected double balance;

SBP()
{
	Cust.display_cust();
	Acc.Acc_display();
}
double GetInterestRate(double rate)
{
	if(rate==0)
	{
	interest_rate=4;
	}
	else if(rate>0)
	{
		interest_rate=rate+4;
	}
	else {
		interest_rate=4;
	}
	interest=balance*interest_rate/100;
	return interest_rate;
}

double GetWithdrawalLimit(int limit)
{ 
	if(limit>0)
	{
		withdraw_lim=withdraw_lim+limit;
	}
	return withdraw_lim;
}

void displaySBP()
{
	System.out.println("\nBalance: "+balance+"\nInterest Amount: "+interest+"\nInterest Rate: "+interest_rate+"%");
	System.out.println("\nMinimum Balance Allowed: "+mini_bal_allowed+"\nMax WithDrawal Limit: "+withdraw_lim);
}
}