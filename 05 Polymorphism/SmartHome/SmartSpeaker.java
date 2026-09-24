package SmartHome;

public class SmartSpeaker extends SmartDevice{
    private int volume;
    private String currSong;

    // constructor
    public SmartSpeaker(String name) {
        super(name);
    }

    public void playMusic(String song){
        currSong = song;
        System.out.println(currSong + " is playing...");
    }

    public void adjustVolume(int level){
        volume = level;
        System.out.println("Volume is set to " + volume);
    }

    public void voiceCommand(String command){
        System.out.println(command + " executed.");
    }
}
