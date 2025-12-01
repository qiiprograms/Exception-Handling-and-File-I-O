import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class FileAssignmentMain {
    public static void main(String[] args) {

        // 1. Create file and write text
        try {
            FileWriter writer = new FileWriter("data.txt");
            writer.write("Ini isi file dari tugas OOP!\n");
            writer.write("Semangat belajar Exception Handling dan File I/O 😎🔥");
            writer.close();
            System.out.println("✔ File berhasil dibuat dan ditulis.");

        } catch (IOException e) {
            System.out.println("⚠ Terjadi kesalahan saat menulis file: " + e.getMessage());
        }

        // 2. Read file and display content
        try {
            File file = new File("data.txt");
            Scanner reader = new Scanner(file);

            System.out.println("\nIsi File:");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
            reader.close();

        } catch (IOException e) {
            System.out.println("⚠ File tidak ditemukan atau terjadi error saat membaca: " + e.getMessage());
        }

        // 3. Program completion message
        System.out.println("\nProgram selesai dijalankan.");
    }
}
