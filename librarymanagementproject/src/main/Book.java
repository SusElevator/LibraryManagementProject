public class Book {
    private String title;
    private String author;
    private String isbn;
    private int numOfCopies;
    private int borrowedCopies;

    public Book(String title, String author, String isbn, int numOfCopies) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.numOfCopies = numOfCopies;
        this.borrowedCopies = 0;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getCopies() {
        return numOfCopies;
    }

    public int getAvailableCopies() {
        return numOfCopies - borrowedCopies;
    }

    public int addCopies(int copiesToAdd) {
        return numOfCopies += copiesToAdd;
    }

    public boolean borrowBook() {
        if (getAvailableCopies() > 0) {
            borrowedCopies++;
            return true;
        } else {
            return false;
        }
    }

    public boolean returnBook() {
        if (borrowedCopies > 0) {
            borrowedCopies--;
            return true;
        } else {
            return false;
        }
    }

    public String toString() {
        return title + " by " + author + " (ISBN: " + isbn + "). Copies available for borrowing: " + getAvailableCopies();
    }

}