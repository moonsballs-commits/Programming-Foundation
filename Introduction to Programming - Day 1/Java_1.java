// public class Java_1 {
// public static void main(String[] args) {
//                 int a = 10;
//                 int b = 3;    
//                 System.out.println(a + b);
//                 System.out.println(a - b);
//                 System.out.println(a * b);
//                 System.out.println((double) a / b);
//         }
// }

// public class Java_1 {
//         public static void main(String[] args) {
//                 int age = 22;
//                 final int MIN_AGE = 21;
//          if (age >= MIN_AGE) {
//                         System.out.println("Eligible by age");
//                 } else {
//                         System.out.println("Not eligible by age");
//                 }
//         }
// }

// import Java.util.Scanner;

// public class Java_1 {
//         public static void main(String[] args) {
//                 Scanner input = new Scanner(System.in);

//                 String name = input.nextLine();
//                 int age = input.nextLine();

//                 System.out.println("Enter your name: ");
//                 System.out.println("Enter your age: ");
//                 System.out.println("Name: " + name);
//                 System.out.println("Age: " + age);

//                 input.close();

//         }
// }z


// import java.util.Scanner;

// public class Java_1 {
//         public static void main(String[] args) {

//                 Scanner input = new Scanner(System.in);
//                 System.out.println("Huruf: ");
//                 String huruf = input.nextLine();

//                 huruf = huruf.toUpperCase();
//                 String vokal = "AIUEO";

//                 if (vokal.contains(huruf)) {
//                         System.out.println("Huruf " + huruf + " adalah vokal");
//                 } else {
//                         System.out.println("Huruf " + huruf + " adalah konsonan");
//                 }
//         }
// }

// import java.util.Scanner;

// public class Java_1 {
//         public static void main(String[] args) {
//                 Scanner input = new Scanner(System.in);

//                 System.out.println("Nama: " + nama);
//                 String nama = input.nextLine();

//                 System.out.println("Umur: " + umur);
//                 int umur = Integer.parseInt(input.nextLine());

//                 System.out.println("Penghasilan: " + penghasilan);
//                 double penghasilan = Double.parseDouble(input.nextLine());


//                 input.close();

//                 if (umur >= 21 && penghasilan >= 3000000) {
//                         System.out.println("Eligible");
//                 } else {
//                         System.out.println("Not eligible");
//                 }
//         }
// }


// public class Java_1 {
//         public static void main(String[] args) {
// for (int i = 1; i <= 11; i = i + 2) {
//         System.out.println(i);
// }
//         }
// }

// import java.util.Scanner;

// public class Java_1 {
//         public static void main(String[] args) {
//                 int i = 1;
//                 while (i <= 5) {
//                         System.out.println(i);
//                         i = i + 1;
//                 }
//         }
// }

// public class Java_1 {
//         public static void main(String[] args) {
                
//                 Scanner input = new Scanner (System.in);

//                 while(true) {
//                         System.out.println("Y/N:");
//                         String answer = input.nextLine();
//                         if (answer.equalsIgnoreCase("N")) {
//                                 break;
//                         }

//                         System.out.println("Mau berhenti ga?");
//                 }
//         }
// }

// import java.util.Scanner;
// public class Java_1 {
//         public static void main(String[] args) {
//                 Scanner input = new Scanner(System.in);
                
//                 System.out.println("Nama: ");
//                 String nama = input.nextLine();

//                 System.out.println("Umur: ");
//                 int umur = Integer.parseInt(input.nextLine());

//                 System.out.println("Penghasilan: ");
//                 double penghasilan = Double.parseDouble(input.nextLine());

//                 System.out.println("Nama: " + nama);
//                 System.out.println("Umur: " + umur);
//                 System.out.println("Penghasilan: " + penghasilan);


//                 if (umur >= 21 && penghasilan >= 3000000) {
//                         System.out.println("Eligible");
//                 } else {
//                         System.out.println("Not eligible");

//                 while(true) {
//                         System.out.println("Want to reinput data? Y/N:");
//                         String answer = input.nextLine();
//                         if (answer.equalsIgnoreCase("N")) {
//                                 break;
//                         }
//                         else {
//                                 continue;
//                         }       
//                 }
//                 input.close();
//         }
// }
// }


// import java.util.Scanner;
// public class Java_1 {
//         public static void main(String[] args) {
//                 Scanner input = new Scanner(System.in);
                
//                 System.out.println("Nama: ");
//                 String nama = input.nextLine();

//                 System.out.println("Umur: ");
//                 int umur = Integer.parseInt(input.nextLine());

//                 System.out.println("Penghasilan: ");
//                 double penghasilan = Double.parseDouble(input.nextLine());

//                 System.out.println("Nama: " + nama);
//                 System.out.println("Umur: " + umur);
//                 System.out.println("Penghasilan: " + penghasilan);

//                 if (umur < 21) {
//                         System.out.println("Not eligible by age");
//                 } else if ( umur >= 21 && penghasilan > 8000000) {
//                         System.out.println("Eligible");
//                 } else if (umur >= 21 && penghasilan >= 3000000 && penghasilan <= 8000000) {
//                         System.out.println("Manual Review");
//                 } else {
//                         System.out.println("Not eligible by income");
//                 }

//                 while(true) {
//                         System.out.println("Want to reinput data? Y/N:");
//                         String answer = input.nextLine();
//                         if (answer.equalsIgnoreCase("N")) {
//                                 break;
//                         }
//                         else {
//                                 continue;
//                         }       
//                 }
//         }
// }


import java.util.Scanner;

public class Java_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("Nama: ");
            String nama = input.nextLine();

            System.out.println("Umur: ");
            int umur = Integer.parseInt(input.nextLine());

            System.out.println("Penghasilan: ");
            double penghasilan = Double.parseDouble(input.nextLine());

            System.out.println("Nama: " + nama);
            System.out.println("Umur: " + umur);
            System.out.println("Penghasilan: " + penghasilan);

            if (umur < 21) {
                System.out.println("Not eligible by age");
            } else if (penghasilan >= 8000000) {
                System.out.println("Eligible");
            } else if (penghasilan >= 3000000) {
                System.out.println("Manual Review");
            } else {
                System.out.println("Not eligible by income");
            }

            System.out.println("Want to reinput data? Y/N:");
            String answer = input.nextLine();

            if (answer.equalsIgnoreCase("N")) {
                break;
            }
          
        }

        input.close();
    }
}