package SmartHome;

public class Main {
    public static void main(String[] args) {
        
        Controller c = new Controller();

        SmartTV t1 = new SmartTV("Bedroom TV");
        SmartTV t2 = new SmartTV("Lounge TV");

        SmartLight l1 = new SmartLight("Room 1 Light");
        SmartLight l2 = new SmartLight("Room 2 Light");

        SmartSpeaker s1 = new SmartSpeaker("Room speaker");

        
                
        c.addDevice(t1);
        c.addDevice(t2);
        c.addDevice(l1);
        c.addDevice(l2);
        c.addDevice(s1);

        System.out.println();
        c.turnOnAllDevices();
        System.out.println();

        c.controlTV(t2, 23);

        System.out.println();

        c.dimLights(l1, 50);

        c.nightMode();

    }
}
