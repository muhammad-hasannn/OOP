package Abstract2;

abstract public class Vehicle {
    private String username;

    // constructor
    public Vehicle(String username){
        this.username = username;
    }

    public void greet(){
        System.out.println("Welcome \'" + username + "\', have a safe journey:)" );
    }

    abstract public void start();
}
