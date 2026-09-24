package Library;

public class Book {
    
    // attributes
    private String title;
    private String author;
    private float price;
    
    // constructor
    public Book(String title, String author, float price){
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // setters
    public void setTitle(String title){
        this.title = title;
    }
    public void setAuthor(String author){
        this.author = author;
    }
    public void setprice(float price){
        this.price = price;
    }

    // getters
    public String getTitle(){
        return this.title; 
    }
    public String getAuthor(){
        return this.author;
    }
    public float getPrice(){
        return this.price;
    }

    public void displayInfo(){
        System.out.println("\nTitle: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

}