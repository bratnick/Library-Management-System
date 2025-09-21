import java.util.Date;

public class BookHistory {
    private Date dateBorrowed;
    private Date dateReturned;
    private int fine;

    public BookHistory(Date dateBorrowed, Date dateReturned) {
        this.dateBorrowed = dateBorrowed;
        this.dateReturned = dateReturned;
        fine = 0;
    }

    public int getFine() {
        return fine;
    }

    public void setFine(int fine) {
        this.fine = fine;
    }
}
