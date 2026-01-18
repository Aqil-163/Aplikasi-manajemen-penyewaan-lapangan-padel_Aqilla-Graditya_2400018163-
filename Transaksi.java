import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

public class Transaksi {
    private String nama;
    private Lapangan lapangan;
    private int durasi;
    private ArrayList<MenuMakanan> menu;
    private int bayar;

    public Transaksi(String nama, Lapangan lapangan, int durasi,
                     ArrayList<MenuMakanan> menu, int bayar) {
        this.nama = nama;
        this.lapangan = lapangan;
        this.durasi = durasi;
        this.menu = menu;
        this.bayar = bayar;
    }

    private String rupiah(int n) {
        return NumberFormat.getCurrencyInstance(new Locale("id","ID")).format(n);
    }

    public int totalMenu() {
        int total = 0;
        for (MenuMakanan m : menu) total += m.getSubtotal();
        return total;
    }

    public int totalBayar() {
        return lapangan.hitungBiaya(durasi) + totalMenu();
    }

    public int kembalian() {
        return bayar - totalBayar();
    }

    public String cetakStruk() {
        StringBuilder s = new StringBuilder();
        s.append("===== STRUK TRANSAKSI =====\n");
        s.append("Nama       : ").append(nama).append("\n");
        s.append("Lapangan   : ").append(lapangan.getJenis()).append("\n");
        s.append("Durasi     : ").append(durasi).append(" jam\n\n");

        s.append("Menu Pesanan:\n");
        for (MenuMakanan m : menu) {
            s.append("- ").append(m.getDetail()).append("\n");
        }

        s.append("\nBiaya Sewa : ").append(rupiah(lapangan.hitungBiaya(durasi))).append("\n");
        s.append("Total Menu : ").append(rupiah(totalMenu())).append("\n");
        s.append("---------------------------\n");
        s.append("Total Bayar: ").append(rupiah(totalBayar())).append("\n");
        s.append("Bayar      : ").append(rupiah(bayar)).append("\n");
        s.append("Kembalian  : ").append(rupiah(kembalian())).append("\n");
        s.append("===========================");

        return s.toString();
    }
}
