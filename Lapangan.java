public abstract class Lapangan {
    protected String jenis;
    protected int hargaPerJam;

    public String getJenis() {
        return jenis;
    }

    public int hitungBiaya(int jam) {
        return jam * hargaPerJam;
    }
}
