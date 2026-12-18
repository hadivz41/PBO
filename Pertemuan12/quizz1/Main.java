package quizz1;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Program Hewan ===");
        System.out.println("1. Kucing");
        System.out.println("2. Anjing");
        System.out.print("Pilih Masukkan (1/2): ");

        try{
            int pilihan = scanner.nextInt();
            Hewan hewan;

            if (pilihan == 1) {
                hewan = new Kucing();
                System.out.println("Hewan yang dipilih adalah Kucing.");
                System.out.println("Suara Kucing: ");
                hewan.suara();
            } else if (pilihan == 2) {
                hewan = new Anjing();
                System.out.println("Hewan yang dipilih adalah Anjing.");
                System.out.println("Suara Anjing: ");
                hewan.suara();
            } else {
                System.out.println("Pilihan tidak valid.");
                scanner.close();
                return;
            }
        } catch (InputMismatchException e) {
            System.out.println("Terjadi kesalahan input");
            System.out.println("Input tidak valid. Harap masukkan angka.");
        }

        scanner.close();
    }
}
