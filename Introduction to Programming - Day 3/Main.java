public class Main {
    public static void main(String[] args) {
        Customer customer1 = new Customer("Edith", 21, 8_500_000, 4_000_000);
        customer1.showSummary();
        double dbr1 = customer1.calculateDBR();
        System.out.println("DBR: " + dbr1);
        RiskAssessor assessor = new RiskAssessor();
        String result = assessor.assess(customer1);
        System.out.println("Result: " + result);
    }
}