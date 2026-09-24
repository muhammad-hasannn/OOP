package Mobile;

public class Main {
    public static void main(String[] args) {
        
        CellPhone obj = new SmartPhone(); // giving reference of cellphone
        // using smartphone as cellphone

        // SmartPhone obj2 = new CellPhone(); 
        // when someone asked you for a SmartPhone you can't give him a CellPhone

        obj.call(); // call from smartphone (method overridden)

        //obj.msg(78);
        // at this moment it is acting as CellPhone
    }
}
