package arrayOfObjects;

public class Main {
    public static void main(String[] args) {
        // Car car1 = new Car("Mustang", "red");
        // Car car2 = new Car("Lamborghini", "blue");
        // Car car3 = new Car("Ferrari", "yellow");

        // Car[] cars = { car1, car2, car3 };


        // this one bellow is known as anonymous object.
        Car[] cars = { new Car("Mustang", "red"),
                new Car("Lambo", "blue"),
                new Car("Ferrary", "yellow") };

        for (Car car : cars) {
            car.color = "black";
        }
        for (Car car : cars) {
            car.drive();
        }
    }
}
