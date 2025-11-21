import java.util.ArrayList;
import java.util.List;

public class Member {
    private final String name;
    private final int memberId;
    private final List<String> borrowedBookIsbns; // Tracks ISBNs of borrowed books

    public Member(String name, int memberId) {
        this.name = name;
        this.memberId = memberId;
        this.borrowedBookIsbns = new ArrayList<>();
    }

    // --- Getters ---
    public int getId() { return memberId; }
    public String getName() { return name; }
    public List<String> getBorrowedBookIsbns() { return borrowedBookIsbns; }

    // --- Methods ---
    public void borrowBook(String isbn) {
        borrowedBookIsbns.add(isbn);
    }

    public void returnBook(String isbn) {
        borrowedBookIsbns.remove(isbn);
    }

    // --- Display ---
    @Override
    public String toString() {
        return String.format("  👤 ID: %d | Name: %s | Books Borrowed: %d",
                memberId, name, borrowedBookIsbns.size());
    }
}