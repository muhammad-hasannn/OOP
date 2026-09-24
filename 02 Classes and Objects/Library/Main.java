package Library;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Good Book", "Hasan", 1000);
        Book b2 = new Book("Nice Book", "Anas", 500);

        b1.displayInfo();
        b2.displayInfo();
    }
}