package methodOverriding;

public class Main {
    public static void main(String[] args) {
        // method overriding = When a subclass provides its own implementations of a
        // method that is already defined. Allows for code reusability and gives a
        // specific implementations.

        Cat cat = new Cat();
        Fish fish = new Fish();

        cat.move();
        fish.move();
    }
}
