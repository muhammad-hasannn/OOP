package Abstract2;

public class Civic extends Car{
    private int model;

    // constructor
    public Civic(String username, String type, int model) {
        super(username, type);
        this.model = model;
    }

    @Override
    public void start() {
        System.out.println("Civic is started. " + model);
    }

    // special feature of civic
    public void drift(){
        System.out.println("Civic is drifting.");
    }

    
}
