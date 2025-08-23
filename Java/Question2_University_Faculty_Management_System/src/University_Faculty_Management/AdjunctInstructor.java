package University_Faculty_Management;

public class AdjunctInstructor extends FacultyMember {
int Working_hrs;
int coursesTaught;
double paymentPerCourse;
double totalPayment;
String contractEndDate;

AdjunctInstructor(int f_ID, String N, int C_A, String D, int W, int Ct, double Ppc, double Tp, String Ced) {
    super(f_ID, N, C_A, D);
	Working_hrs=W;
	coursesTaught=Ct;
    paymentPerCourse=Ppc;
    totalPayment=Tp;
    contractEndDate=Ced;
}
void displayInfo()
{
	super.displayInfo();
	System.out.println("\nWorking hours: "+Working_hrs+"\nCourses Taught: "+coursesTaught+"\nPayment Per Course: "+paymentPerCourse);
	System.out.println("\nTotal Payment: "+totalPayment+"\nContract End Date: "+contractEndDate);
}
}
