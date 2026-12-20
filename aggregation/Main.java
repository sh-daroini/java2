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
        Book book5 = new Book("A", 40);
        Book book6 = new Book("B", 24);
        Book book7 = new Book("C", 59);
        Book book8 = new Book("D", 32);

        Book[] books1 = {book1, book2};
        Book[] books2 = {book3, book4};
        Book[] books3 = {book5, book6};
        Book[] books4 = {book7, book8};

        Library library1 = new Library("Grhatama Pustaka", 2016, books1);
        Library library2 = new Library("ITB Library", 2002, books2);
        Library library3 = new Library("Green paper", 2026, books3);
        Library library4 = new Library("paginations blue", 2012, books4);

        Library[] libraries1= {library1, library2};
        Library[] libraries2= {library3, library4};

        City city1 = new City("Kuningan", libraries1);
        City city2 = new City("Cirebon", libraries2);

        City[] cities = {city1, city2};

        for(City city : cities) {
            city.displayInfo();
        }


        // for(Library library : libraries) {
        //     library.displayInfo();
        // }

        
    }
}
