package SmartHome;

public class SmartDevice {
    private String name;
    private boolean isOn;

    // constructor
    public SmartDevice(String name){
        this.name = name;
        this.isOn = false;
    }

    public void turnOn(){
        isOn = true;
        System.out.println("SmartDevice: " + name + " is turned on.");
    }

    public void turnOff(){
        isOn = false;
        System.out.println("SmartDevice: " + name + " is turned off.");
    }

    public void getStatus(){}
}
