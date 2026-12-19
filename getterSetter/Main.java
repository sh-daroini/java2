package getterSetter;

public class Main {
    public static void main(String[] args) {
        // They help protect object data and add rules for accessing or modifying them. 
        // GETTERS = Methods that make a field READABLE
        // SETTERS = Methods that make a field WRITABLE 


        Car car = new Car("Toyota", "family", 5000);

        car.getMake();
        car.setPrice(2000);

        System.out.println(car.getMake() + " with the model " + car.getModel() + "'s is: " + car.getPrice());

        
    }
}
