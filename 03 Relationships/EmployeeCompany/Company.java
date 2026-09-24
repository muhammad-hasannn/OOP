package EmployeeCompany;
import java.util.List;
import java.util.ArrayList;

public class Company {
    private String name;
    private List<Employee> e;

    // constructor
    public Company(String name){
        this.name = name;
        e = new ArrayList<>();
    }

    // add employee
    public void addEmployee(Employee e){
        this.e.add(e);
    }

    // remove employee
    public void removeEployee(int index){
        if(index < 0 || index >= e.size()){
            System.out.println("No enough employees are added.");
        }
        else{
            this.e.remove(index);
            System.out.println("Removed.");
        }
    }

    // display all employee
    public void displayEmployee(){
        System.out.println("Company name:" + name);
        for(Employee ep : e){
            System.out.println("\nEmployee name: " + ep.getName());
            System.out.println("\nEmployee salary: " + ep.getSalary());
        }
    }

    // to show company's total salary expense
    public double totalSalaryExp(){
        double tSal = 0.0;
        for(Employee ep : e){
            tSal += ep.getSalary();
        }
        return tSal;
    }


}
