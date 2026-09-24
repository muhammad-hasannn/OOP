package Game;

public class Main {
    
    public static void main(String[] args) {
        
        // task A: array of character
        Character[] characters = {new Warrior(), new Mage(), new Archer()};

        for(Character c : characters){
            c.attack(); // as all these methods are overridden in subclasses, so instance methods will be called
        }


        // task B: determining type of each object
        for(Character c : characters){
            if(c instanceof Warrior){
                System.out.println("a Warrior.");
            }
            else if(c instanceof Mage){
                System.out.println("a Mage.");
            }
            else{
                System.out.println("an Archer.");
            }
        }

        // task C: Downcasting
        // characters[0] = (Warrior)characters[0]; // this is allowed
        // but you are doing a useless cast. characters[0] is already a Warrior


        Warrior w = (Warrior)characters[0];
        Mage m = (Mage)characters[1]; 
        Archer a = (Archer)characters[2];

        
        w.useSowrd();
        m.castSpell();
        a.shootArrow();

        

    }
}