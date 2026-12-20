package inheritance;

public class Main {
    public static void main(String[] args) {
        /*
         * inheritance = One class inherits the attributes and methods from another
         * class.
         * Child <- Parent <- GrandParent
         */

        Cat cat = new Cat();
        Cow cow = new Cow();
        Plant plant = new Plant();

        cat.speak();
        System.out.println(cat.isAlive);
        cow.speak();
        cow.eat();
        plant.Photosynthesis();
        System.out.println(plant.isAlive);
        
    }
}
