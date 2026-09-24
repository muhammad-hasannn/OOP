package TeachDepart;
import java.util.List;
import java.util.ArrayList;

public class Department {
    private String name;
    List<Teacher> t = new ArrayList<>();

    // constructor
    public Department(String name, List<Teacher> t){
        this.name = name;
        this.t = t;
    }

    // show professors dept wise
    public void showTeacher(){
        System.out.println(name);
        for(Teacher tc: t){
            System.out.println(tc.getName());
        }
    }
}
