package ToString;

public class Laptop {
    private String brand;
    private int price;

    // constructor
    public Laptop(String brand, int price){
        this.brand = brand;
        this.price = price;
    }

    // representing object textually
    public String toString(){
        return brand + " : " + price;
    }
}
