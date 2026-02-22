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
    private Map<Person, List<Book>> borrowingRecords;

    /**
     * Creates a new library with the given name.
     * Automatically registers the library in the global list.
     *
     * @param name library name
     */
    public Library(String name) {
        this.name = name;
    }

    /**
     * Gets all registered libraries.
     * Static method providing access to the static list of all libraries.
     *
     * @return list of all libraries
     */
    public static List<Library> getAllLibraries() {
        return null;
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
        return null;
    }

    /**
     * Gets all books borrowed by a specific person across all libraries.
     * Static method that aggregates borrowing data from all libraries.
     *
     * @param person person to check
     * @return list of all books borrowed by the person from any library, empty list if none
     */
    public static List<Book> getAllBooksBorrowedBy(Person person) {
        return null;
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
        if (book == null || book.getOwner() != this || !booksInventory.contains(book)) {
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
        return false;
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
        return false;
    }

    /**
     * Returns a borrowed book.
     *
     * @param book book to return
     * @return true if return was successful, false otherwise
     */
    public boolean returnBook(Book book) {
        return false;
    }

    /**
     * Finds a book by its ID in this library.
     *
     * @param id book ID
     * @return book with the given ID, or null if not found
     */
    public Book findBookById(int id) {
        return null;
    }

    /**
     * Gets all books borrowed by a specific person from this library.
     *
     * @param person person to check
     * @return list of books borrowed by the person, empty list if none
     */
    public List<Book> getBooksBorrowedBy(Person person) {
        return null;
    }

    /**
     * Gets the total number of times books have been borrowed from this library.
     * Instance method demonstrating per-library statistics.
     *
     * @return total borrow count for this library
     */
    public int getTotalBorrows() {
        return booksBorrowed.size();
    }

    /**
     * Gets the total number of books in this library.
     * Instance method demonstrating per-library statistics.
     *
     * @return total book count for this library
     */
    public int getTotalBooks() {
        return this.booksInventory.size();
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
