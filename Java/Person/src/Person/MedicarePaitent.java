package Person;

public class MedicarePaitent extends Patient {
String nameofHospital="Al Shifa";
String nameoftheWard="Emergency";
int roomNumber=101;

void print()
{
	System.out.println("\nPerson Name: "+ personName +"\nPerson age: " + age);
	System.out.println("\nDisease Type: "+ diseaseType +"\nRecommended Medicine: " + recommendedMedicine);
	System.out.println("\nName of Hospital: "+ nameofHospital +"\nName of the Ward: " + nameoftheWard + "\nRoom Number: "+roomNumber);
}
}
