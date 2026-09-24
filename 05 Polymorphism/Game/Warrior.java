package Game;

public class Warrior extends Character{
    
    @Override
    public void attack(){
        System.out.println("Warrior is attacking!");
    }

    public void useSowrd(){
        System.out.println("Warrior is attacking with sowrd.");
    }
}
