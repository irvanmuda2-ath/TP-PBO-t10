package P10_PBO;

    public class BujurSangkar extends Bentuk {
    double sisi;

    public BujurSangkar(double s) {
        sisi = s;
    }

    public double luas() {
        return sisi * sisi;
    }
}
