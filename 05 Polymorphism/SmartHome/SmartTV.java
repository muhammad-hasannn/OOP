package SmartHome;

public class SmartTV extends SmartDevice{
    private int currChannel;
    private int volume;

    // constructor    
    public SmartTV(String name) {
        super(name);
    }

    public void changeChannel(int channel){
        currChannel = channel;
        System.out.println("Channel changed to: " + currChannel);
    }

    public void adjustVolume(int level){
        volume = level;
        System.out.println("Volume is: " + volume);
    }

    public void streamApp(String appName){
        System.out.println(appName + " is streaming.");
    }


    
}
