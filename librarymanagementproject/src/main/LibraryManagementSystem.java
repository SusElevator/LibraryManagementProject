import java.util.Scanner;

public class LibraryManagementSystem {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        boolean exit = false;

        while (!exit) {
            System.out.println("Library Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. List Borrowed Books");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int input = scanner.nextInt();
            scanner.nextLine();

            switch (input) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter book author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter book ISBN: ");
                    String isbn = scanner.nextLine();
                    System.out.print("Enter number of copies: ");
                    int copies = scanner.nextInt();
                    library.addBook(title, author, isbn, copies);
                    break;

                case 2:
                    System.out.print("Enter member name: ");
                    String name = scanner.nextLine();
                    library.addMember(name);
                    break;

                case 3:
                    System.out.println("Search book by:");
                    System.out.println("1. Title");
                    System.out.println("2. ISBN");
                    System.out.println("3. Author");
                    System.out.print("Choose an option: ");
                    int searchInput = scanner.nextInt();
                    scanner.nextLine();

                    switch (searchInput) {
                        case 1:
                            System.out.print("Enter the book title: ");
                            String searchTitle = scanner.nextLine();
                            library.searchTitle(searchTitle);
                            break;

                        case 2:
                            System.out.print("Enter the book ISBN: ");
                            String searchIsbn = scanner.nextLine();
                            library.searchIsbn(searchIsbn);
                            break;

                        case 3: 
                            System.out.print("Enter the book author: ");
                            String searchAuthor = scanner.nextLine();
                            library.searchAuthor(searchAuthor);
                            break;
                        
                        default:
                            System.out.println("Invalid input\n");
                    }
                    break;

                case 4:
                    System.out.print("Enter member ID: ");
                    String memberIdToIssue = scanner.nextLine();
                    System.out.print("Enter book title to borrow: ");
                    String bookToIssue = scanner.nextLine();
                    library.issueBook(memberIdToIssue, bookToIssue);
                    break;

                case 5:
                    System.out.print("Enter member ID: ");
                    String memberIdToReturn = scanner.nextLine();
                    System.out.print("Enter book title to return: ");
                    String bookToReturn = scanner.nextLine();
                    library.returnBook(memberIdToReturn, bookToReturn);
                    break;

                case 6:
                    System.out.print("Enter member ID to list borrowed books: ");
                    String borrowList = scanner.nextLine();
                    library.listBorrowedBooks(borrowList);
                    break;

                case 7:
                    exit = true;
                    System.err.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid input.\n");
            }
            
        }
        scanner.close();
    }
}
