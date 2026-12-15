package oop;

public class Car {

    // these things below known as attributes, they are things that an object has,
    // in this case Car object
    String make = "Ford";
    String model = "mustang";
    int year = 2025;
    double price = 58000.99;
    boolean isRunning = false;

    void start() {
        isRunning = true;
        System.out.println("the car start");
    }
    
    void stop() {
        isRunning = false;
        System.out.println("the car stopped");
    }
}
