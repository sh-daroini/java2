package aggregation;

public class Main {
    public static void main(String[] args) {
        // aggregation = Represents a "has a" relationship between objects. One object
        // contains another object as part of its structure. But the contained object/s
        // can exist Independently .

        Book book1 = new Book("Bumi", 440);
        Book book2 = new Book("Tentang Kamu", 524);
        Book book3 = new Book("Laskar Pelangi", 529);
        Book book4 = new Book("atomic habits", 320);

        Book[] books = {book1, book2, book3, book4};

        Library library = new Library("Grhatama Pustaka", 2016, books);

        library.displayInfo();
    }
}
