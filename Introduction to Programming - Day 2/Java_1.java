// import java.util.Scanner;

// public class Java_1 {
//     public static void main(String[] args) {
//         try {
//             Scanner scanner = new Scanner(System.in);
//             System.out.print("Age: ");
//             int age = scanner.nextInt();
//             System.out.println("Next age: " + (age + 1));
//         } catch (java.util.InputMismatchException e) {
//             System.out.println("Masukan angka yang valid.");
//         }
//     }
// }


// import java.util.Scanner;

// public class Java_1 {
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);

//         while (true) {
//             try {
//                 System.out.print("Nama: ");
//                 String nama = input.nextLine();

//                 if (!nama.matches("[a-zA-Z ]+")) {
//                     throw new IllegalArgumentException("Nama hanya boleh berisi huruf.");
//                 }

//                 System.out.print("Umur: ");
//                 int umur = Integer.parseInt(input.nextLine());

//                 System.out.print("Penghasilan: ");
//                 double penghasilan = Double.parseDouble(input.nextLine());

//                 System.out.println("Nama: " + nama);
//                 System.out.println("Umur: " + umur);
//                 System.out.println("Penghasilan: " + penghasilan);

//                 if (umur < 21) {
//                     System.out.println("Not eligible by age");
//                 } else if (penghasilan >= 8_000_000) {
//                     System.out.println("Eligible");
//                 } else if (penghasilan >= 3_000_000) {
//                     System.out.println("Manual Review");
//                 } else {
//                     System.out.println("Not eligible by income");
//                 }

//             } catch (NumberFormatException e) {
//                 System.out.println("Umur dan penghasilan harus berupa angka.");
//             } catch (IllegalArgumentException e) {
//                 System.out.println(e.getMessage());
//             } catch (Exception e) {
//                 System.out.println("Terjadi kesalahan: " + e.getMessage());
//             }

//             System.out.print("Want to reinput data? Y/N: ");
//             String answer = input.nextLine();

//             if (answer.equalsIgnoreCase("N")) {
//                 break;
//             }
//         }

//         input.close();
//     }
// }


// import java.util.Scanner;

// public class Java_1 {

//     public static void checkAge(int age) {
//         final int MIN_AGE = 21;

//         if (age >= MIN_AGE) {
//             System.out.println("Eligible by age");
//         } else {
//             System.out.println("Not eligible by age");
//         }
//     }


//     public static void main(String[] args) {
//         checkAge(19);
//         checkAge(21);
//     }
// }

// import java.util.Scanner;

// public class Java_1 {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);

//         while(true){
//             try{
//                 System.out.print("Name: ");
//                 String name = scanner.nextLine();

//                 System.out.print("Age: ");
//                 int age = scanner.nextInt();

//                 System.out.print("Salary: ");
//                 double salary = scanner.nextDouble();

//                 System.out.println("Name: " + name);
//                 System.out.println("Age: " + age);
//                 System.out.println("Salary: " + salary);

//                 break; // exit the loop
//             } catch (Exception e) {
//                 System.out.println("Invalid input. Please try again.");
//                 scanner.nextLine(); // clear buffer
//             }


import java.util.Scanner;

public class Java_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Nama: ");
                String nama = input.nextLine();

                if (!nama.matches("[a-zA-Z ]+")) {
                    throw new IllegalArgumentException("Nama hanya boleh berisi huruf.");
                }

                System.out.print("Umur: ");
                int umur = Integer.parseInt(input.nextLine());

                System.out.print("Penghasilan: ");
                double penghasilan = Double.parseDouble(input.nextLine());

                System.out.println("Nama: " + nama);
                System.out.println("Umur: " + umur);
                System.out.println("Penghasilan: " + penghasilan);

                if (umur < 21) {
                    System.out.println("Not eligible by age");
                } else if (penghasilan >= 8_000_000) {
                    System.out.println("Eligible");
                } else if (penghasilan >= 3_000_000) {
                    System.out.println("Manual Review");
                } else {
                    System.out.println("Not eligible by income");
                }

            } catch (NumberFormatException e) {
                System.out.println("Umur dan penghasilan harus berupa angka.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan: " + e.getMessage());
            }

            System.out.print("Want to reinput data? Y/N: ");
            String answer = input.nextLine();

            if (answer.equalsIgnoreCase("N")) {
                break;
            }
        }

        input.close();
    }
}