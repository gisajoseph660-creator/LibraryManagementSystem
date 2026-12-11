
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        LibraryManager library = new LibraryManager();

        Librarian librarian = new Librarian("Admin", 2001);

        System.out.println("Welcome to the Library");
        librarian.showRole();

        int choice = 0;

        while (choice != 8) {

            System.out.println();
            System.out.println("LIBRARY MANAGEMENT SYSTEM");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Register Guest");
            System.out.println("4. View Guests");
            System.out.println("5. Search Book");
            System.out.println("6. Borrow Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");

            try {

                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter book title: ");
                        String title = scanner.nextLine();

                        System.out.print("Enter author name: ");
                        String authorName = scanner.nextLine();

                        System.out.print("Enter author nationality: ");
                        String nationality = scanner.nextLine();

                        System.out.print("Enter book ID: ");
                        int bookId = scanner.nextInt();

                        Author author = new Author(authorName, nationality);
                        Book book = new Book(title, author, bookId);

                        library.addBook(book);
                        break;

                    case 2:
                        library.showBooks();
                        break;

                    case 3:
                        System.out.print("Enter guest name: ");
                        String guestName = scanner.nextLine();

                        System.out.print("Enter guest ID: ");
                        int guestId = scanner.nextInt();

                        Guest guest = new Guest(guestName, guestId);

                        library.addGuest(guest);
                        break;

                    case 4:
                        library.showGuests();
                        break;

                    case 5:
                        System.out.print("Enter book title: ");
                        String search = scanner.nextLine();

                        library.searchBook(search);
                        break;

                    case 6:
                        System.out.print("Enter book ID: ");
                        int borrowId = scanner.nextInt();

                        System.out.print("Enter guest ID: ");
                        int borrowerId = scanner.nextInt();

                        library.borrowBook(borrowId, borrowerId);
                        break;

                    case 7:
                        System.out.print("Enter book ID: ");
                        int returnId = scanner.nextInt();

                        library.returnBook(returnId);
                        break;

                    case 8:
                        System.out.println("Thank you for using the library.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}

