package coreexample;

 class Engine {
    public void start() {
        System.out.println("Engine started...");
    }
}

public class Car {

    private Engine engine;

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void drive() {
        engine.start();
        System.out.println("Car is driving...");
    }
}