public class Book {
    private final String title;
    private final String author;
    private final String isbn;
    private boolean isIssued;
    private int issuedToMemberId; // Tracks the ID of the borrowing member

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isIssued = false;
        this.issuedToMemberId = 0; // 0 means not issued
    }

    // --- Getters ---
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }
    public int getIssuedToMemberId() { return issuedToMemberId; }

    // --- Methods for Library use ---
    public void issue(int memberId) {
        this.isIssued = true;
        this.issuedToMemberId = memberId;
    }

    public void returnBook() {
        this.isIssued = false;
        this.issuedToMemberId = 0;
    }

    // --- Display ---
    @Override
    public String toString() {
        String status = isIssued ? " (ISSUED - ID: " + issuedToMemberId + ")" : " (AVAILABLE)";
        return String.format("  📚 Title: %-25s | Author: %-20s | ISBN: %s %s",
                title, author, isbn, status);
    }
}