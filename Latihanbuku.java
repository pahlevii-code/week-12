class buku {
    private String judul;
    private String penulis;
    private int harga;

    public buku(String judul, String penulis, int harga) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
    }

    void tampilkan() {
        System.out.println("judul :"+ judul  + "\npenulis : " + penulis + "\nRp : " + harga);
    }
}
public class Latihanbuku{
    public static void main(String[]args){
        buku b = new buku("Laskar Pelangi", "Andrea Hirata", 75000);
        b.tampilkan();

    }
    
}
