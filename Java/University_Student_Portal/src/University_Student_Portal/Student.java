package University_Student_Portal;

public class Student {
	String name;
    int age;
    String department;

    void register() {
        name = "Unknown";
        age = 0;
        department = "Undeclared";
        System.out.println("Registered with default values.");
    }
    
    void register(String n) {
        name = n;
        age = 0;
        department = "Undeclared";
        System.out.println("Registered student: " + name);
    }

    void register(String n, int a) {
        name = n;
        age = a;
        department = "Undeclared";
        System.out.println("Registered student: " + name + ", Age: " + age);
    }

    void register(String n, int a, String d) {
        name = n;
        age = a;
        department = d;
        System.out.println("Registered student: " + name + ", Age: " + age + ", Department: " + department);
    }

    void calculateGPA() {
        System.out.println("Calculating GPA for a general student (basic method).");
    }
}
