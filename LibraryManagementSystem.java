import java.util.*;

class Book {
    int id;
    String title;
    String author;
    boolean available;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Status: " +
                (available ? "Available" : "Issued"));
        System.out.println("-------------------------");
    }
}

public class LibraryManagementSystem {

    static ArrayList<Book> books = new ArrayList<>();
    static HashMap<Integer, Book> bookMap = new HashMap<>();
    static HashSet<Integer> issuedBooks = new HashSet<>();

    static Scanner sc = new Scanner(System.in);

    // Add Book
    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (bookMap.containsKey(id)) {
            System.out.println("Book ID already exists!");
            return;
        }

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        Book book = new Book(id, title, author);

        books.add(book);
        bookMap.put(id, book);

        System.out.println("Book added successfully!");
    }

    // Display Books
    static void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\n===== BOOK LIST =====");

        for (Book book : books) {
            book.display();
        }
    }

    // Search Book
    static void searchBook() {
        System.out.print("Enter Book ID to search: ");
        int id = sc.nextInt();

        Book book = bookMap.get(id);

        if (book != null) {
            System.out.println("\nBook Found:");
            book.display();
        } else {
            System.out.println("Book not found!");
        }
    }

    // Issue Book
    static void issueBook() {
        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();

        Book book = bookMap.get(id);

        if (book == null) {
            System.out.println("Book not found!");
        } 
        else if (!book.available) {
            System.out.println("Book is already issued!");
        } 
        else {
            book.available = false;
            issuedBooks.add(id);

            System.out.println("Book issued successfully!");
        }
    }

    // Return Book
    static void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();

        Book book = bookMap.get(id);

        if (book == null) {
            System.out.println("Book not found!");
        } 
        else if (book.available) {
            System.out.println("Book is already available!");
        } 
        else {
            book.available = true;
            issuedBooks.remove(id);

            System.out.println("Book returned successfully!");
        }
    }

    // Remove Book
    static void removeBook() {
        System.out.print("Enter Book ID to remove: ");
        int id = sc.nextInt();

        Book book = bookMap.get(id);

        if (book == null) {
            System.out.println("Book not found!");
        } 
        else if (!book.available) {
            System.out.println("Cannot remove an issued book!");
        } 
        else {
            books.remove(book);
            bookMap.remove(id);

            System.out.println("Book removed successfully!");
        }
    }

    // Main Menu
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Remove Book");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    displayBooks();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    issueBook();
                    break;

                case 5:
                    returnBook();
                    break;

                case 6:
                    removeBook();
                    break;

                case 7:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
            }
