package Lists;
import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;

public class Student {

    private String name;
    private int rollNo;
    private double marks;

    // constructor
    public Student(String name, int rollNo, double marks){
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }
    

    // method to display details
    public void displayInfo(){
        System.out.println(name);
        System.out.println(rollNo);
        System.out.println(marks);
    }

    public static void main(String[] args) {
        
        List<Student> s = new ArrayList<>();

        s.add(new Student("Ghafoor", 10, 100));
        s.add(new Student("Hasan", 11, 99));
        s.add(new Student("Ghisayla", 12, 98));

        // System.out.println(s);
        // s is object array, so this will print address

        for(Student stu : s){
            stu.displayInfo();
            System.out.println();
        }

        // removing student
        s.remove(1);

        // inserting another
        s.add(1, new Student("Imran Khan", 804, 1000));

        // now converting that into linked list

        s = new LinkedList<>(s);

        System.out.println();
        for(Student stu : s){
            stu.displayInfo();
        }
      
    }
}