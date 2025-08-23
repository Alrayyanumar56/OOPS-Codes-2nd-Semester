import java.util.Scanner;

public class LibraryTest {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Alrayyan Library System");

        System.out.print("Enter member name: ");
        String name = sc.nextLine();

        System.out.print("Enter account type (student/faculty): ");
        String type = sc.nextLine().toLowerCase();

        LibraryAccount account;
        if (type.equals("student")) {
        	StudentAccount Student =new StudentAccount(name,300,500);
            System.out.println("Enter No of Books You Want to Borrow: ");
            int book=sc.nextInt();
            if(book<5)
            {
            System.out.println("Borrowing "+book +" books...");
            Student.borrowBook(book);
            System.out.println("Enter No of Books You Want to Return late: ");
            int late=sc.nextInt();
            System.out.println("Returning "+late +" book late...");
            Student.returnLateBook(late);
            System.out.println("Calculating Penalty..");
            Student.calculatePenalty();
            Student.monthlyProcess();
            }
            else
            {
            	System.out.println("Error: You can't Borrow More Than 5 Books");
            }
            
        } 
        
        else if (type.equals("faculty")) {
        	FacultyAccount faculty = new FacultyAccount(name, 200, 400);
        	System.out.println("Enter No of Books You Want to Borrow: ");
            int book=sc.nextInt();
            System.out.println("Borrowing "+book +" books...");
            faculty.borrowBook(book);
            System.out.println("Enter No of Books You Want to Return late: ");
            int late=sc.nextInt();
            System.out.println("Returning "+late +" book late...");
            faculty.returnLateBook(late);
            System.out.println("Calculating Penalty..");
            faculty.calculatePenalty();
            faculty.monthlyProcess();
            
        } 
        
        else {
            System.out.println("Invalid account type!");
            return;
        }
        sc.close();
    }
}