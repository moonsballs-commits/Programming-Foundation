package models;

public class RiskAssessor {

    public String assess(Customer customer) {
        if (customer.age < 21) {
            return("Not Eligible");
        }
        else if (customer.salary >= 8_000_000) {
            return("Eligible");
        }
        else if (customer.salary >= 3_000_000) {
            return("Manual Review");
        }
        else {
            return ("Not Eligible");
        }
    }
}