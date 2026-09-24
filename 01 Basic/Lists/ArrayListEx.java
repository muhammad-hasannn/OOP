/*
 * an example two undersstand lists
 */

 
package Lists;
import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;


public class ArrayListEx {

    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");

        System.out.println(fruits);

        fruits = new LinkedList<>(fruits);

        System.out.println(fruits);

        fruits.add("Lemon");

        System.out.println(fruits);
    }
}