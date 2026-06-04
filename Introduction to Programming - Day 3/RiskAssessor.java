public class RiskAssessor {

    public String assess(Customer customer) {
        if (customer.age < 21) {
            System.out.println("Not Eligible");
        }
        else if (customer.salary >= 8_000_000) {
            System.out.println("Eligible");
        }
        else if (customer.salary >= 3_000_000) {
            System.out.println("Manual Review");
        }
        else {
            return ("Not Eligible");
        }
    }
}