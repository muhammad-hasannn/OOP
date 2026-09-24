package Abstract1;

public class Main {
    public static void main(String[] args) {
        Vehicle myVehicle = new Car("muhammadhasan", "all wheeel");

        myVehicle.greet();
        myVehicle.start();

        // obj.playMusic(); // can't do this, as the reference is of Vehicle

        // downcasting
        Car myCar = (Car)myVehicle;

        myCar.greet();
        myCar.playMusic();
    }
}
