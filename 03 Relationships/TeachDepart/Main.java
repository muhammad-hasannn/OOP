package TeachDepart;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Teacher t1 = new Teacher("Ghafoor");
        Teacher t2 = new Teacher("Ghisayla");

        List<Teacher> teachers = new ArrayList<>();
        teachers.add(t1);
        teachers.add(t2);

        Department d1 = new Department("Wasooli", teachers);
        d1.showTeacher();

        Department d2 = new Department("Social Scieneces", teachers);
        d2.showTeacher();
    }
}
