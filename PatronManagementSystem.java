import java.util.ArrayList;

public class PatronManagementSystem {
    private ArrayList<Patron> patrons;
    PatronManagementSystem(){
        patrons = new ArrayList<>();
    }

    public ArrayList<Patron> getPatrons() {
        return patrons;
    }

    public void addPatron(Patron patron){
        this.patrons.add(patron);
        System.out.println("Patron added to library!");
    }

    public void RemoveBook(String patronId){
        patrons.removeIf(p -> p.getPatronName().equalsIgnoreCase(patronId));
        System.out.println("Patron removed from library!");
    }


}
