package aggregation;

public class City {
    String name;
    Library[] libraries;

    City(String name, Library[] libraries) {
        this.name = name;
        this.libraries = libraries;
    }

    void displayInfo() {
        for(Library library : libraries) {
            System.out.println("City: " + this.name + " ");
            library.displayInfo();
            System.out.println();
        }
    }
}
