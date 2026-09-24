package LibraryAsso;
import java.util.List;
import java.util.ArrayList;

public class Library {
    
    private String name;
    
    // List<Book> b = new ArrayList<>(); // why you creating list now? create it in constructor when a library is created.
    List<Book> b;

    // constructor
    public Library(String name){
        this.name = name;
        this.b = new ArrayList<>(); // creating a list of books
    }

    public void addBook(Book b){
        this.b.add(b);
    }

    public void displayBooks(){
        for(Book bk : b){
            bk.displayInfo();
        }
    }
    
    public static void main(String[] args) {

        // creating library
        Library l = new Library("Big library");

        System.out.println(l.name); // just to remove warning

        l.addBook(new Book("very good book", "Hasan", 1000));

        l.displayBooks();
        
    }
    
}