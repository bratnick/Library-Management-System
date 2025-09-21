public class Main {
    public static void main(String[] args) {
        LibraryManagementSystem libraryManagementSystem = new LibraryManagementSystem();

        //adding books to the book system
        libraryManagementSystem.addBook(new Book("Book1", "Author1", "ISBN1", 2005));
        libraryManagementSystem.addBook(new Book("Book2", "Author2", "ISBN1", 2005));

        //adding patrons to the patron system
        libraryManagementSystem.addPatron(new Patron("Ravi"));
        libraryManagementSystem.addPatron(new Patron("Raj"));

        //getting available books
        libraryManagementSystem.getAvailableBooks();

        //getting borrowed books
        libraryManagementSystem.getBorrowedBooks();

        //borrowing a book
        libraryManagementSystem.borrowBook("P1", "B1");

        //getting available books
        libraryManagementSystem.getAvailableBooks();

        //getting borrowed books
        libraryManagementSystem.getBorrowedBooks();

        //returning the book
        libraryManagementSystem.returnBook("P1", "B1");

        //getting available books
        libraryManagementSystem.getAvailableBooks();

        //getting borrowed books
        libraryManagementSystem.getBorrowedBooks();
    }
}
