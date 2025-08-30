import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {
    private Map<String, Book> books;
    private List<BookRequest> bookRequests;

    public Library() {
        this.books = new HashMap<>();
        this.bookRequests = new ArrayList<>();
    }

    public void setBookAvailability(String bookName, boolean makeUnavailable) {
        Book book = books.get(bookName.toLowerCase());
        if (book == null) {
            System.out.println("❌ Operation failed. Book not found.");
            return;
        }
        if (book.isBorrowed()) {
            System.out.println("❌ Operation failed. Cannot change availability of a book that is currently borrowed.");
            return;
        }
        book.setManuallyUnavailable(makeUnavailable);
        String status = makeUnavailable ? "UNAVAILABLE" : "AVAILABLE";
        System.out.println("✅ Status for '" + book.getName() + "' has been set to " + status + ".");
    }
    
    public void displayAllBooksForAdmin() {
        System.out.println("\n--- Library Catalog (Admin View) ---");
        if (books.isEmpty()) {
            System.out.println("The library is currently empty.");
        } else {
            for (Book book : books.values()) {
                String status;
                if (book.isBorrowed()) {
                    status = "Borrowed by " + book.getBorrowedBy();
                } else if (book.isManuallyUnavailable()) {
                    status = "Manually Unavailable";
                } else {
                    status = "Available";
                }
                System.out.println("- " + book + " | Status: " + status);
            }
        }
        System.out.println("-------------------------------------\n");
    }

    public void displayAvailableBooks() {
        System.out.println("\n--- Available Books ---");
        long availableCount = books.values().stream().filter(Book::isAvailable).count();
        if (availableCount == 0) {
            System.out.println("No books are currently available.");
        } else {
            books.values().stream()
                .filter(Book::isAvailable)
                .forEach(System.out::println);
        }
        System.out.println("-----------------------\n");
    }

    public boolean borrowBook(String bookName, String studentName) {
        Book book = books.get(bookName.toLowerCase());
        if (book != null && book.isAvailable()) {
            book.borrowBook(studentName);
            return true;
        }
        return false;
    }
    
    public void findBookStatus(String bookName) {
        Book book = books.get(bookName.toLowerCase());
        if (book == null) {
            System.out.println("❌ Book not found in the library.");
            return;
        }
        if (book.isBorrowed()) {
            System.out.println("✅ Status: The book '" + book.getName() + "' is currently BORROWED by " + book.getBorrowedBy() + ".");
        } else if (book.isManuallyUnavailable()) {
            System.out.println("✅ Status: The book '" + book.getName() + "' is UNAVAILABLE by admin decree.");
        } else {
            System.out.println("✅ Status: The book '" + book.getName() + "' is AVAILABLE.");
        }
    }

    public void addBookRequest(String bookName, String authorName, String studentName) {
        Book book = books.get(bookName.toLowerCase());
        if (book != null && book.isAvailable()) {
            System.out.println("💡 Note: This book is currently available. You can borrow it directly.");
            return;
        }
        this.bookRequests.add(new BookRequest(bookName, authorName, studentName));
        System.out.println("✅ Your request for the book '" + bookName + "' has been submitted.");
    }

    public void viewBookRequests() {
        System.out.println("\n--- Pending Book Requests ---");
        if (bookRequests.isEmpty()) {
            System.out.println("There are no pending book requests.");
        } else {
            for (BookRequest request : bookRequests) {
                System.out.println("- " + request);
            }
        }
        System.out.println("-----------------------------\n");
    }

    public void addBook(String name, String author) {
        if (name == null || author == null || name.trim().isEmpty() || author.trim().isEmpty()) {
            if (!name.isEmpty() || !author.isEmpty()) {
                System.out.println("Error: Book name and author cannot be empty.");
            }
            return;
        }
        Book newBook = new Book(name, author);
        books.put(name.toLowerCase(), newBook);
    }

    public boolean removeBook(String bookName) {
        Book bookToRemove = books.get(bookName.toLowerCase());
        if (bookToRemove == null) {
            System.out.println("❌ Removal failed. Book not found.");
            return false;
        }
        if (bookToRemove.isBorrowed()) {
            System.out.println("❌ Removal failed. The book is currently borrowed by " + bookToRemove.getBorrowedBy() + ".");
            return false;
        }
        books.remove(bookName.toLowerCase());
        System.out.println("✅ The book '" + bookName + "' has been successfully removed.");
        return true;
    }
    
    public void displayBorrowingReport() {
        System.out.println("\n--- Borrowing Report by Student ---");
        Map<String, List<Book>> reportMap = new HashMap<>();
        for (Book book : this.books.values()) {
            if (book.isBorrowed()) {
                String studentName = book.getBorrowedBy();
                reportMap.computeIfAbsent(studentName, k -> new ArrayList<>()).add(book);
            }
        }
        if (reportMap.isEmpty()) {
            System.out.println("No books are currently borrowed by any student.");
        } else {
            for (Map.Entry<String, List<Book>> entry : reportMap.entrySet()) {
                System.out.println("👤 Student: " + entry.getKey());
                for (Book book : entry.getValue()) {
                    System.out.println("  - " + book);
                }
            }
        }
        System.out.println("-----------------------------------\n");
    }
    
    public boolean returnBook(String bookName, String studentName) {
        Book book = books.get(bookName.toLowerCase());
        if (book != null && book.isBorrowed() && book.getBorrowedBy().equalsIgnoreCase(studentName)) {
            book.returnBook();
            return true;
        }
        return false;
    }
    
    public void displayBooksForStudent(String studentName) {
        System.out.println("\n--- Books Borrowed by " + studentName + " ---");
        long count = books.values().stream()
            .filter(b -> studentName.equalsIgnoreCase(b.getBorrowedBy()))
            .peek(System.out::println)
            .count();
        if (count == 0) {
            System.out.println("You have not borrowed any books.");
        }
        System.out.println("----------------------------------------\n");
    }
}