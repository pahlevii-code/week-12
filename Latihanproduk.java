class Produk {
    private String nama;
    private int harga;
    private int stok;

    Produk(String nama, int harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    boolean kurangiStok(int jumlah) {
        if (jumlah <= 0 || jumlah > stok) {
            return false;
        }
        stok -= jumlah;
        return true;
    }

    int nilaiStok() {
        return harga * stok;
    }

    @Override
    public String toString() {
        return nama + " - Rp" + harga + " (stok: " + stok + ")";
    }
}

public class Latihanproduk {
    public static void main(String[] args) {
        Produk[] daftar = new Produk[3];
        daftar[0] = new Produk("Susu", 12000, 20);
        daftar[1] = new Produk("Roti", 8000, 15);
        daftar[2] = new Produk("Teh", 5000, 30);

        System.out.println("Kurangi 5 Susu : " + daftar[0].kurangiStok(5));
        System.out.println("Kurangi 20 Roti: " + daftar[1].kurangiStok(20));

        int totalNilai = 0;
        for (int i = 0; i < daftar.length; i++) {
            System.out.println(daftar[i] + " | Nilai stok: " + daftar[i].nilaiStok());
            totalNilai += daftar[i].nilaiStok();
        }
        System.out.println("Nilai seluruh stok: " + totalNilai);
    }
}