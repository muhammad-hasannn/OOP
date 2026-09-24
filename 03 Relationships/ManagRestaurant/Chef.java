package ManagRestaurant;

import java.util.List;
import java.util.ArrayList;

public class Chef {
    private String name;
    private List<Dish> d; // disher which he can prepare

    // constructor
    public Chef(String name){
        this.name = name;
        d = new ArrayList<>();
    }

    // add dish
    public void addDish(Dish d){
        this.d.add(d);
    }

    // display info
    public void chefInfo(){
        System.out.println(name);
        System.out.println("Dishes " + name + " can prepare:");
        for(Dish di : d){
            di.displayInfo();
        }
    }

}