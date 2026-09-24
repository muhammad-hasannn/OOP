package Abstract2;

public class Main {
    public static void main(String[] args) {
        Vehicle myVehicle = new Civic("Muhammad Hasan", "SUV", 2022);

        myVehicle.greet();
        myVehicle.start();

        // myVehicle.drift();  // you know why we can't access
    }
}