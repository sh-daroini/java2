package polymorphism2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Animal animal;
        Scanner scan = new Scanner(System.in);
        boolean isAgain = true;

        while (isAgain) {
            System.out.print("What animal would you like? (1. cat, 2. cow): ");

            // 1. Validasi agar program tidak crash jika user mengetik huruf/simbol
            try {
                int choice = scan.nextInt();
                scan.nextLine(); // Membersihkan sisa buffer Enter (\n)

                if (choice == 1) {
                    animal = new Cat();
                    animal.speak();
                } else if (choice == 2) {
                    animal = new Cow();
                    animal.speak();
                } else {
                    System.out.println("Invalid choice. Please enter 1 or 2.");
                    continue; // Langsung ulang ke awal loop jika angka bukan 1 atau 2
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number (1 or 2).");
                scan.nextLine(); // Membuang input huruf yang salah dari buffer
                continue; // Langsung ulang ke awal loop
            }

            // 2. Validasi agar pertanyaan terus berulang sampai user mengetik 'y' atau 'n'
            while (true) {
                System.out.print("Play again? (y/n): ");
                String again = scan.nextLine().trim().toLowerCase();

                if (again.equals("n")) {
                    isAgain = false;
                    System.out.println("You have a great day sir!");
                    break;
                } else if (again.equals("y")) {
                    isAgain = true;
                    break;
                } else {
                    System.out.println("Please type 'y' or 'n' only.");
                }
            }
        }

        scan.close();
    }
}
