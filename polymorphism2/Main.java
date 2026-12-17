package polymorphism2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // runtime/dynamic polymorphism = when the method that gets executed is decided
        // ****************************** at runtime based on the actual type of the
        // object

        Animal animal;

        Scanner scan = new Scanner(System.in);

        boolean isAgain = true;

        while (isAgain) {

            System.out.print("What animal would u like? (1. cat, 2. cow): ");
            int choice = scan.nextInt();
            scan.nextLine();

            if (choice == 1) {
                animal = new Cat();
                animal.speak();
            } else if (choice == 2) {
                animal = new Cow();
                animal.speak();
            } else {
                System.out.println("Invalid choice");
                continue;
            }

            System.out.print("Play again? (y/n): ");
            String again = scan.nextLine().toLowerCase();
            
            if (again.equals("n")) {
                isAgain = false;
                System.out.println("U have a gread day sir!");
            } else if(again.equals("y")) {
                isAgain = true;
            }
        }

        scan.close();
    }
}
