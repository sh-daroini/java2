package compotitions;

public class Main {
    public static void main(String[] args) {
        // COMPOTITION = Represents a "part-of" a relationship between objects. 
        // For example, an engine is part of a car.
        // Allows complex objects to be constructed from smaller objects.

        Car car = new Car("Corvette", 2025, "V8");

        car.start();

        System.out.println(car.engine.type);
    }
}
