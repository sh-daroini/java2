package getterSetter;

public class Car {
    private final String make;
    private String model;
    private int price;

    Car(String make, String model, int price) {
        this.make = make;
        this.model = model;
        this.price = price;
    }

    String getMake() {
        return this.make;
    }

    String getModel() {
        return this.model;
    }

    String getPrice() {
        return "$" + this.price;
    }

    void setModel(String model) {
        this.model = model;
    }
    
    void setPrice(int price) {
        if(price < 0) {
            System.out.println("price can't be lower than 0");
        } else {
            this.price = price;
        }
    }
}
