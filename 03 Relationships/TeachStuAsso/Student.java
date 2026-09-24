package TeachStuAsso;

public class Student {
    private String name;
    private Teacher teacher;

    // constructor
    public Student(String name, Teacher teacher) {
        this.name = name;
        this.teacher = teacher;
    }

    // method to show details
    public void showDetails(){
        System.out.println(name + " is taught by " + teacher.getName());
    }

    public static void main(String[] args) {
        Student s = new Student("Hasan", new Teacher("Ghafoor"));

        s.showDetails();
    }

    
}
