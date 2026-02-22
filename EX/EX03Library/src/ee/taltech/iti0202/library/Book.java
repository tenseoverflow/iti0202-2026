package ee.taltech.iti0202.library;

import java.time.Year;
import java.util.Objects;

/**
 * Represents a library book.
 * Each book has a unique ID that is automatically generated.
 */
public class Book {
    private static int nextId = 1;
    private final int id;
    private final String title;
    private final String author;
    private final String isbn;
    private final int publicationYear;
    private Person borrower;
    private BookStatus status;
    private Library owner;

    /**
     * Creates a new book with all details.
     *
     * @param title           book title
     * @param author          book author
     * @param isbn            book ISBN code
     * @param publicationYear book publication year
     */
    public Book(String title, String author, String isbn, int publicationYear) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.id = getAndIncrementNextId();
        this.status = BookStatus.AVAILABLE;
    }

    /**
     * Creates a new book without ISBN (older books may not have one).
     *
     * @param title           book title
     * @param author          book author
     * @param publicationYear book publication year
     */
    public Book(String title, String author, int publicationYear) {
        this(title, author, null, publicationYear);
    }

    /**
     * Creates a new book with only title and author.
     * Publication year defaults to current year.
     *
     * @param title  book title
     * @param author book author
     */
    public Book(String title, String author) {
        this(title, author, null, Year.now().getValue());
    }

    /**
     * Returns the next book ID and increments it by one.
     * Used for generating unique book IDs.
     *
     * @return next available ID
     */
    public static int getAndIncrementNextId() {
        return nextId++;
    }

    /**
     * Returns the book's unique identifier.
     *
     * @return book ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the book's title.
     *
     * @return book title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the book's author.
     *
     * @return book author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Returns the book's ISBN code.
     *
     * @return book ISBN or null if ISBN is not available
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Returns the book's publication year.
     *
     * @return book publication year
     */
    public int getPublicationYear() {
        return publicationYear;
    }

    /**
     * Returns the person who has borrowed the book.
     *
     * @return borrower or null if book is not borrowed
     */
    public Person getBorrower() {
        return borrower;
    }

    /**
     * Sets the book's borrower.
     *
     * @param borrower person who borrows the book
     */
    public void setBorrower(Person borrower) {
        this.borrower = borrower;
    }

    /**
     * Returns the book's status.
     *
     * @return book status (AVAILABLE, BORROWED, etc.)
     */
    public BookStatus getStatus() {
        return status;
    }

    /**
     * Sets the book's status.
     *
     * @param status new book status
     */
    public void setStatus(BookStatus status) {
        this.status = status;
    }

    /**
     * Checks if the book is available for borrowing.
     *
     * @return true if book is available, false otherwise
     */
    public boolean isAvailable() {
        return status == BookStatus.AVAILABLE;
    }

    /**
     * Returns the library that owns this book.
     *
     * @return owning library or null if book has no owner
     */
    public Library getOwner() {
        return owner;
    }

    /**
     * Sets the library that owns this book.
     *
     * @param owner library that owns the book
     */
    public void setOwner(Library owner) {
        this.owner = owner;
    }

    /**
     * Checks if this book is equal to another object.
     * Two books are considered equal if they have the same title, author, and publication year.
     * ISBN is not considered because older books may not have ISBN.
     *
     * @param obj object to compare with
     * @return true if books are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Book other) {
            return this.title.equals(other.getTitle()) && this.author.equals(other.getAuthor())
                    && this.publicationYear == other.getPublicationYear();
        }
        return false;
    }

    /**
     * Returns the hash code for this book.
     * Consistent with equals() - based on title, author, and publication year.
     *
     * @return hash code value
     */
    @Override
    public int hashCode() {
        return Objects.hash(title, author, publicationYear);
    }

    /**
     * Returns a string representation of the book.
     *
     * @return string containing book details
     */
    @Override
    public String toString() {
        return "Book{id=" + id + ", title='" + title + "', author='" + author + "', year=" + publicationYear
                + ", status=" + status + "}";
    }
}
