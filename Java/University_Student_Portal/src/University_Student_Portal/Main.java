package University_Student_Portal;

public class Main {

	public static void main(String[] args) {
		Student s1 = new Student();
        s1.register();

        Student s2 = new Student();
        s2.register("Ali");

        Student s3 = new Student();
        s3.register("Sara", 20);

        Student s4 = new Student();
        s4.register("Ahsan", 22, "Engineering");

        
        Student std = new Student();
        std.calculateGPA();

        GraduateStudent grad = new GraduateStudent();
        grad.calculateGPA();
    }
}