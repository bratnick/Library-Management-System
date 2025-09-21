public class Book {
    private static int bookIdIndex = 1;
    private String bookId;
    private String title;
    private String author;
    private String ISBN;
    private int publicationYear;
    private boolean isBorrowed = false;

    public Book(String title, String author, String ISBN, int publicationYear) {
        this.bookId = "B"+bookIdIndex;
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.publicationYear = publicationYear;
        bookIdIndex++;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean isBorrowed) {
        this.isBorrowed = isBorrowed;
    }


    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public String getBookId() {
        return bookId;
    }
}
