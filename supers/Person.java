package supers;

public class Person {
    String first;
    String last;

    Person(String first, String last) {
        this.first = first;
        this.last = last;
    }
    
    void fullName() {
        System.out.println(first + " " + last);
    }
}
