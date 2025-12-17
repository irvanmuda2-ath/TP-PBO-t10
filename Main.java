package P10_PBO;

public class Main {
    public static void main(String[] args) {

        Bentuk b1 = new PersegiPanjang(5, 3);
        Bentuk b2 = new Lingkaran(7);

        System.out.println("Luas Persegi Panjang: " + b1.luas());
        System.out.println("Luas Lingkaran      : " + b2.luas());

        Universitas u = new DataUniversitas();
        u.tampilData();

        Kendaraan k1 = new Mobil("Minibus", "Avanza", "Darat");
        k1.informasi();
    }
}
