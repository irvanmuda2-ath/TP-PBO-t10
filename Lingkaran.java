package P10_PBO;

    public class Lingkaran extends Bentuk {
    double r;

    public Lingkaran(double r) {
        this.r = r;
    }

    public double luas() {
        return Math.PI * r * r;
    }
}


