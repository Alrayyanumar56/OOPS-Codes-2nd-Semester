public abstract class LibraryAccount {
String Membername;
int No_of_Books_Borrowed_This_Month=0;
int No_of_Books_returned_late=0;
double penalty_charges;
double Monthly_membership_fee;

LibraryAccount(String M,double P,double F)
{
	Membername=M;
	penalty_charges=P;
	Monthly_membership_fee=F;
}

void borrowBook(int no_of_Books)
{
	No_of_Books_Borrowed_This_Month=No_of_Books_Borrowed_This_Month+no_of_Books;
}

int returnLateBook(int no_of_Books)
{
	No_of_Books_returned_late=No_of_Books_returned_late+no_of_Books;
	return No_of_Books_returned_late;
}

abstract double calculatePenalty();
abstract void monthlyProcess();
}
