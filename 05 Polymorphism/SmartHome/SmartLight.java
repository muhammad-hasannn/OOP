package SmartHome;

public class SmartLight extends SmartDevice{
    private int brightness;
    private String color;

    // constructor
    public SmartLight(String name){
        super(name);
    }

    public void setBrightness(int level){
        brightness = level;
        System.out.println("Brightness is set to " + brightness);
    }

    public void setColor(String color){
        this.color = color;
        System.out.println("Color is set to " + this.color);
    }
}
