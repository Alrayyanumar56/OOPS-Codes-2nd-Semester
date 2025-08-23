public class FacultyAccount extends LibraryAccount {
	FacultyAccount(String M, double P, double F) {
		super(M, P, F);
	}
	@Override
	void borrowBook(int no_of_Books)
	{
			No_of_Books_Borrowed_This_Month=No_of_Books_Borrowed_This_Month+no_of_Books;
	}
	@Override
	double calculatePenalty() 
	{
		if(No_of_Books_returned_late>2) {
	return (No_of_Books_returned_late-2)*penalty_charges;
	}
		else {
			System.out.println("No penality for faculty for less than 2 books");
			return 0;
		}
	}
	@Override
	void monthlyProcess()
	{
        System.out.println("\n--- Monthly Summary for Faculty Member: ---");
		System.out.println("Member Name: "+Membername+"\nBooks borrowed: "+No_of_Books_Borrowed_This_Month);
		System.out.println("Late returns: "+No_of_Books_returned_late);
        System.out.println("Penalty: Rs. " + calculatePenalty());
        System.out.println("Membership Fee: Rs. " + Monthly_membership_fee);
		System.out.println("Total Amount Due: Rs. " + (calculatePenalty() + Monthly_membership_fee));

	}

}
