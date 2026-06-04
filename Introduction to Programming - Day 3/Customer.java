
public class Customer {
    String name;
    int age;
    double salary;
    double existingLoan;

    Customer(String name, int age, double salary, float existingLoan) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.existingLoan = existingLoan;
    }

    double calculateDBR() {
        double dbr = (this.existingLoan / this.salary) * 100;
        return dbr;
    }

    void showSummary() {
    System.out.println("Name: " + this.name);
    System.out.println("Age: " + this.age);
    System.out.println("Salary: " + this.salary);
    System.out.println("Existing Loan: " + this.existingLoan);
    }
}