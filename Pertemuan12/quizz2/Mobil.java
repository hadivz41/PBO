package quizz2;

public class Mobil extends Kendaraan {
    @Override
    public int hitungBiaya(int jam) {
        return 5000 * jam;
    }

    @Override
    public String jenisKendaraan() {
        return "Mobil";
    }
}