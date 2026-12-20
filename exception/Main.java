package exception;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // exception = An event that interrupts the normal flow of a program .
        // (Dividing by zero, file not found, mismatch input type)
        // Surround any dangerous code with a try{} block
        // try{}, catch(), finally{}

        

        try (Scanner scan = new Scanner(System.in)){
            System.out.print("Enter a number: ");
            int choice = scan.nextInt();
            System.out.println(choice);
        }
        catch(InputMismatchException e) {
            System.out.println("That was not a number!");
        }
        catch(ArithmeticException e) {
            System.out.println("You can't devide by zero;");
        }
        catch(Exception e) {
            // Safety net 
            System.out.println("Somethin' ain't right!");
        } finally {
            // scan.close();
            System.out.println("This always executes. ");
        }

    }
}
