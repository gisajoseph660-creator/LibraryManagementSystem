
import java.util.ArrayList;

public class LibraryManager implements Borrowable {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Guest> guests = new ArrayList<>();

    public void addBook(Book book) {
        for (Book b : books) {
            if (b.getBookId() == book.getBookId()) {
                System.out.println("Book ID already exists.");
                return;
            }
        }

        books.add(book);
        System.out.println("Book added successfully.");
    }

    public void addGuest(Guest guest) {
        for (Guest g : guests) {
            if (g.getGuestId() == guest.getGuestId()) {
                System.out.println("Guest ID already exists.");
                return;
            }
        }

        guests.add(guest);
        System.out.println("Guest registered successfully.");
    }

    public void showBooks() {
        for (Book book : books) {
            System.out.println(book.getBookId());
            System.out.println(book.getTitle());
            System.out.println(book.getAuthor().getName());
            System.out.println(book.getStatus());

            if (book.getBorrower() != null) {
                System.out.println("Borrowed by: " + book.getBorrower().getName());
            }

            System.out.println();
        }
    }

    public void showGuests() {
        for (Guest guest : guests) {
            System.out.println(guest.getGuestId());
            System.out.println(guest.getName());
            System.out.println();
        }
    }

    public void searchBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Book found!");
                System.out.println(book.getTitle());
                System.out.println(book.getAuthor().getName());
                System.out.println(book.getStatus());
                return;
            }
        }

        System.out.println("Book not found.");
    }

    @Override
    public void borrowBook(int bookId, int guestId) {

        Guest borrower = null;

        for (Guest guest : guests) {
            if (guest.getGuestId() == guestId) {
                borrower = guest;
                break;
            }
        }

        if (borrower == null) {
            System.out.println("Guest not found.");
            return;
        }

        for (Book book : books) {
            if (book.getBookId() == bookId) {
                if (book.getStatus().equals(Status.AVAILABLE)) {
                    book.setStatus(Status.BORROWED);
                    book.setBorrower(borrower);
                    System.out.println("Book borrowed by " + borrower.getName());
                } else {
                    System.out.println("Book is already borrowed.");
                }
                return;
            }
        }

        System.out.println("Book not found.");
    }

    @Override
    public void returnBook(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                if (book.getStatus().equals(Status.BORROWED)) {
                    book.setStatus(Status.AVAILABLE);
                    book.setBorrower(null);
                    System.out.println("Book returned successfully.");
                } else {
                    System.out.println("Book is already available.");
                }
                return;
            }
        }

        System.out.println("Book not found.");
    }
}

