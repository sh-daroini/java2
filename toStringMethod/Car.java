package toStringMethod;

public class Car {
    String make;
    int year;

    Car(String make, int year) {
        this.make = make;
        this.year = year;
    }

    // void showCar() {
    //     System.out.println(this.year + " " + this.make);
    // }

    public String toString() {
        return this.year + " " + this.make;
    }
}
