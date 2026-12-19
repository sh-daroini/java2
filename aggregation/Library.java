package aggregation;

public class Library {
    String name;
    int year;
    Book[] books;

    Library(String name, int year, Book[] books) {
        this.name = name;
        this.year = year;
        this.books = books;
    }

    void displayInfo() {
        int num = 1;
        System.out.println("**********************");
        System.out.println(this.name + " library founded in " + this.year);
        System.out.println("**********************");
        System.out.println("Book list: ");
        for (Book book : books) {
            System.out.print(num + ". ");
            book.displayInfo();
            num++;
        }
    }
}
