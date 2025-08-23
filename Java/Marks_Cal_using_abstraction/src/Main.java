public class Main {
    public static void main(String[] args) {
        A studentA = new A(85, 90, 80);
        B studentB = new B(75, 80, 70, 85);

        System.out.println("Student A Percentage: " + studentA.getPercentage() + "%");
        System.out.println("Student B Percentage: " + studentB.getPercentage() + "%");
    }
}