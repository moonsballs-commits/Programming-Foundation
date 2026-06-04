// import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
// import java.util.List;
import java.util.Set;

public class BigO {
    public static void main(String[] args) {
        
    String [] Applicants = {"Rina", "Budi", "Andi", "Sari"};
    String [] ExistingLoans = {"Budi", "Budi", "Sari", "Rina"};
    
    Set<String> loan = new LinkedHashSet<>(); //hash to delete duplications
    Collections.addAll(loan, ExistingLoans);

    Set<String> app = new LinkedHashSet<>();
    Collections.addAll(app, Applicants);

    // List<String> Applicants = Arrays.asList("Rina", "Budi", "Andi", "Sari");
    // List<String> ExistingLoans = Arrays.asList("Budi", "Budi", "Sari");

    for (String Applicant : Applicants) {
        if (Arrays.asList(ExistingLoans).contains(Applicant)) {
            System.out.println(Applicant + " is manual review");
        } else {
            System.out.println(Applicant + " is normal");
            }
        }
    }
}
