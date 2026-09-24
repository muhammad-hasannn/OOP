package ManagRestaurant;
import java.util.List;
import java.util.ArrayList;

public class Restaurant {
    private String name;
    private List<Chef> c;

    
    
    // contructor
    public Restaurant(String name){
        this.name = name;
        c = new ArrayList<>();
    }

    // add chef
    public void addChef(Chef c){
        this.c.add(c);
    }

    // dispplay all chef
    public void displayAllChef(){
        for(Chef ch : c){
            ch.chefInfo();
        }
    }

    public static void main(String[] args) {
        


        Dish d1 = new Dish("Biryani", 100, 20);
        Dish d2 = new Dish("Nihari", 200, 50);
        Dish d3 = new Dish("Pulao", 300, 30);

        Chef c1 = new Chef("Ghafoor");
        c1.addDish(d1);
        c1.addDish(d3);

        Chef c2 = new Chef("Ghisayla");
        c2.addDish(d2);

        Restaurant r = new Restaurant("Lal kila");

        r.addChef(c1);
        r.addChef(c2);

        r.displayAllChef();
        

        
        System.out.println(r.name); // just to remoce warning
        
    }
}