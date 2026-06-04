import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

import models.*; //import file from diff folder

public class Main {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Path: ");
        String file_path = input.nextLine();

        ArrayList<Customer> customers = readCustomersFromCsv(file_path);
        RiskAssessor assessor = new RiskAssessor();

        for (Customer customer : customers) {
            String decision = assessor.assess(customer);
            printCustomerReport(customer, decision);
        }
        input.close();
    }

    public static ArrayList<Customer> readCustomersFromCsv(String filename) {
        ArrayList<Customer> customers = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(
                new FileReader(filename));
            
            String line = reader.readLine();

            while ((line = reader.readLine()) != null) {
                
                String[] data = line.split(",");

                if (data.length < 2) {
                System.out.println("Invalid row: " + line);
                continue;
                }
                
                String name = data[0];
                int age = Integer.parseInt(data[1]);
                double salary = Double.parseDouble(data[2]);

                Customer customer = new Customer (name, age, salary);
                customers.add(customer);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return customers;
    }

    public static void printCustomerReport(Customer customer, String decision) {
        System.out.println("=== Customer Data ===");
        System.out.println("Name: " + customer.name);
        System.out.println("Age: " + customer.age);
        System.out.println("Salary: " + customer.salary);
        System.out.println("Status: " + decision + "\n");
    }
}
