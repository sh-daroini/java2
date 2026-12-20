package ArrayList2;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        ArrayList<String> foods = new ArrayList<>(); 

        System.out.print("Enter the # of foods: ");
        int numOfFoods = scan.nextInt();
        scan.nextLine();

        int num = 1;
        for (int i = 1; i <= numOfFoods; i++) {
            System.out.print("Enter the food #" + num + ": ");
            String food = scan.nextLine();
            num++;
            foods.add(food);
        }

        System.out.println("Pesanan anda: ");
        for(String food : foods) {
            System.out.println(food);
        }
        // System.out.println(foods);

        scan.close();
    }
}
