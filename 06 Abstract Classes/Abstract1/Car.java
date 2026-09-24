package Abstract1;

public class Car extends Vehicle{
    private String type;

    // constructor
    public Car(String username, String type){
        super(username);
        this.type = type;
    }

    @Override
    public void start() {
        System.out.println("Car is started. " + type);
    }

    public void playMusic(){
        System.out.println(type + " is playing music.");
    }
}
