public class BookRequest {
    private String bookName;
    private String authorName;
    private String studentName;

    public BookRequest(String bookName, String authorName, String studentName) {
        this.bookName = bookName;
        this.authorName = authorName;
        this.studentName = studentName;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getStudentName() {
        return studentName;
    }

    @Override
    public String toString() {
        return "Book: '" + bookName + "' by '" + authorName + "' requested by " + studentName;
    }
}