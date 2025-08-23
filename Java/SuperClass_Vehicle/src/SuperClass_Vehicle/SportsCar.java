package SuperClass_Vehicle;

public class SportsCar extends Car {
    String exhaust;
    boolean turboEnabled;

    public void enableTurbo() {
        if (turboEnabled) {
            System.out.println("Turbo is already enabled!");
        } else {
            turboEnabled = true;
            System.out.println("Turbo enabled! Zoom Zoom!");
        }
    }
}