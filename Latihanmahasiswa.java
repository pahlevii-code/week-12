class Mahasiswa {
    private String nama;
    private double ipk;

    Mahasiswa(String nama, double ipk) {
        this.nama = nama;
        setIpk(ipk);
    }

    Mahasiswa(String nama) {
        this(nama, 0.0);
    }

    String getNama() {
        return nama;
    }

    double getIpk() {
        return ipk;
    }

    void setIpk(double ipk) {
        if (ipk >= 0 && ipk <= 4.0) {
            this.ipk = ipk;
        } else {
            System.out.println("IPK tidak valid: " + ipk);
        }
    }

    boolean cumlaude() {
        return ipk >= 3.5;
    }

    void tampil() {
        System.out.println(nama + " IPK " + ipk + " | Cumlaude: " + cumlaude());
    }
}

public class Latihanmahasiswa {
    public static void main(String[] args) {
        Mahasiswa m1 = new Mahasiswa("Ayu", 3.75);
        Mahasiswa m2 = new Mahasiswa("Bima");
        m1.setIpk(5.2);
        m1.setIpk(3.9);
        m1.tampil();
        m2.tampil();
    }
}