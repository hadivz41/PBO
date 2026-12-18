package quizz2;

public class Bus extends Kendaraan {
    @Override
    public int hitungBiaya(int jam) {
        return 10000 * jam;
    }

    @Override
    public String jenisKendaraan() {
        return "Bus";
    }
}
