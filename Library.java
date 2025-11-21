import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class Library {
    private final Map<String, Book> bookCatalog;
    private final Map<Integer, Member> members;
    private int nextMemberId = 1001;

    public Library() {
        this.bookCatalog = new HashMap<>();
        this.members = new HashMap<>();
    }

    // --- Core Operations ---

    public void addBook(String title, String author, String isbn) {
        if (bookCatalog.containsKey(isbn)) {
            Console.error("Book with ISBN " + isbn + " already exists.");
            return;
        }
        Book newBook = new Book(title, author, isbn);
        bookCatalog.put(isbn, newBook);
        Console.success("Book added: '" + title + "' by " + author);
    }

    public void addMember(String name) {
        Member newMember = new Member(name, nextMemberId++);
        members.put(newMember.getId(), newMember);
        Console.success("New member registered: " + name + " (ID: " + newMember.getId() + ")");
    }

    public void issueBook(String isbn, int memberId) {
        Book book = bookCatalog.get(isbn);
        Member member = members.get(memberId);

        if (book == null) {
            Console.error("Book not found for ISBN: " + isbn);
            return;
        }
        if (member == null) {
            Console.error("Member not found for ID: " + memberId);
            return;
        }
        if (book.isIssued()) {
            Console.warning("Book '" + book.getTitle() + "' is already issued to member ID: " + book.getIssuedToMemberId());
            return;
        }

        // Perform transaction
        book.issue(memberId);
        member.borrowBook(isbn);
        Console.success("Issued '" + book.getTitle() + "' to " + member.getName() + " (ID: " + memberId + ")");
    }

    public void returnBook(String isbn) {
        Book book = bookCatalog.get(isbn);

        if (book == null) {
            Console.error("Book not found for ISBN: " + isbn);
            return;
        }
        if (!book.isIssued()) {
            Console.warning("Book '" + book.getTitle() + "' is not currently issued.");
            return;
        }

        // Perform transaction
        int memberId = book.getIssuedToMemberId();
        Member member = members.get(memberId);

        if (member != null) {
            member.returnBook(isbn);
        }

        book.returnBook();
        Console.success("Book '" + book.getTitle() + "' returned successfully by " + (member != null ? member.getName() : "Unknown Member") + ".");
    }

    // --- Reporting ---

    public void displayIssuedBooks() {
        Console.info("\n📚 CURRENTLY ISSUED BOOKS 📚");
        List<Book> issuedBooks = bookCatalog.values().stream()
                .filter(Book::isIssued)
                .collect(Collectors.toList());

        if (issuedBooks.isEmpty()) {
            Console.log("No books are currently issued.");
        } else {
            issuedBooks.forEach(System.out::println);
        }
    }

    public void displayAllBooks() {
        Console.info("\n📖 LIBRARY CATALOG (Total: " + bookCatalog.size() + ") 📖");
        if (bookCatalog.isEmpty()) {
            Console.log("The catalog is empty.");
        } else {
            bookCatalog.values().forEach(System.out::println);
        }
    }

    public void displayAllMembers() {
        Console.info("\n👥 REGISTERED MEMBERS (Total: " + members.size() + ") 👥");
        if (members.isEmpty()) {
            Console.log("No members are currently registered.");
        } else {
            members.values().forEach(System.out::println);
        }
    }

    // For Main.java setup
    public Member getMember(int id) {
        return members.get(id);
    }
}