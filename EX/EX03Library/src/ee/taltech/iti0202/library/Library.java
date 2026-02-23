package ee.taltech.iti0202.library;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Represents a library that manages books and borrowing operations.
 * Each library instance maintains its own inventory and borrowing records.
 */
public class Library {
    private final String name;
    private final List<Book> booksInventory = new ArrayList<>();
    private final List<Book> booksBorrowed = new ArrayList<>();
    private final Map<Person, List<Book>> borrowingRecords = new java.util.HashMap<>();

    private int borrowedCount = 0;

    private static final List<Library> ALL_LIBRARIES = new ArrayList<>();

    /**
     * Creates a new library with the given name.
     * Automatically registers the library in the global list.
     *
     * @param name library name
     */
    public Library(String name) {
        this.name = name;
        ALL_LIBRARIES.add(this);
    }

    /**
     * Gets all registered libraries.
     * Static method providing access to the static list of all libraries.
     *
     * @return list of all libraries
     */
    public static List<Library> getAllLibraries() {
        return ALL_LIBRARIES;
    }

    /**
     * Gets all unique books across all libraries.
     * Uses Book.equals() to determine uniqueness (same title, author, and year).
     * Demonstrates static method working with static data structure.
     * <p>
     * Example: If Library A has "Clean Code" by Robert Martin (2008) and
     * Library B also has "Clean Code" by Robert Martin (2008), this method
     * returns only one book in the list.
     *
     * @return list of unique books across all libraries
     */
    public static List<Book> getAllUniqueBooks() {
        List<Book> listOfBooks = new ArrayList<>();

        for (Library library : ALL_LIBRARIES) {
            for (Book book : library.getAllBooks()) {
                if (!listOfBooks.contains(book)) {
                    listOfBooks.add(book);
                }
            }
        }

        return listOfBooks;
    }

    /**
     * Gets all books borrowed by a specific person across all libraries.
     * Static method that aggregates borrowing data from all libraries.
     *
     * @param person person to check
     * @return list of all books borrowed by the person from any library, empty list if none
     */
    public static List<Book> getAllBooksBorrowedBy(Person person) {
        List<Book> booksBorrowed = new ArrayList<>();

        for (Library library : ALL_LIBRARIES) {
            if (library.getBooksBorrowedBy(person) != null) {
                booksBorrowed.addAll(library.getBooksBorrowedBy(person));
            }
        }

        return booksBorrowed;
    }

    /**
     * Returns the library's name.
     *
     * @return library name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Adds a book to this library's inventory.
     * Sets the library as the book's owner.
     * Cannot add a book that already belongs to another library.
     *
     * @param book book to add
     * @return true if book was added successfully, false if book is null, already exists, or belongs to another library
     */
    public boolean addBook(Book book) {
        if (book == null || book.getOwner() != null || booksInventory.contains(book)) {
            return false;
        }

        booksInventory.add(book);
        book.setOwner(this);
        return true;
    }

    /**
     * Removes a book from this library's inventory.
     * Can only remove books that belong to this library.
     *
     * @param book book to remove
     * @return true if book was removed successfully, false otherwise
     */
    public boolean removeBook(Book book) {
        if (book == null || book.getOwner() != this || !booksInventory.contains(book) || book.getStatus()
                .equals(BookStatus.BORROWED) || booksBorrowed.contains(book)) {
            return false;
        }

        booksInventory.remove(book);
        book.setOwner(null);
        return true;
    }

    /**
     * Borrows a book for a person.
     * Method overloading: accepts Book object.
     *
     * @param book   book to borrow
     * @param person person borrowing the book
     * @return true if borrowing was successful, false otherwise
     */
    public boolean borrowBook(Book book, Person person) {
        if (book == null || person == null || !booksInventory.contains(book) || booksBorrowed.contains(book)) {
            return false;
        }

        booksInventory.remove(book);
        booksBorrowed.add(book);
        if (!borrowingRecords.containsKey(person)) {
            borrowingRecords.put(person, new ArrayList<>());
        }
        borrowingRecords.get(person).add(book);

        book.setStatus(BookStatus.BORROWED);
        book.setBorrower(person);

        borrowedCount++;

        return true;
    }

    /**
     * Borrows a book for a person.
     * Method overloading: accepts book ID.
     *
     * @param bookId ID of the book to borrow
     * @param person person borrowing the book
     * @return true if borrowing was successful, false otherwise
     */
    public boolean borrowBook(int bookId, Person person) {
        Book bookToBorrow = findBookById(bookId);
        if (bookToBorrow == null) {
            return false;
        }

        return borrowBook(bookToBorrow, person);
    }

    /**
     * Returns a borrowed book.
     *
     * @param book book to return
     * @return true if return was successful, false otherwise
     */
    public boolean returnBook(Book book) {
        if (book == null || book.getOwner() != this || book.getStatus().equals(BookStatus.AVAILABLE)
                || !booksBorrowed.contains(book)) {
            return false;
        }

        booksBorrowed.remove(book);
        booksInventory.add(book);

        if (borrowingRecords.containsKey(book.getBorrower())) {
            borrowingRecords.get(book.getBorrower()).remove(book);
        }

        book.setStatus(BookStatus.AVAILABLE);
        book.setBorrower(null);

        return true;
    }

    /**
     * Finds a book by its ID in this library.
     *
     * @param id book ID
     * @return book with the given ID, or null if not found
     */
    public Book findBookById(int id) {
        for (Book book : booksInventory) {
            if (book.getId() == id) {
                return book;
            }
        }

        for (Book book : booksBorrowed) {
            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }

    /**
     * Gets all books borrowed by a specific person from this library.
     *
     * @param person person to check
     * @return list of books borrowed by the person, empty list if none
     */
    public List<Book> getBooksBorrowedBy(Person person) {
        return borrowingRecords.getOrDefault(person, new ArrayList<>());
    }

    /**
     * Gets the total number of times books have been borrowed from this library.
     * Instance method demonstrating per-library statistics.
     *
     * @return total borrow count for this library
     */
    public int getTotalBorrows() {
        return borrowedCount;
    }

    /**
     * Gets the total number of books in this library.
     * Instance method demonstrating per-library statistics.
     *
     * @return total book count for this library
     */
    public int getTotalBooks() {
        return this.booksInventory.size() + this.booksBorrowed.size();
    }

    /**
     * Gets all books in this library.
     *
     * @return list of all books
     */
    public List<Book> getAllBooks() {
        List<Book> allBooks = new ArrayList<>(this.booksInventory);

        allBooks.addAll(this.booksBorrowed);

        return allBooks;
    }
}
