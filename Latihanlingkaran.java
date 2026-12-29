class lingkaran{
    double r;
    lingkaran(double r){
        this.r = r;
    }
    double luas(){
        return 3.14 * r * r;
    }
    double keliling(){
        return 2 * 3.14 * r;
    }

    void tampil(){
        System.out.println("lingkaran r=" + r + " | luas: " + luas() + " | keliling: " + keliling());
    }
}
public class Latihanlingkaran {
    public static void main(String[] args) {
        lingkaran ling = new lingkaran(7);
        ling.tampil();

    }
    
}
