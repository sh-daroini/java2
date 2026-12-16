package abstraction;

public class Main {
    public static void main(String[] args) {
        // abstrack = Used to define abstract classes and methods .
        // Abstraction is the process of hiding implementation details and showing only the essential features. 
        // Abstract classes can't be instantiated directly.
        // Can contain "abstract" methods, (which must be implemented).
        // Can contain "concrete" methods, (which are inherited).   

        Circle circle = new Circle(12);

        System.out.println(circle.area());
        circle.display();
    }
}
