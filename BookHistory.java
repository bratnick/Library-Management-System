import java.time.LocalDate;
import java.util.Date;

public class BookHistory {
    private LocalDate dateBorrowed;
    private LocalDate dateReturned;
    private int fine;

    public BookHistory(LocalDate dateBorrowed, LocalDate dateReturned) {
        this.dateBorrowed = dateBorrowed;
        this.dateReturned = dateReturned;
        fine = 0;
    }

    public LocalDate getDateBorrowed() {
        return dateBorrowed;
    }

    public LocalDate getDateReturned() {
        return dateReturned;
    }

    public void setDateReturned(LocalDate dateReturned) {
        this.dateReturned = dateReturned;
    }

    public int getFine() {
        return fine;
    }

    public void setFine(int fine) {
        this.fine = fine;
    }
}
