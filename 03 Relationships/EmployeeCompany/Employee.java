package EmployeeCompany;

public class Employee {
    private String name;
    private double salary;
    
    // constructor
    public Employee(String name, double salary){
        this.name = name;
        this.salary = salary;
    }

    public String getName(){
        return name;
    }
    public double getSalary(){
        return salary;
    }

    // show detail
    public void showDetail(){
        System.out.println(name);
        System.out.println(salary);
    }
}
