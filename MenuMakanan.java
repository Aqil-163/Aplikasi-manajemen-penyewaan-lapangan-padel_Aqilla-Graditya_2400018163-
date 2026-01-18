public class MenuMakanan {
    private String nama;
    private int harga;
    private int jumlah;

    public MenuMakanan(String nama, int harga, int jumlah) {
        this.nama = nama;
        this.harga = harga;
        this.jumlah = jumlah;
    }

    public int getSubtotal() {
        return harga * jumlah;
    }

    public String getDetail() {
        return nama + " x" + jumlah + " = Rp " + getSubtotal();
    }
}
