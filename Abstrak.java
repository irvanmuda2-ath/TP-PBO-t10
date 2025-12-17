package P10_PBO;

public class Abstrak {
    public abstract class Mahasiswa {
    protected String nama;
    protected String npm;

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNpm(String npm) {
        this.npm = npm;
    }

    public abstract String info();
}

}
