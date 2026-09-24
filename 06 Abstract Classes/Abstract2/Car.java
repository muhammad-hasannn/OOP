package Abstract2;

abstract public class Car extends Vehicle{
    private String type;

    // constructor
    public Car(String username, String type){
        super(username);
        this.type = type;
    }

    // @Override                                             // we have multiple type of car
    // public void start() {                                 // how can we start it here
    //     System.out.println("Car is started. " + type);
    // }

    // a standard is set that all car will play music
    public void playMusic(){
        System.out.println(type + " is playing music.");
    }
}
