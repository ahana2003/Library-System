import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args) {
        // Initial Data Setup for demonstration
        library.addBook("The Great Gatsby", "F. Scott Fitzgerald", "9780743273565");
        library.addBook("1984", "George Orwell", "9780451524935");
        library.addBook("To Kill a Mockingbird", "Harper Lee", "9780061120084");
        library.addMember("Alice Smith"); // ID 1001
        library.addMember("Bob Johnson"); // ID 1002

        int choice;
        do {
            displayMenu();
            choice = inputInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addBook();
                case 2 -> addMember();
                case 3 -> issueBook();
                case 4 -> returnBook();
                case 5 -> library.displayIssuedBooks();
                case 6 -> library.displayAllBooks();
                case 7 -> library.displayAllMembers();
                case 0 -> Console.log("System shutting down. Goodbye! 👋");
                default -> Console.error("Invalid option. Please choose a number from the menu.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void displayMenu() {
        Console.printMenuHeader("📚 LIBRARY MANAGEMENT SYSTEM 📚");
        System.out.println("1. Add New Book");
        System.out.println("2. Register New Member");
        System.out.println("3. Issue Book (Check Out)");
        System.out.println("4. Return Book (Check In)");
        System.out.println("5. View Issued Books (Tracking)");
        System.out.println("6. View All Books");
        System.out.println("7. View All Members");
        System.out.println("0. Exit System");
    }

    private static void addBook() {
        Console.info("\n--- ADD NEW BOOK ---");
        Console.prompt("Enter Book Title: ");
        String title = scanner.nextLine();
        Console.prompt("Enter Author Name: ");
        String author = scanner.nextLine();
        Console.prompt("Enter ISBN (e.g., 978...): ");
        String isbn = scanner.nextLine();

        library.addBook(title, author, isbn);
    }

    private static void addMember() {
        Console.info("\n--- REGISTER NEW MEMBER ---");
        Console.prompt("Enter Member Name: ");
        String memberName = scanner.nextLine();

        library.addMember(memberName);
    }

    private static void issueBook() {
        Console.info("\n--- ISSUE BOOK (CHECK OUT) ---");
        Console.prompt("Enter Book ISBN to Issue: ");
        String isbnIssue = scanner.nextLine();

        int memberId = inputInt("Enter Member ID: ");
        if (memberId != -1) {
            library.issueBook(isbnIssue, memberId);
        }
    }

    private static void returnBook() {
        Console.info("\n--- RETURN BOOK (CHECK IN) ---");
        Console.prompt("Enter Book ISBN to Return: ");
        String isbnReturn = scanner.nextLine();

        library.returnBook(isbnReturn);
    }

    // Robust input method for integers
    private static int inputInt(String prompt) {
        Console.prompt(prompt);
        while (!scanner.hasNextInt()) {
            Console.error("Invalid input. Please enter a number.");
            scanner.nextLine(); // Consume the invalid input
            Console.prompt(prompt);
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // Consume the newline
        return value;
    }
}