class Kendaraan {
    private String nama;
    private int tahun;

    Kendaraan(String nama, int tahun) {
        this.nama = nama;
        this.tahun = tahun;
    }

    int umur(int tahunIni) {
        return tahunIni - tahun;
    }

    @Override
    public String toString() {
        return nama + " - " + tahun;
    }
}

public class Latihankendaraan {
    public static void main(String[] args) {
        Kendaraan k = new Kendaraan("Honda Beat", 2021);
        System.out.println(k);
        System.out.println("Umur: " + k.umur(2026) + " tahun");
    }
}