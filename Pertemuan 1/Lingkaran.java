import java.util.Scanner;

public class Lingkaran {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jari-jari lingkaran: ");
        double r = input.nextDouble();

        double keliling = 2 * Math.PI * r;
        double luas = Math.PI * Math.pow(r, 2);

        System.out.println("Keliling lingkaran adalah: " + keliling);
        System.out.println("Luas lingkaran adalah: " + luas);
        input.close();
    }
}
