package ee.taltech.iti0202.exam;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Stream exercises.
 */
public class Streams {

    /**
     * Finds all books published in or after the given year.
     * Returns titles sorted by year, then alphabetically.
     * If the input list is null, returns an empty list.
     *
     * @param books list of books
     * @param publishedSinceYear minimum publication year (inclusive)
     * @return list of titles
     */
    public static List<String> getRecentBooks(List<Book> books, int publishedSinceYear) {
        if (books == null || books.isEmpty()) {
            return new ArrayList<>();
        }

        return books.stream().filter(book -> book.year() > publishedSinceYear).sorted(Comparator.comparingInt(Book::year)).sorted(Comparator.comparing(Book::title)).map(
                Book::title).toList();
    }

    /**
     * Calculates total pages per author across all books.
     * If the input list is null, returns an empty map.
     *
     * @param books list of books
     * @return map of author to total pages
     */
    public static Map<String, Integer> getTotalPagesByAuthor(List<Book> books) {
        if (books == null || books.isEmpty()) {
            return new HashMap<>();
        }

        return books.stream().collect(Collectors.toMap(Book::author, Book::pages));;
    }

    /**
     * Finds all authors who have written more than one book.
     * Returns their names sorted alphabetically.
     * If the input list is null or empty, returns an empty list.
     *
     * @param books list of books
     * @return sorted list of authors with multiple books
     */
    public static List<String> getAuthorsWithMultipleBooks(List<Book> books) {
        if (books == null || books.isEmpty()) {
            return new ArrayList<>();
        }

        List<Book> tempy = books.stream().filter(book1 -> books.stream().map(book -> book.author()).filter(book -> book1.author().equals(book)).count() > 1).toList();

        return tempy.stream().map(book -> book.author()).sorted().toList();
    }

    /**
     * Book record.
     *
     * @param title book title
     * @param author book author
     * @param year publication year
     * @param pages number of pages
     */
    public record Book(String title, String author, int year, int pages) { }

    /**
     * Entry point.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        List<Book> books = List.of(
                new Book("Book-A", "John", 1932, 311),
                new Book("Book-B", "Anna", 1945, 112),
                new Book("Book-C", "Anna", 1949, 328),
                new Book("Book-D", "Steve", 1980, 365),
                new Book("Book-E", "Mary", 1980, 256),
                new Book("Book-F", "Steve", 1994, 429),
                new Book("Book-G", "Mary", 2001, 224)
        );

        System.out.println(getRecentBooks(books, 1990));      // [Book-F, Book-G]
        System.out.println(getRecentBooks(books, 1945));      // [Book-B, Book-C, Book-D, Book-E, Book-F, Book-G]
        System.out.println(getTotalPagesByAuthor(books));     // {Steve=794, Mary=480, John=311, Anna=440}
        System.out.println(getAuthorsWithMultipleBooks(books)); // [Anna, Mary, Steve]
    }
}
