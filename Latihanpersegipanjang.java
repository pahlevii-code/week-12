class persegipanjang{
double p;
double l;
    persegipanjang(double p, double l){
        this.p = p;
        this.l = l;
    }
    double luas(){
        return p * l;
    }
    double keliling(){
        return 2 * (p+l) ;
    }
    boolean persegi(){
       return p == l;
    }
    void tampil(){
    System.out.println("p=" + p + ", l=" + l + " | Luas: " + luas() + " | Keliling: " + keliling() + " | Persegi? " + persegi());
    }
}

public class Latihanpersegipanjang {
    public static void main(String[] args) {
        persegipanjang pp= new persegipanjang(7,6);
        pp.tampil();

    }
}
