package ee.taltech.iti0202.library;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        // --- Book constructors ---
        System.out.println("=== Book constructors ===");
        Book b1 = new Book("Clean Code", "Martin", "978-0132350884", 2008);
        Book b2 = new Book("Refactoring", "Fowler", 1999); // no ISBN
        Book b3 = new Book("Effective Java", "Bloch");     // year defaults to current year
        System.out.println(b1);
        System.out.println(b2);
        System.out.println(b3);

        // --- BookStatus and isAvailable ---
        System.out.println("\n=== Status / isAvailable ===");
        System.out.println(b1.getStatus());      // AVAILABLE
        System.out.println(b1.isAvailable());    // true

        // --- Person ---
        System.out.println("\n=== Person ===");
        Person alice = new Person("Alice");
        Person bob = new Person("Bob");
        System.out.println(alice);
        System.out.println(bob);

        // --- Library: addBook ---
        System.out.println("\n=== addBook ===");
        Library lib = new Library("City Library");
        System.out.println(lib.addBook(b1)); // true
        System.out.println(lib.addBook(b2)); // true
        System.out.println(lib.addBook(b1)); // false - already added
        System.out.println(lib.getTotalBooks()); // 2

        // --- borrowBook (by object and by ID) ---
        System.out.println("\n=== borrowBook ===");
        System.out.println(lib.borrowBook(b1, alice));           // true
        System.out.println(lib.borrowBook(b1, bob));             // false - already borrowed
        System.out.println(lib.borrowBook(b2.getId(), alice));   // true (by ID)
        System.out.println(b1.getStatus());                      // BORROWED
        System.out.println(b1.getBorrower().getName());          // Alice
        System.out.println(lib.getTotalBorrows());               // 2

        // --- getBooksBorrowedBy ---
        System.out.println("\n=== getBooksBorrowedBy ===");
        List<Book> aliceBooks = lib.getBooksBorrowedBy(alice);
        System.out.println(aliceBooks.size()); // 2

        // --- returnBook ---
        System.out.println("\n=== returnBook ===");
        System.out.println(lib.returnBook(b1)); // true
        System.out.println(b1.getStatus());     // AVAILABLE
        System.out.println(b1.getBorrower());   // null

        // --- removeBook ---
        System.out.println("\n=== removeBook ===");
        System.out.println(lib.removeBook(b2)); // false - still borrowed
        System.out.println(lib.returnBook(b2)); // true
        System.out.println(lib.removeBook(b2)); // true
        System.out.println(lib.getTotalBooks()); // 1

        // --- Static methods ---
        System.out.println("\n=== Static methods ===");
        Library lib2 = new Library("University Library");
        Book b4 = new Book("Clean Code", "Martin", "978-0132350884", 2008); // equal to b1
        lib2.addBook(b4);
        lib2.borrowBook(b4, bob);

        System.out.println("All libraries: " + Library.getAllLibraries().size()); // 2
        System.out.println("Unique books: " + Library.getAllUniqueBooks().size()); // 1 (b1==b4, counts once)
        System.out.println("Bob's borrows across all libs: " + Library.getAllBooksBorrowedBy(bob).size()); // 1
    }
}
