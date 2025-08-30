import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Executor {
    
    private static Library library = new Library();
    private static Scanner scanner = new Scanner(System.in);

    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "password123";

    private static Map<String, String> studentDatabase = new HashMap<>();

    static {
        studentDatabase.put("S101", "Alice");
        studentDatabase.put("S102", "Bob");
        studentDatabase.put("S103", "Charlie");
    }

    public static void main(String[] args) {
        
        library.addBook("The Lord of the Rings", "J.R.R. Tolkien");
        library.addBook("Dune", "Frank Herbert");
        library.addBook("Foundation", "Isaac Asimov");
        library.addBook("The Hitchhiker's Guide to the Galaxy", "Douglas Adams");
        
        while (true) {
            System.out.println("\n📚 Welcome to the Library! Are you an Admin or a Student?");
            System.out.println("1. Admin Login");
            System.out.println("2. Student Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    handleAdminLogin();
                    break;
                case "2":
                    handleStudentLogin();
                    break;
                case "3":
                    System.out.println("\nThank you for visiting the Library. Goodbye! 👋");
                    return;
                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }

    public static void handleAdminLogin() {
        System.out.print("Enter admin username: ");
        String username = scanner.nextLine();
        System.out.print("Enter admin password: ");
        String password = scanner.nextLine();

        if (ADMIN_USERNAME.equals(username) && ADMIN_PASSWORD.equals(password)) {
            System.out.println("\n✅ Admin login successful!");
            runAdminPortal();
        } else {
            System.out.println("\n❌ Incorrect username or password. Access denied.");
        }
    }
    
    public static void handleStudentLogin() {
        System.out.print("\nPlease enter your registration number: ");
        String regNum = scanner.nextLine();
        System.out.print("Please enter your name: ");
        String name = scanner.nextLine();

        if (studentDatabase.containsKey(regNum) && studentDatabase.get(regNum).equalsIgnoreCase(name)) {
            System.out.println("\n✅ Welcome, " + name + "!");
            runStudentPortal(name);
        } else {
            System.out.println("\n❌ Invalid registration number or name. Access denied.");
        }
    }

    public static void runAdminPortal() {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add a New Book");
            System.out.println("2. Remove a Book");
            System.out.println("3. Change Book Availability");
            System.out.println("4. Add a New Student");
            System.out.println("5. View All Students");
            System.out.println("6. Search for a Student");
            System.out.println("7. View Book Requests");
            System.out.println("8. View All Books and Status");
            System.out.println("9. View Borrowing Report by Student");
            System.out.println("10. Check a Specific Book's Status");
            System.out.println("11. Return to Main Menu");
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter book name: ");
                    String bookName = scanner.nextLine();
                    System.out.print("Enter book author: ");
                    String author = scanner.nextLine();
                    library.addBook(bookName, author);
                    System.out.println("✅ Book added successfully: " + bookName);
                    break;
                case "2":
                    System.out.print("Enter the name of the book to remove: ");
                    String bookToRemove = scanner.nextLine();
                    library.removeBook(bookToRemove);
                    break;
                case "3":
                    System.out.print("Enter the name of the book to change status: ");
                    String bookToChange = scanner.nextLine();
                    System.out.print("Make book unavailable? (yes/no): ");
                    String statusChoice = scanner.nextLine();
                    boolean makeUnavailable = statusChoice.equalsIgnoreCase("yes");
                    library.setBookAvailability(bookToChange, makeUnavailable);
                    break;
                case "4":
                    addStudent();
                    break;
                case "5":
                    displayAllStudents();
                    break;
                case "6":
                    searchForStudent();
                    break;
                case "7":
                    library.viewBookRequests();
                    break;
                case "8":
                    library.displayAllBooksForAdmin();
                    break;
                case "9":
                    library.displayBorrowingReport();
                    break;
                case "10": 
                    System.out.print("Enter the name of the book to check: ");
                    String bookToCheck = scanner.nextLine();
                    library.findBookStatus(bookToCheck);
                    break;
                case "11":
                    return;
                default:
                    System.out.println("❌ Invalid choice.");
            }
        }
    }

    public static void runStudentPortal(String studentName) {
        while (true) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. View Available Books");
            System.out.println("2. Check a Specific Book's Status");
            System.out.println("3. Borrow a Book");
            System.out.println("4. Return a Book");
            System.out.println("5. Request a Book");
            System.out.println("6. View My Borrowed Books");
            System.out.println("7. Return to Main Menu");
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    library.displayAvailableBooks();
                    break;
                case "2":
                    System.out.print("Enter the name of the book to check: ");
                    String bookToCheck = scanner.nextLine();
                    library.findBookStatus(bookToCheck);
                    break;
                case "3":
                    System.out.print("Enter the name of the book to borrow: ");
                    String bookToBorrow = scanner.nextLine();
                    if (library.borrowBook(bookToBorrow, studentName)) {
                        System.out.println("✅ You have successfully borrowed: " + bookToBorrow);
                    } else {
                        System.out.println("❌ Sorry, this book is unavailable or does not exist.");
                    }
                    break;
                case "4":
                    System.out.print("Enter the name of the book to return: ");
                    String bookToReturn = scanner.nextLine();
                    if (library.returnBook(bookToReturn, studentName)) {
                        System.out.println("✅ You have successfully returned: " + bookToReturn);
                    } else {
                        System.out.println("❌ Return failed. Either the book name is wrong or it was not borrowed by you.");
                    }
                    break;
                case "5":
                    System.out.print("Enter the name of the book you want to request: ");
                    String requestedBook = scanner.nextLine();
                    System.out.print("Enter the author of the book: ");
                    String requestedAuthor = scanner.nextLine();
                    library.addBookRequest(requestedBook, requestedAuthor, studentName);
                    break;
                case "6":
                    library.displayBooksForStudent(studentName);
                    break;
                case "7":
                    return;
                default:
                    System.out.println("❌ Invalid choice.");
            }
        }
    }
    
    public static void addStudent() {
        System.out.print("Enter new student's registration number (e.g., S104): ");
        String regNum = scanner.nextLine();
        
        if (regNum == null || regNum.trim().isEmpty()) {
            System.out.println("❌ Registration number cannot be empty.");
            return;
        }
        if (studentDatabase.containsKey(regNum)) {
            System.out.println("❌ A student with this registration number already exists.");
            return;
        }

        System.out.print("Enter new student's name: ");
        String name = scanner.nextLine();
        if (name == null || name.trim().isEmpty()) {
            System.out.println("❌ Student name cannot be empty.");
            return;
        }

        studentDatabase.put(regNum, name);
        System.out.println("✅ Student '" + name + "' with registration number '" + regNum + "' added successfully.");
    }
    
    public static void displayAllStudents() {
        System.out.println("\n--- Registered Student List ---");
        if (studentDatabase.isEmpty()) {
            System.out.println("No students are registered in the system.");
        } else {
            System.out.printf("%-15s | %s%n", "Reg. Number", "Name");
            System.out.println("----------------|--------------");
            for (Map.Entry<String, String> entry : studentDatabase.entrySet()) {
                System.out.printf("%-15s | %s%n", entry.getKey(), entry.getValue());
            }
        }
        System.out.println("--------------------------------\n");
    }

    public static void searchForStudent() {
        System.out.print("Enter registration number to search for: ");
        String regNum = scanner.nextLine();

        if (studentDatabase.containsKey(regNum)) {
            String studentName = studentDatabase.get(regNum);
            System.out.println("✅ Student Found: ");
            System.out.println("  - Registration Number: " + regNum);
            System.out.println("  - Name: " + studentName);
        } else {
            System.out.println("❌ No student found with registration number: " + regNum);
        }
    }
}