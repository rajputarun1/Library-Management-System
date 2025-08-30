public class Book {
    private String name;
    private String author;
    private String borrowedBy;
    private boolean isManuallyUnavailable;

    public Book(String name, String author) {
        this.name = name;
        this.author = author;
        this.borrowedBy = null;
        this.isManuallyUnavailable = false;
    }

    public boolean isAvailable() {
        return !isBorrowed() && !isManuallyUnavailable();
    }

    public boolean isManuallyUnavailable() {
        return isManuallyUnavailable;
    }

    public void setManuallyUnavailable(boolean manuallyUnavailable) {
        isManuallyUnavailable = manuallyUnavailable;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return this.borrowedBy != null;
    }
    
    public String getBorrowedBy() {
        return this.borrowedBy;
    }

    public void borrowBook(String studentName) {
        this.borrowedBy = studentName;
    }

    public void returnBook() {
        this.borrowedBy = null;
    }

    @Override
    public String toString() {
        return "Book: '" + name + "' by " + author;
    }
}