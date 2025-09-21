import java.util.HashMap;
import java.util.List;

public class Patron {
    private static int patronIdIndex = 1;
    private String patronId;
    private String patronName;
    private HashMap<String, List<BookHistory>> borrowedHistory;

    public Patron(String patronName) {
        patronId = "P"+patronIdIndex;
        this.patronName = patronName;
        this.borrowedHistory = new HashMap<>();
        patronIdIndex++;
    }

    public String getPatronName() {
        return patronName;
    }

    public void setPatronName(String patronName) {
        this.patronName = patronName;
    }

    public String getPatronId() {
        return patronId;
    }

    public HashMap<String, List<BookHistory>> getBorrowedHistory() {
        return borrowedHistory;
    }

    public int getTotalFine() {
        int totalFine = 0;
        for (List<BookHistory> histories : borrowedHistory.values()) {
            for (BookHistory history : histories) {
                totalFine += history.getFine();
            }
        }
        return totalFine;
    }
}
