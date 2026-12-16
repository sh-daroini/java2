package toStringMethod;

public class Main {
    public static void main(String[] args) {
        // .toString() = Method inherited from the `Object` class. Used to return a
        // string representation of an object. By default, It returns a hash code as a
        // unique identifier. It can be overridden to provide meaningful details.

        Car car = new Car("Mustang", 2026);

        System.out.println(car);
    }
}
