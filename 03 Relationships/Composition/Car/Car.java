package Composition.Car;

public class Car {
    private String name;
    private int model;
    private Engine engine;

    public Car(String name, int model, String type){
        this.name = name;
        this.model = model;
        this.engine = new Engine(type);
    }

    public void start(){
        engine.start();
        System.out.println(name + " with model " + model + " is started.");
    }
}
