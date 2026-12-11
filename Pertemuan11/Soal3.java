import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine(); // Membuang input yang salah agar tidak dibaca berulang.
            } catch (Exception e) {
                System.out.println("Terjadi error lain: " + e.getMessage());
                break;
            }
        }

        sc.close();
    }
}
