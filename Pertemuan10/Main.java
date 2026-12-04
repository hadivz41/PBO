
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Hewan hewan;

        System.out.println("1. Reptil");
        System.out.println("2. Amfibi");
        System.out.print("Pilih jenis hewan: ");
        int pilih = input.nextInt();
        input.nextLine();

        if (pilih == 1) {
            hewan = new Reptil();
        } else {
            hewan = new Amfibi();
        }

        System.out.print("Nama hewan: ");
        hewan.nama = input.nextLine();

        System.out.print("Umur: ");
        hewan.umur = input.nextInt();
        input.nextLine();

        System.out.print("Jenis makanan: ");
        hewan.makanan = input.nextLine();

        System.out.print("Habitat: ");
        hewan.habitat = input.nextLine();

        System.out.print("Keunikan: ");
        hewan.keunikan = input.nextLine();

        System.out.println("\n=== DATA HEWAN ===");
        System.out.println("Nama: " + hewan.nama);
        System.out.println("Umur: " + hewan.umur);
        System.out.println("Makanan: " + hewan.makanan);
        System.out.println("Habitat: " + hewan.habitat);
        System.out.println("Keunikan: " + hewan.keunikan);

        hewan.bergerak();

        input.close();
    }
}
