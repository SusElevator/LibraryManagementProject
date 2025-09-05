import java.util.HashSet;

public class Member {
    private String memberId;
    private String name;
    private HashSet<String> borrowedBooks;

    public Member(String name, String memberId) {
        this.name = name;
        this.memberId = memberId;
        this.borrowedBooks = new HashSet<>();
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public boolean addBorrowedBook(String isbn) {
        if (borrowedBooks.contains(isbn)) {
            return false;
        }
        borrowedBooks.add(isbn);
        return true;
    }

    public boolean removeBorrowedBook(String isbn) {
        if (!borrowedBooks.contains(isbn)) {
            return false;
        }
        borrowedBooks.remove(isbn);
        return true;
    }

    public boolean hasBorrowed(String isbn) {
        if (borrowedBooks.contains(isbn)) {
            return true;
        } else {
            return false;
        }
    }

    public int getNumberOfBorrowedBooks() {
        return borrowedBooks.size();
    }

    public HashSet<String> getBorrowedBooks() {
        return new HashSet<>(borrowedBooks);
    }

    public String toString() {
        return name + " (Member ID: " + memberId + ")";
    }
}
