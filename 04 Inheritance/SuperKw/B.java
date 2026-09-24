package SuperKw;

public class B extends A {
    
    public B(){
        super(10); // forcing it to calling the parameterized constructor of its super class
        System.out.println("Simple constructor of B.");
    }

    public B(int n){
        System.out.println("Paratmeterized constructor of B.");
    }
}
