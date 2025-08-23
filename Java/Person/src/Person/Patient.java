package Person;

public class Patient extends Person {
String diseaseType="Namonia";
String recommendedMedicine="Pandoll";

void print()
{
	System.out.println("Person Name: "+ personName +"Person age: " + age);
	System.out.println("Disease Type: "+ diseaseType +"Recommended Medicine: " + recommendedMedicine);
}
}
