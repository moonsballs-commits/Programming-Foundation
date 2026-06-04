import java.util.Scanner;

public class Java_2 {
    public static void main(String[] args) {
        try {
            // buka file
            File file = new File("test.txt");

            // baca file
            Scanner reader = new Scanner(file);

            // tampilkan isi file
            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                System.out.println(data);
            }

            reader.close(); // tutup scanner

        } catch (FileNotFoundException e) {
            System.out.println("File tidak ditemukan.");
            e.printStackTrace();
        }
    }
}