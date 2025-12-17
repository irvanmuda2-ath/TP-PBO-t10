package P10_PBO;

public class PersegiPanjang extends Bentuk {
    double panjang, lebar;

    public PersegiPanjang(double p, double l) {
        panjang = p;
        lebar = l;
    }

    public double luas() {
        return panjang * lebar;
    }
}
