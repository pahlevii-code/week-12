class Pelanggan {
    static int jumlahPelanggan = 0;
    String nama;

    Pelanggan(String nama) {
        this.nama = nama;
        jumlahPelanggan++;
    }

    void tampil() {
        System.out.println("Pelanggan: " + nama);
    }
}

public class Latihanpelanggan {
    public static void main(String[] args) {
        Pelanggan p1 = new Pelanggan("Ayu");
        Pelanggan p2 = new Pelanggan("Bima");
        Pelanggan p3 = new Pelanggan("Cici");
        p1.tampil();
        p2.tampil();
        p3.tampil();
        System.out.println("Jumlah pelanggan: " + Pelanggan.jumlahPelanggan);
    }
}