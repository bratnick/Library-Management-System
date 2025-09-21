import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class LibraryManagementSystem {
    BookManagementSystem bookSys;
    PatronManagementSystem patSys;
    private int bookReturnTime = 7; //can be configured if needed

    public LibraryManagementSystem() {
        bookSys = new BookManagementSystem();
        patSys = new PatronManagementSystem();
    }

    private Patron getPatron(String patronId){
        Patron patron = patSys.getPatrons().stream().filter(p -> p.getPatronId().equalsIgnoreCase(patronId)).findFirst().orElse(null);
        if (patron == null){
            System.out.println("Patron with id " + patronId+ " does not exist.");
            return null;
        }
        return patron;
    }

    public void addBook(Book book){
        bookSys.addBook(book);
    }

    public void addPatron(Patron patron){
        patSys.addPatron(patron);
    }

    public void borrowBook(String patronId, String bookId){
        Patron patron = getPatron(patronId);
        if (patron == null) return;
        Book book = bookSys.GetAvailableBooks().stream().filter(b -> b.getBookId().equalsIgnoreCase(bookId)).findFirst().orElse(null);
        if (book == null) {
            System.out.println("Book with id " + bookId+ " either does not exist in the library or is already borrowed.");
            return;
        }
        book.setBorrowed(true);
        BookHistory history = new BookHistory(LocalDate.now(), null);
        patron.getBorrowedHistory()
                .computeIfAbsent(bookId, k -> new ArrayList<>())
                .add(history);
        System.out.println(patron.getPatronName() + " has borrowed the book " + book.getTitle());
    }

    private void checkoutBook(Patron patron, Book book){
        //check if fine needs to be added
        List<BookHistory> historyList = patron.getBorrowedHistory().get(book.getBookId());
        //find any existing previous fines and add it.
        if (historyList != null && !historyList.isEmpty()) {
            BookHistory lastHistory = historyList.getLast();
            lastHistory.setDateReturned(LocalDate.now());
            long daysBorrowed = ChronoUnit.DAYS.between(
                    lastHistory.getDateBorrowed(),
                    lastHistory.getDateReturned()
            );

            if (daysBorrowed > bookReturnTime) {
                int fine = (int) ((daysBorrowed - bookReturnTime) * 10);
                lastHistory.setFine(fine);
                System.out.println(fine + " Rs need to be paid as fine.");
            }
        }
        book.setBorrowed(false);
    }

    public void returnBook(String patronId, String bookId){
        Patron patron = getPatron(patronId);
        if (patron == null) return;
        //Find the required book by book id.
        Book book = bookSys.GetBorrowedBooks().stream().filter(b -> b.getBookId().equalsIgnoreCase(bookId)).findFirst().orElse(null);
        if (book == null){
            System.out.println("Book with id " + bookId+ " either does not exist in the library or is not borrowed.");
            return;
        }
        //If the book is found, remove from borrowed book list and add make it available.
        checkoutBook(patron, book);
        System.out.println(patron.getPatronName() + " has returned the book " + book.getTitle());
    }

    private void printBooks(List<Book> books){
        for (int i = 0; i < books.size(); i++){
            System.out.println(books.get(i).getTitle());
        }
        System.out.println("-------------------------------------------------------------");
    }

    public void getAvailableBooks(){
        System.out.println("The available books are - ");
        printBooks(bookSys.GetAvailableBooks());
    }

    public void getBorrowedBooks(){
        System.out.println("The borrowed books are - ");
        printBooks(bookSys.GetBorrowedBooks());
    }

}
