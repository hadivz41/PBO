import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil " + a + " / " + b + " = " + hasil);
                break;
            } catch (InputMismatchException | ArithmeticException e) {
                if (e instanceof InputMismatchException) {
                    System.out.println("Input harus berupa angka bulat!");
                    sc.nextLine(); // Membersihkan input yang bukan bilangan bulat.
                } else {
                    System.out.println("Pembagian dengan nol tidak diperbolehkan!");
                }
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
