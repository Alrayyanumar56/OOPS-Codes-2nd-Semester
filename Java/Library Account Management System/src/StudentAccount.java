public class StudentAccount extends LibraryAccount {
	StudentAccount(String M, double P, double F) {
		super(M, P, F);
	}
	@Override
	void borrowBook(int no_of_Books)
	{
		    No_of_Books_Borrowed_This_Month += no_of_Books;
}
	@Override
	double calculatePenalty() 
	{
	return No_of_Books_returned_late*penalty_charges;
	}
	@Override
	void monthlyProcess()
	{
        System.out.println("\n--- Monthly Summary for Student: ---");
		System.out.println("Member Name: "+Membername+"\nBooks borrowed: "+No_of_Books_Borrowed_This_Month);
		System.out.println("Late returns: "+No_of_Books_returned_late);
        System.out.println("Penalty: Rs. " + calculatePenalty());
        System.out.println("Membership Fee: Rs. " + Monthly_membership_fee);
		System.out.println("Total Amount Due: Rs. " + (calculatePenalty() + Monthly_membership_fee));

	}
}
