package supers;

public class Main {
    public static void main(String[] args) {
        // super = Refers to the parent class (subclass <= superclass).
        // Used in constructors and method overriding.
        // Calls the parent constructor to initialize attributes.
        
        // super -> parent, sub -> child.

        Person person = new Person("Uzi", "Wawi");
        Student student = new Student("Dedi", "Mulyadi", 3.39);
        Employee employee = new Employee("Syaihan", "Daroini", 50000);

        person.fullName();
        student.fullName();
        student.showGPA();

        employee.showSalary();

    }
}
