package Mobile;

public class SmartPhone extends CellPhone{
    
    // overriding
    public void call(){
        System.out.println("Calling from smartphone");
    }

    // overloading
    public void msg(int time){
        System.out.println("Message sent at: " + time);
    }

    public void playGame(){
        System.out.println("Playing game in smart phone...");
    }
}
