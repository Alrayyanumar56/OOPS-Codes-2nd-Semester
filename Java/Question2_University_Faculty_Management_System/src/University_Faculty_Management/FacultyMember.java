package University_Faculty_Management;


public class FacultyMember {
int facultyID;
String name;
int Courses_Assigned;
String Department;

FacultyMember(int f_ID,String N,int C_A,String D)
{
	facultyID=f_ID;
	name=N;
	Courses_Assigned=C_A;
	Department=D;
}

void displayInfo()
{
	System.out.println("\nName: "+name+"\nFaculty ID: "+facultyID + "\nCourses Assigned: "+Courses_Assigned+"\nDepartment: "+Department);
}
}
