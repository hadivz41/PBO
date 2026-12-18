package quizz2;

public class Motor extends Kendaraan {
    @Override
    public int hitungBiaya(int jam) {
        return 2000 * jam;
    }

    @Override
    public String jenisKendaraan() {
        return "Motor";
    }
}