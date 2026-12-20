package ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        // ArrayList = A resizable array that stores objects (autoboxing).
        // Arrays are fixed in size, but `ArrayList` can change.

        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Avocado");
        fruits.add("Carrot");
        fruits.add("Lettuce");
        fruits.add("Mango");

        fruits.remove(3);
        fruits.set(3, "Cocunut");

        Collections.sort(fruits);
        System.out.println(fruits);
        System.out.println(fruits.get(2));
        System.out.println(fruits.size());

        int num = 1;
        for (String fruit : fruits) {
            System.out.println(num + ". " + fruit);
            num++;
        }

    }
}
