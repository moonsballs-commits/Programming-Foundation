// import java.util.Scanner;

// public class Java_2_Function {

//     static String name;
//     static int age;
//     static double salary;

//     //function to input data
//     public static void inputData(Scanner input) {

//         System.out.print("Name: ");
//         name = input.nextLine().trim(); //trim to remove leading
//         if (!name.matches("[a-zA-Z ]+")) { //regex to check if name only contains letters and spaces
//             throw new IllegalArgumentException(
//                 "Name only accepts letters."
//             );
//         }

//         System.out.print("Age: ");
//         age = Integer.parseInt(input.nextLine());
//         if (age <= 0) {
//             throw new IllegalArgumentException(
//                 "Age must be greater than 0."
//             );
//         }

//         System.out.print("Salary: ");
//         salary = Double.parseDouble(input.nextLine());
//         if (salary < 0) {
//             throw new IllegalArgumentException(
//                 "Salary must be greater than or equal to 0."
//             );
//         }
//     }

//     //function to process data
//     public static String processData() {

//         final int MIN_AGE = 21;
//         final double AUTO_ELIGIBLE_SALARY = 8_000_000; //use underscore for better readability
//         final double MIN_SALARY = 3_000_000; //use underscore for better readability

//         if (age < MIN_AGE) {
//             return "Not eligible by age.";
//         } else if (salary >= AUTO_ELIGIBLE_SALARY) {
//             return "Eligible";
//         } else if (salary >= MIN_SALARY) {
//             return "Manual review.";
//         } 
//         return "Not eligible by salary.";
//     }

//     //function to output data
//     public static void outputData(String decision) {

//         System.out.println("\n=== Customer Data ===");
//         System.out.println("Name    : " + name);
//         System.out.println("Age     : " + age);
//         System.out.println("Salary  : " + salary);
//         System.out.println("Status  : " + decision);
//     }
// }

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Java_2_Function {

    static String name;
    static int age;
    static double salary;

    public static void inputData(String n, int a, double s) {

        name = n;
        age = a;
        salary = s;

        if (!name.matches("[a-zA-Z ]+")) {
            throw new IllegalArgumentException("Name only accepts letters.");
        }

        if (age <= 0) {
            throw new IllegalArgumentException("Age must be greater than 0.");
        }

        if (salary < 0) {
            throw new IllegalArgumentException("Salary must be greater than or equal to 0.");
        }
    }

    public static String processData() {

        final int MIN_AGE = 21;
        final double AUTO_ELIGIBLE_SALARY = 8_000_000;
        final double MIN_SALARY = 3_000_000;

        if (age < MIN_AGE) {
            return "Not eligible by age.";
        } else if (salary >= AUTO_ELIGIBLE_SALARY) {
            return "Eligible";
        } else if (salary >= MIN_SALARY) {
            return "Manual review.";
        }
        return "Not eligible by salary.";
    }

    public static void outputData(String decision) {

        System.out.println("\n==== Customer Data ====");
        System.out.println("Name   : " + name);
        System.out.println("Age    : " + age);
        System.out.println("Salary : " + salary);
        System.out.println("Status : " + decision);
        System.out.println("------------------------");
    }

    public static void csvFilesProcess(String filename) {

        try{
            
            BufferedReader reader = new BufferedReader (
                new FileReader(filename));

            String line;

            reader.readLine(); //skip header

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                String name = data[0];
                int age = Integer.parseInt(data[1]);
                double salary = 0;
                if (!data[2].trim().isEmpty()) {

                    salary = Double.parseDouble(data[2].trim());
                }

                inputData(name, age, salary);
                String decision = processData();
                outputData(decision);

            }
        } catch (IOException e) {
            System.out.println("File not found, or can not read.");
        }
    }
}
