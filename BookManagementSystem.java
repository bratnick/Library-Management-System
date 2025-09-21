import java.util.ArrayList;
import java.util.List;

public class BookManagementSystem {
    private List<Book> availableBooks;
    private List<Book> borrowedBooks;
    BookManagementSystem(){
        availableBooks = new ArrayList<>();
        borrowedBooks = new ArrayList<>();
    }

    public void addBook(Book book){
        this.availableBooks.add(book);
        System.out.println("Book added to library!");
    }

    public void RemoveBook(Book book){
        //question - if the book to be removed is already borrowed, do we return an error message?
//        books.removeIf(b -> b.getTitle().equals(book.getTitle()));
        System.out.println("Book removed from library!");
    }

    public List<Book> GetAvailableBooks(){
        return availableBooks;
    }

    public List<Book> GetBorrowedBooks(){
        return borrowedBooks;
    }
}
