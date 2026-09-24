package Game;

public class Mage extends Character{
    
    @Override
    public void attack() {
        System.out.println("Mage is attacking!");
    }

    public void castSpell(){
        System.out.println("Mage is casting spell.");
    }
}
