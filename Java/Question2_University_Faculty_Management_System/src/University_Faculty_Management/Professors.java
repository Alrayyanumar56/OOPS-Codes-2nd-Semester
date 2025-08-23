package University_Faculty_Management;

public class Professors extends FacultyMember{
	String Rank;
	boolean isDepartmentChair;
	double salary;
	int yearsOfExperience;
	
	 Professors(int f_ID, String N, int C_A, String D, String R, boolean Dc, double S, int E) {
	        super(f_ID, N, C_A, D);
		Rank=R;
		isDepartmentChair=Dc;
		salary=S;
		yearsOfExperience=E;
	}
	
	void displayInfo()
	{
		super.displayInfo();
		System.out.println("\nRank: "+Rank+"\nDepartment Chair: "+isDepartmentChair+"\nSalary: "+salary+"\nYears Of Experience: "+yearsOfExperience);
	}
}
