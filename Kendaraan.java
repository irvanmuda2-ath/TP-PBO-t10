package P10_PBO;

    public abstract class Kendaraan {
    protected String model;

    public Kendaraan(String model) {
        this.model = model;
    }

    public abstract void informasi();
}

