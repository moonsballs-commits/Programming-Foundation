import java.util.HashMap;

public class Java_2 {
    public static void main(String[] args) {
        HashMap<String, Integer> summary = new HashMap<>();

        summary.put("Eligible", 0);
        summary.put("Not Eligible", 0);
        summary.put("Manual Review", 0);

        summary.put("Eligible", summary.get("Eligible") + 1);

        System.out.println(summary);
    }
}

//add linked to more consistency in output (LinkedHashMap)

