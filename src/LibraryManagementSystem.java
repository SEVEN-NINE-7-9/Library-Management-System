import java.util.ArrayList;
import java.util.Scanner;

/**
 * AVA Weekly Project – Week 3
 * Library Management System (Console-Based Java Application)
 *
 * Features:
 *  - Add new books
 *  - Issue books to users
 *  - Return books
 *  - View all books with status
 *
 * Concepts: OOP, ArrayList, Methods, State Management, Scanner
 */
public class LibraryManagementSystem {

    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // -------------------------------------------------------
    // Find a book by ID; returns null if not found
    // -------------------------------------------------------
    static Book findBook(int id) {
        for (Book b : books) {
            if (b.bookId == id) {
                return b;
            }
        }
        return null;
    }

    // -------------------------------------------------------
    // Check if a book ID already exists (prevent duplicates)
    // -------------------------------------------------------
    static boolean bookIdExists(int id) {
        return findBook(id) != null;
    }

    // -------------------------------------------------------
    // Add a new book to the library
    // -------------------------------------------------------
    static void addBook() {
        System.out.println("\n--- Add New Book ---");

        System.out.print("Enter Book ID    : ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        if (bookIdExists(id)) {
            System.out.println("⚠️  A book with ID " + id + " already exists!");
            return;
        }

        System.out.print("Enter Book Title : ");
        String title = sc.nextLine().trim();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine().trim();

        if (title.isEmpty() || author.isEmpty()) {
            System.out.println("⚠️  Title and Author cannot be empty!");
            return;
        }

        books.add(new Book(id, title, author));
        System.out.println("✅ Book \"" + title + "\" added successfully!");
    }

    // -------------------------------------------------------
    // Issue a book to a user
    // -------------------------------------------------------
    static void issueBook() {
        System.out.println("\n--- Issue Book ---");
        System.out.print("Enter Book ID to Issue: ");
        int id = sc.nextInt();

        Book b = findBook(id);
        if (b == null) {
            System.out.println("❌ Book with ID " + id + " not found!");
        } else if (b.isIssued) {
            System.out.println("❌ Book \"" + b.title + "\" is already issued!");
        } else {
            b.isIssued = true;
            System.out.println("✅ Book \"" + b.title + "\" issued successfully!");
        }
    }

    // -------------------------------------------------------
    // Return a previously issued book
    // -------------------------------------------------------
    static void returnBook() {
        System.out.println("\n--- Return Book ---");
        System.out.print("Enter Book ID to Return: ");
        int id = sc.nextInt();

        Book b = findBook(id);
        if (b == null) {
            System.out.println("❌ Book with ID " + id + " not found!");
        } else if (!b.isIssued) {
            System.out.println("❌ Book \"" + b.title + "\" was not issued!");
        } else {
            b.isIssued = false;
            System.out.println("✅ Book \"" + b.title + "\" returned successfully!");
        }
    }

    // -------------------------------------------------------
    // View all books in the library
    // -------------------------------------------------------
    static void viewBooks() {
        System.out.println("\n--- All Books in Library ---");
        if (books.isEmpty()) {
            System.out.println("📚 No books in the library yet. Add some books first!");
        } else {
            System.out.println("Total Books: " + books.size());
            for (Book b : books) {
                b.display();
            }
        }
    }

    // -------------------------------------------------------
    // Display the main menu
    // -------------------------------------------------------
    static void printMenu() {
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║   📚 Library Management System   ║");
        System.out.println("╠══════════════════════════════════╣");
        System.out.println("║  1. Add Book                     ║");
        System.out.println("║  2. Issue Book                   ║");
        System.out.println("║  3. Return Book                  ║");
        System.out.println("║  4. View All Books               ║");
        System.out.println("║  5. Exit                         ║");
        System.out.println("╚══════════════════════════════════╝");
        System.out.print("  Enter your choice: ");
    }

    // -------------------------------------------------------
    // Main method – program entry point
    // -------------------------------------------------------
    public static void main(String[] args) {

        // Pre-load some sample books for demo
        books.add(new Book(101, "The Great Gatsby", "F. Scott Fitzgerald"));
        books.add(new Book(102, "To Kill a Mockingbird", "Harper Lee"));
        books.add(new Book(103, "Clean Code", "Robert C. Martin"));

        int choice;

        do {
            printMenu();

            // Handle non-integer input gracefully
            if (!sc.hasNextInt()) {
                System.out.println("⚠️  Please enter a valid number!");
                sc.next(); // discard bad input
                choice = -1;
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1: addBook();    break;
                case 2: issueBook();  break;
                case 3: returnBook(); break;
                case 4: viewBooks();  break;
                case 5:
                    System.out.println("\n👋 Thank you for using Library Management System. Goodbye!");
                    break;
                default:
                    System.out.println("⚠️  Invalid choice! Please enter 1–5.");
            }

        } while (choice != 5);

        sc.close();
    }
}
