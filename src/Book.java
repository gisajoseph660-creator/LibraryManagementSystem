
public class Book {

    private String title;
    private Author author;
    private int bookId;
    private String status;
    private Guest borrower;

    public Book(String title, Author author, int bookId) {
        this.title = title;
        this.author = author;
        this.bookId = bookId;
        this.status = Status.AVAILABLE;
    }

    public String getTitle() {
        return title;
    }

    public Author getAuthor() {
        return author;
    }

    public int getBookId() {
        return bookId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Guest getBorrower() {
        return borrower;
    }

    public void setBorrower(Guest borrower) {
        this.borrower = borrower;
    }

}

