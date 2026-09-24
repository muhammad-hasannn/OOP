package ManageLibrary;

public class Book {
    private String title;
    private String author;
    private float price;
    private boolean isAvailable;

    // constructor
    public Book(String title, String author, float price, boolean isAvailable){
        this.title = title;
        this.author = author;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    // setters
    public void setTitle(String title){
        this.title = title;
    }
    public void setAuthor(String author){
        this.author = author;
    }
    public void setPrice(float price){
        this.price = price;
    }
    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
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
    public boolean getAvailability(){
        return this.isAvailable;
    }

    // method to display info
    public void displayInfo(){
        System.out.println("\nTitle: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("Availability: " + isAvailable);
    }

    // method to mark as issued (change availability)
    public void markAsIssued(){
        isAvailable = false;
    }
    
    // mark as returned
    public void markAsReturned(){
        isAvailable = true;
    }

}