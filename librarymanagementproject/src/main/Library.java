import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;

public class Library {
    private HashMap<String, Book> books = new HashMap<>();
    private HashMap<String, Member> members = new HashMap<>();
    private int nextId;

    public void addBook(String title, String author, String isbn, int numOfCopies) {
        if (books.containsKey(isbn)) {
            Book existingBook = books.get(isbn);
            existingBook.addCopies(numOfCopies);
            System.out.println("Book already exists. Updated the number of copies in the library. Copies available for borrowing: " + existingBook.getCopies());
        } else {
            Book newBook = new Book(title, author, isbn, numOfCopies);
            books.put(isbn, newBook);
            System.out.println("Book added: " + newBook.toString());
        }

    }

    public String memberIdCounter() {
        nextId = nextId + 1; 

        return "M" + nextId;
    }

    public void addMember(String name) {
        String memberId = memberIdCounter();
        Member newMember = new Member(name, memberId);
        members.put(memberId, newMember);

        System.out.println("Member added: " + newMember.toString());
    }

    public void searchTitle(String title) {
        ArrayList<Book> results = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                results.add(book);
            }
        }
        printSearchResults(results);
    }

    public void searchAuthor(String author) {
        ArrayList<Book> results = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                results.add(book);
            }
        }
        printSearchResults(results);
    }

    private void printSearchResults(ArrayList<Book> results) {
        if (results.isEmpty()) {
            System.out.println("No books found");
        } else {
            System.out.println("Book found: " + results.toString());
        }
    }

    public void searchIsbn(String isbn) {
        Book book = books.get(isbn);
        if (book != null) {
            System.out.println("Book found: " + book.toString());
        } else {
            System.out.println("No book found with ISBN: " + isbn);
        }
    }

    public void issueBook(String memberId, String title) {
        Member member = members.get(memberId);
        if (member == null) {
            System.out.println("No member with ID: " + memberId);
            return;
        }

        Book bookToIssue = null;
        for (Book book : books.values()) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                bookToIssue = book;
                break;
            }
        }

        if (bookToIssue == null) {
            System.out.println("Book not found. \nCould not issue the book.");
            return;
        }

        if (!member.addBorrowedBook(bookToIssue.getIsbn())) {
            System.out.println(member.getMemberId() + "have already borrowed this book: " + bookToIssue.getTitle() + "\nCould not issue the book.");
            return;
        }

        if (!bookToIssue.borrowBook()) {
            member.removeBorrowedBook(bookToIssue.getIsbn());
            System.out.println("This book is currently unavailable. Could not issue the book.");
            return;
        }

            System.out.println("Book issued: " + bookToIssue.getTitle() + " to " + memberId);
        
    }

    public void returnBook(String memberId, String title) {
        Member member = members.get(memberId);
        if (member == null) {
            System.out.println("No member with ID: " + memberId);
            return;
        }

        for (Book book : books.values()) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (!member.removeBorrowedBook(book.getIsbn())) {
                    System.out.println(member.getMemberId() + " has not borrowed this book:" + title + " by " + book.getAuthor());
                    return;
                }

                book.returnBook();
                System.out.println("Book returned: " + title + " by " + book.getAuthor() + " (ISBN: " + book.getIsbn() + ").");
                return;
            }
        }
        System.out.println("Book not found. \nCould not return the book.");
    }

    public void listBorrowedBooks(String memberId) {
        Member member = members.get(memberId);
        if (member == null) {
            System.out.println("No member with ID: " + memberId);
            return;
        }
        
        HashSet<String> borrowedBooks = member.getBorrowedBooks();
        if (borrowedBooks.isEmpty()) {
            System.out.println(member.getMemberId() + " has no borrowed books");
            return;
        }

        System.out.println(member.getMemberId() + " borrowed books: ");
        for (String isbn : borrowedBooks) {
            Book book = books.get(isbn);
            if (book != null) {
                System.out.println(book.toString());
            }
        }
    }
}