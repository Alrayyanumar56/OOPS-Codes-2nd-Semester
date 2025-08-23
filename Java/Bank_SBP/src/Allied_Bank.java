public class Allied_Bank extends SBP {

	Allied_Bank(double bal) {
		this.balance = bal;
	}
	double GetInterestRate(double rate)
	{
		return super.GetInterestRate(rate);
	}
	double GetWithdrawalLimit(int limit)
	{
		return super.GetWithdrawalLimit(limit);
	}
	}