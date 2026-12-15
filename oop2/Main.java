package oop2;

public class Main {
    public static void main(String[] args) {
        // Constructor = A special method to initialize objects. You can pass arguments
        // to a constructor and set up initial values.

        Student student1 = new Student("Syaihan", 24, 3.39);
        Student student2 = new Student("Daroini", 18, 3.79);

        System.out.println(student1.name);
        System.out.println(student2.name);

        student2.study();
        student1.study();
        System.out.println(student1.isEnrolled);
    }
}
