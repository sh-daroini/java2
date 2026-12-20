package wrapperClasses;

public class Main {
    public static void main(String[] args) {
        // Wrapper Classes = Allow primitive values (int, char, couble, boolean).
        // to be used as objects. "Wrap them in an object. "
        // Generally, don't wrap primitives unless you need an object. 
        // Allows use of the collections framework and static utility methods. 
        
        // Autoboxing
        Integer a = 7;
        Double b = 3.14;
        Boolean c = true;
        Character d = '$';

        // Unboxing
        int w = a;
        double x = b;
        boolean y = c;
        char z = d; 

        // If you ever need to convert a primitive data type into a string 
        // There is a two String method of these utility classes .

        //1. dataType into a string
        String ab = Integer.toString(123);
        String bc = Double.toString(3.24);
        String cd = Character.toString('#');
        String de = Boolean.toString(true);

        String s = ab + bc + cd + de;
        System.out.println(s);


        //2. String into a dataType.
        int h = Integer.parseInt("321");
        double i = Double.parseDouble("32.1");
        char j = "PEIFHo".charAt(0);
        boolean k = Boolean.parseBoolean("true");

        //--------------------------------------------

        char letter = 'c';

        // It will be great to verify user input. in this example below 
        System.out.println(Character.isLetter(letter));
        System.out.println(Character.isUpperCase(letter));

    }
}
