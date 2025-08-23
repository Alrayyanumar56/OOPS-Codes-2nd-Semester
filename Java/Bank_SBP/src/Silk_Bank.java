
public class Silk_Bank extends SBP {
Silk_Bank(double bal)
{
	this.balance=bal;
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
