// import java.util.Scanner;

// public class Java_2 {

//     public static void assessment(String name, int age, double salary) {

        // String decision;
        // final int MIN_AGE = 21;
        // final double AUTO_ELIGIBLE_SALARY = 8_000_000; //use underscore for better readability
        // final double MIN_SALARY = 3_000_000; //use underscore for better readability

//         //function to assess eligibility
//         if (age < MIN_AGE) {
//             decision = "Not eligible by age";
//         } else if (salary >= AUTO_ELIGIBLE_SALARY) {
//             decision = "Eligible";
//         } else if (salary >= MIN_SALARY) {
//             decision = "Manual Review";
//         } else {
//             decision = "Not eligible by income";
//         }

//         System.out.println("Status: " + decision);
//     }

//     public static void main(String[] args) {

//         Scanner input = new Scanner(System.in);

//         while (true) {

//             try {

//                 System.out.print("Name: ");
//                 String name = input.nextLine();

//                 if (!name.matches("[a-zA-Z ]+")) {
//                     throw new IllegalArgumentException("Name only accepts letters.");
//                 }

//                 System.out.print("Age: ");
//                 int age = Integer.parseInt(input.nextLine());

//                 System.out.print("Salary: ");
//                 double salary = Double.parseDouble(input.nextLine());

//                 System.out.println("\n=== Customer Data ===");
//                 System.out.println("Name: " + name);
//                 System.out.println("Age: " + age);
//                 System.out.println("Salary: " + salary);


//                 assessment(name, age, salary);

//             } catch (NumberFormatException e) {
//                 System.out.println("Age and salary must be numbers.");
//             } catch (IllegalArgumentException e) {
//                 System.out.println(e.getMessage());
//             } catch (Exception e) {
//                 System.out.println("An error occurred: " + e.getMessage());
//             }

//             System.out.print("Wanna reinput data? (Y/N): ");
//             String answer = input.nextLine();

//             if (answer.equalsIgnoreCase("N")) {
//                 break;
//             }
//         }

//         input.close();
//     }
// }



////////////////////////////////////////////////////////////////////////////////////
// import java.util.Scanner;

// public class Java_2 {

//     static Scanner input = new Scanner(System.in);
//     static String decision; //variable to store decision
//     static String name;
//     static int age;
//     static double salary;

//     //function to input
//     public static void Java_2_inputData() {
//         System.out.print("Name: ");
//         name = input.nextLine();

//         if (!name.matches("[a-zA-Z ]+")) { //regex to allow only letters and spaces
//             throw new IllegalArgumentException("Name only accepts letters.");
//         }

//         System.out.print("Age: ");
//         age = Integer.parseInt(input.nextLine());

//         System.out.print("Salary: ");
//         salary = Double.parseDouble(input.nextLine());
//     }

//     //function to process data
//     public static void processData() {
//         final int MIN_AGE = 21;
//         final double AUTO_ELIGIBLE_SALARY = 8_000_000; //use underscore for better readability
//         final double MIN_SALARY = 3_000_000; //use underscore for better readability

//         if (age < MIN_AGE) {
//             decision = "Not eligible by age.";
//         } else if (salary >= AUTO_ELIGIBLE_SALARY) {
//             decision = "Eligible";
//         } else if (salary >= MIN_SALARY) {
//             decision = "Manual review.";
//         } else {
//             decision = "Not eligible by income.";
//         }
//     }

//     //function to output data
//     public static void outputData() {
//         System.out.println("\n=== Customer Data ===");
//         System.out.println("Name: " + name);
//         System.out.println("Age: " + age);
//         System.out.println("Salary: " + salary);
//         System.out.println("Status: " + decision);
//     }

//     public static void main(String[] args) {

//         while (true) {
//             try {
//                 Java_2_inputData();
//                 Java_2_processData();
//                 Java_2_outputData();

//             } catch (NumberFormatException e) { //catch for number format
//                 System.out.println("Age and salary must be numbers!");
//             } catch (IllegalArgumentException e) { //catch for illegal argument
//                 System.out.println(e.getMessage());
//             }

//             System.out.print("\nWanna reinput data? (Y/N): ");
//             String answer = input.nextLine();

//             if (answer.equalsIgnoreCase("N")) {
//                 break;
//             }
//         }

//         input.close(); //close scanner
//     }
// }

////////////////////////////////////////////////////////////////////////////////////
// import java.util.Scanner;

// public class Java_2_Main{
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);

//         //membaca file (hardcoded: customer.csv)


//         while (true) {
//             try {
//                 Java_2_Function.inputData(input);
//                 String decision = Java_2_Function.processData();
//                 Java_2_Function.outputData(decision);

//             } catch (NumberFormatException e) {
//                 System.out.println("Age and salary must be numbers.");
//             } catch (IllegalArgumentException e) {
//                 System.out.println(e.getMessage());
//             } catch (Exception e) {
//                 System.out.println("An error occurred: " + e.getMessage());
//             }

//             System.out.print("\nWanna reinput data? (Y/N): ");
//             String answer = input.nextLine();

//             if (answer.equalsIgnoreCase("N")) {
//                 break;
//             }
//         }

//         input.close();
//     }
// }

/////////////////////////////////////////////////////////////////////////////////////////
// import java.io.BufferedReader;
// import java.io.FileReader;

// public class Java_2_Main {

//     public static void main(String[] args) {

//         //path file csv (hardcoded)
//         // String file = "D:/Code/Introduction to Programming - Day 2/Customer.csv";

//         try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {

//             String line;

//             //skip header
//             reader.readLine();

//             while ((line = reader.readLine()) != null) {

//                 try {
//                     String[] data = line.split(",");

//                     String name = data[0];
//                     int age = Integer.parseInt(data[1]);
//                     double salary = Double.parseDouble(data[2]);
                    
//                     Java_2_Function.inputData(name, age, salary);

//                     String decision = Java_2_Function.processData();

//                     Java_2_Function.outputData(decision);

//                 } catch (NumberFormatException e) {
//                     System.out.println("Age and salary must be numbers.");
//                 } catch (IllegalArgumentException e) {
//                     System.out.println(e.getMessage());
//                 } catch (Exception e) {
//                     System.out.println("Error in row: " + e.getMessage());
//                 }
//             }

//             reader.close();

//         } catch (Exception e) {
//             System.out.println("Failed to read file: " + e.getMessage());
//         }
//     }
// }
///////////////////////////////////////////////////////////////////////////////////////////////////////////////

// import java.io.BufferedReader;
// import java.io.reader;

// public class Java_2_Main {

//     public static void main(String[] args) {

//         String file = ["Customer.csv"]; //hardcoded file path

//         try (BufferReader input = new  BufferReader(new))
//     }

// }


public class Java_2_Main {

        public static void main(String[] args) {

                if (args.length < 1) {
                        System.out.println("Usage: java Java_2_Main <filename>");
                        return;
                }

                String filename = args[0];
                Java_2_Function.csvFilesProcess(filename);
        }
}