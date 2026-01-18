import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

public class MainFrame extends JFrame {

    private JTextField txtNama, txtBayar, txtTotal;
    private JComboBox<String> cbLapangan;
    private JSpinner spDurasi, spEsTeh, spKentang;
    private JCheckBox cbEsTeh, cbKentang;
    private JButton btnBayar;
    private JTextArea areaStruk;

    public MainFrame() {
        setTitle("Aplikasi Penyewaan Lapangan Padel");
        setSize(600, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(10, 2, 6, 6));
        panel.setBorder(BorderFactory.createTitledBorder("Input Transaksi"));

        txtNama = new JTextField();
        cbLapangan = new JComboBox<>(new String[]{"Indoor", "Outdoor"});
        spDurasi = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));

        cbEsTeh = new JCheckBox("Es Teh (Rp5.000)");
        spEsTeh = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));

        cbKentang = new JCheckBox("Kentang Goreng (Rp15.000)");
        spKentang = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));

        txtTotal = new JTextField();
        txtTotal.setEditable(false);
        txtTotal.setBackground(new Color(230, 230, 230));

        txtBayar = new JTextField();

        btnBayar = new JButton("Bayar & Cetak Struk");
        btnBayar.setEnabled(false);

        panel.add(new JLabel("Nama Penyewa"));
        panel.add(txtNama);
        panel.add(new JLabel("Jenis Lapangan"));
        panel.add(cbLapangan);
        panel.add(new JLabel("Durasi (Jam)"));
        panel.add(spDurasi);
        panel.add(cbEsTeh);
        panel.add(spEsTeh);
        panel.add(cbKentang);
        panel.add(spKentang);
        panel.add(new JLabel("Total Payment"));
        panel.add(txtTotal);
        panel.add(new JLabel("Uang Bayar"));
        panel.add(txtBayar);
        panel.add(btnBayar);

        add(panel, BorderLayout.NORTH);

        areaStruk = new JTextArea();
        areaStruk.setEditable(false);
        areaStruk.setFont(new Font("Monospaced", Font.PLAIN, 12));
        add(new JScrollPane(areaStruk), BorderLayout.CENTER);

        cbLapangan.addActionListener(e -> updateTotal());
        cbEsTeh.addActionListener(e -> updateTotal());
        cbKentang.addActionListener(e -> updateTotal());
        spDurasi.addChangeListener(e -> updateTotal());
        spEsTeh.addChangeListener(e -> updateTotal());
        spKentang.addChangeListener(e -> updateTotal());

        txtBayar.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { cekBayar(); }
            public void removeUpdate(DocumentEvent e) { cekBayar(); }
            public void changedUpdate(DocumentEvent e) { cekBayar(); }
        });

        btnBayar.addActionListener(e -> prosesBayar());

        updateTotal();
    }

    private String rupiah(int nilai) {
        return NumberFormat
                .getCurrencyInstance(new Locale("id", "ID"))
                .format(nilai);
    }

    private int hitungTotal() {
        Lapangan lapangan = cbLapangan.getSelectedItem().equals("Indoor")
                ? new LapanganIndoor()
                : new LapanganOutdoor();

        int totalMenu = 0;
        if (cbEsTeh.isSelected())
            totalMenu += 5000 * (int) spEsTeh.getValue();
        if (cbKentang.isSelected())
            totalMenu += 15000 * (int) spKentang.getValue();

        return lapangan.hitungBiaya((int) spDurasi.getValue()) + totalMenu;
    }

    private void updateTotal() {
        txtTotal.setText(rupiah(hitungTotal()));
        cekBayar();
    }

    private void cekBayar() {
        try {
            int bayar = Integer.parseInt(txtBayar.getText());
            btnBayar.setEnabled(bayar >= hitungTotal());
        } catch (Exception e) {
            btnBayar.setEnabled(false);
        }
    }

    private void prosesBayar() {
        Lapangan lapangan = cbLapangan.getSelectedItem().equals("Indoor")
                ? new LapanganIndoor()
                : new LapanganOutdoor();

        ArrayList<MenuMakanan> menu = new ArrayList<>();

        if (cbEsTeh.isSelected()) {
            menu.add(new MenuMakanan("Es Teh", 5000, (int) spEsTeh.getValue()));
        }
        if (cbKentang.isSelected()) {
            menu.add(new MenuMakanan("Kentang Goreng", 15000, (int) spKentang.getValue()));
        }

        Transaksi transaksi = new Transaksi(
                txtNama.getText(),
                lapangan,
                (int) spDurasi.getValue(),
                menu,
                Integer.parseInt(txtBayar.getText())
        );

        areaStruk.setText(transaksi.cetakStruk());
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
