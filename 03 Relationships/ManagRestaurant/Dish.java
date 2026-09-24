package ManagRestaurant;

public class Dish {
    private String name;
    private double price;
    private int prepTime;

    // constructor
    public Dish(String name, double price, int prepTime){
        this.name = name;
        this.price = price;
        this.prepTime = prepTime;
    }

    // display dish info
    public void displayInfo(){
        System.out.println(name);
        System.out.println(price);
        System.out.println(prepTime);
    }

        
}