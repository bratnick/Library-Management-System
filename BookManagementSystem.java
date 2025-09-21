import java.util.ArrayList;
import java.util.List;

public class BookManagementSystem {
    private List<Book> books;
    BookManagementSystem(){
        books = new ArrayList<>();
    }

    public void addBook(Book book){
        this.books.add(book);
        System.out.println("Book added to library!");
    }

    public void RemoveBook(Book book){
        if (book.isBorrowed()){
            System.out.println("The book is already borrowed and thus cannot be removed from the system");
            return;
        }
        books.removeIf(b -> b.getTitle().equals(book.getTitle()));
        System.out.println("Book removed from library!");
    }

    public List<Book> GetAvailableBooks(){
        return books.stream().filter(b -> !b.isBorrowed()).toList();
    }

    public List<Book> GetBorrowedBooks(){
        return books.stream().filter(b -> b.isBorrowed()).toList();
    }
}
