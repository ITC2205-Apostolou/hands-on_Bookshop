import java.math.BigDecimal;
import java.time.Year;
import java.util.*;

/**
 * OnlineGDB-compatible Bookstore Management System
 */
public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Inventory INVENTORY = new Inventory();

    public static void main(String[] args) {
        seedTestData();
        runCli();
    }

    private static void runCli() {
        while (true) {
            clearScreen();
            printHeader();
            printMenu();

            try {
                int choice = Integer.parseInt(SCANNER.nextLine().trim());

                switch (choice) {
                    case 1 -> addBookFlow();
                    case 2 -> listBooksFlow();
                    case 3 -> sellBookFlow();
                    case 0 -> exitApp();
                    default -> throw new IllegalArgumentException("E001: Invalid menu option");
                }
            } catch (NumberFormatException e) {
                printError("E001", "Menu option must be a number");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }

            pause();
        }
    }

    private static void addBookFlow() {
        try {
            System.out.print("Title: ");
            String title = SCANNER.nextLine();

            System.out.print("Author: ");
            String author = SCANNER.nextLine();

            System.out.print("Publisher: ");
            String publisher = SCANNER.nextLine();

            System.out.print("Year of Publication: ");
            int yop = Integer.parseInt(SCANNER.nextLine());

            if (yop > Year.now().getValue()) {
                throw new IllegalArgumentException("E002: Year of publication cannot be in the future");
            }

            System.out.print("Price: ");
            BigDecimal price = new BigDecimal(SCANNER.nextLine());

            Book book = new Book(title, author, publisher, yop, price);
            INVENTORY.addBook(book);

            System.out.println("✔ Book added successfully.");

        } catch (NumberFormatException e) {
            printError("E003", "Invalid numeric input");
        }
    }

    private static void listBooksFlow() {
        clearScreen();
        printHeader();

        if (INVENTORY.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        INVENTORY.getAllBooks().forEach(System.out::println);
    }

    private static void sellBookFlow() {
        try {
            System.out.print("Enter book title to sell: ");
            String title = SCANNER.nextLine();

            Book soldBook = INVENTORY.sellBook(title);
            System.out.println("✔ Sold book: " + soldBook.getTitle());

        } catch (NoSuchElementException e) {
            printError("E004", "Book not found");
        }
    }

    private static void exitApp() {
        System.out.println("Exiting Bookstore Application. Goodbye!");
        System.exit(0);
    }

    private static void seedTestData() {
        INVENTORY.addBook(new Book(
                "Clean Code",
                "Robert C. Martin",
                "Prentice Hall",
                2008,
                new BigDecimal("45.99")
        ));

        INVENTORY.addBook(new Book(
                "Effective Java",
                "Joshua Bloch",
                "Addison-Wesley",
                2018,
                new BigDecimal("55.00")
        ));
    }

    /* ---------- CLI Utilities ---------- */

    private static void printMenu() {
        System.out.println("""
                1. Add Book
                2. List Books
                3. Sell Book
                0. Exit
                """);
        System.out.print("Select option: ");
    }

    private static void printHeader() {
        System.out.println("=== BOOKSTORE MANAGEMENT SYSTEM ===");
    }

    private static void pause() {
        System.out.println("\nPress ENTER to continue...");
        SCANNER.nextLine();
    }

    private static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void printError(String code, String message) {
        System.out.println("❌ ERROR [" + code + "]: " + message);
    }
}

/* ========================================================= */
/* Package-private supporting classes (OnlineGDB-safe)       */
/* ========================================================= */

class Inventory {

    private final Map<String, Book> books = new HashMap<>();

    public void addBook(Book book) {
        Objects.requireNonNull(book, "E005: Book cannot be null");
        books.put(book.getTitle().toLowerCase(), book);
    }

    public Book sellBook(String title) {
        Book book = books.remove(title.toLowerCase());
        if (book == null) {
            throw new NoSuchElementException("E004: Book not found");
        }
        return book;
    }

    public Collection<Book> getAllBooks() {
        return Collections.unmodifiableCollection(books.values());
    }

    public boolean isEmpty() {
        return books.isEmpty();
    }
}

/* ========================================================= */

final class Book {

    private final String title;
    private final String author;
    private final String publisher;
    private final int yearOfPublication;
    private final BigDecimal price;

    public Book(String title, String author, String publisher, int yearOfPublication, BigDecimal price) {
        if (title == null || title.isBlank())
            throw new IllegalArgumentException("E006: Title is required");
        if (price.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("E007: Price must be positive");

        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.yearOfPublication = yearOfPublication;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return String.format(
                "Title: %s | Author: %s | Publisher: %s | Year: %d | Price: $%s",
                title, author, publisher, yearOfPublication, price
        );
    }
}
