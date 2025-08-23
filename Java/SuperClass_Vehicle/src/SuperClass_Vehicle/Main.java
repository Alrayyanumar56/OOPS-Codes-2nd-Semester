package SuperClass_Vehicle;

public class Main {
    public static void main(String[] args) {
        SportsCar myCar = new SportsCar();
        myCar.color = "Black";
        myCar.exhaust = "Dual Exhaust";
        myCar.enableTurbo();

        System.out.println("Color: " + myCar.color);
        System.out.println("Exhaust: " + myCar.exhaust);
    }
}
  