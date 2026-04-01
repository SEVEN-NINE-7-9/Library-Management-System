/**
 * Represents a book in the library.
 * Stores book details and tracks availability status.
 */
public class Book {
    int bookId;
    String title;
    String author;
    boolean isIssued;

    /**
     * Constructor to create a new Book.
     * By default, every new book is available (not issued).
     */
    Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    /**
     * Displays book details in a formatted way.
     */
    void display() {
        System.out.println("+--------------------------------------------------+");
        System.out.println("  Book ID  : " + bookId);
        System.out.println("  Title    : " + title);
        System.out.println("  Author   : " + author);
        System.out.println("  Status   : " + (isIssued ? "❌ Issued" : "✅ Available"));
        System.out.println("+--------------------------------------------------+");
    }
}
