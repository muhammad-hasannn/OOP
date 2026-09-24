package EmployeeCompany;

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee("Hasan", 100000);
        Employee e2 = new Employee("Ghafoor", 200000);
        Employee e3 = new Employee("Ghisayla", 300000);

        Company c1 = new Company("Very Good Company");
        c1.addEmployee(e1);
        c1.addEmployee(e2);
        c1.addEmployee(e3);

        System.out.println("Before: Employees of company");
        c1.displayEmployee();

        System.out.println("Before: Details of all employees");
        e1.showDetail();
        e2.showDetail();
        e3.showDetail();

        // removing compnay
        c1 = null;

        System.out.println("After: Details of all employees");
        e1.showDetail();
        e2.showDetail();
        e3.showDetail();
    }
    
}