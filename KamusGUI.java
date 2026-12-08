package kamusmini;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Tampilan GUI (Java Swing) untuk aplikasi Kamus Mini.
 */
public class KamusGUI extends JFrame {

    private static final Color BIRU = new Color(37, 99, 235);
    private static final Color BIRU_MUDA = new Color(239, 246, 255);
    private static final Color ABU = new Color(100, 116, 139);

    private final Kamus kamus = new Kamus();

    private final JTextField inputKata = new JTextField();
    private final JButton tombolCari = new JButton("Cari");
    private final JButton tombolReset = new JButton("Reset");
    private final JLabel labelKata = new JLabel("-");
    private final JLabel labelArti = new JLabel("Ketik kata bahasa Inggris lalu tekan Cari");
    private final DefaultListModel<String> modelDaftar = new DefaultListModel<>();
    private final JList<String> daftarKata = new JList<>(modelDaftar);
    private final JLabel labelStatus = new JLabel();

    public KamusGUI() {
        super("Kamus Mini - Inggris ke Indonesia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 480);
        setMinimumSize(new Dimension(620, 420));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.add(buatHeader(), BorderLayout.NORTH);
        root.add(buatIsi(), BorderLayout.CENTER);
        root.add(buatStatusBar(), BorderLayout.SOUTH);
        setContentPane(root);

        isiDaftar("");
        pasangEvent();
    }

    // ------------------------------------------------------------------
    // Bagian tampilan
    // ------------------------------------------------------------------

    private JPanel buatHeader() {
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(BIRU);
        header.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel judul = new JLabel("Kamus Mini");
        judul.setFont(new Font("SansSerif", Font.BOLD, 24));
        judul.setForeground(Color.WHITE);

        JLabel sub = new JLabel("Inggris → Indonesia  •  " + kamus.jumlahKata() + " kosakata");
        sub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        sub.setForeground(new Color(219, 234, 254));

        header.add(judul);
        header.add(sub);
        return header;
    }

    private JPanel buatIsi() {
        JPanel isi = new JPanel(new BorderLayout(16, 0));
        isi.setBorder(new EmptyBorder(16, 20, 12, 20));
        isi.setBackground(Color.WHITE);
        isi.add(buatPanelCari(), BorderLayout.CENTER);
        isi.add(buatPanelDaftar(), BorderLayout.EAST);
        return isi;
    }

    private JPanel buatPanelCari() {
        JPanel panel = new JPanel(new BorderLayout(0, 14));
        panel.setOpaque(false);

        // Baris input
        JLabel labelInput = new JLabel("Masukkan kata (bahasa Inggris):");
        labelInput.setFont(new Font("SansSerif", Font.BOLD, 13));

        inputKata.setFont(new Font("SansSerif", Font.PLAIN, 16));
        inputKata.setToolTipText("Contoh: book, happy, run");

        tombolCari.setFont(new Font("SansSerif", Font.BOLD, 14));
        tombolCari.setBackground(BIRU);
        tombolCari.setForeground(Color.WHITE);
        tombolCari.setFocusPainted(false);
        tombolCari.setContentAreaFilled(false);
        tombolCari.setOpaque(true);
        tombolCari.setBorder(new EmptyBorder(8, 18, 8, 18));
        tombolCari.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        tombolReset.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tombolReset.setFocusPainted(false);
        tombolReset.setContentAreaFilled(false);
        tombolReset.setOpaque(true);
        tombolReset.setBackground(new Color(241, 245, 249));
        tombolReset.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225)),
                new EmptyBorder(7, 16, 7, 16)));
        tombolReset.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JPanel tombol = new JPanel(new GridLayout(1, 2, 6, 0));
        tombol.setOpaque(false);
        tombol.add(tombolCari);
        tombol.add(tombolReset);

        JPanel barisInput = new JPanel(new BorderLayout(8, 0));
        barisInput.setOpaque(false);
        barisInput.add(inputKata, BorderLayout.CENTER);
        barisInput.add(tombol, BorderLayout.EAST);

        JPanel atas = new JPanel(new BorderLayout(0, 6));
        atas.setOpaque(false);
        atas.add(labelInput, BorderLayout.NORTH);
        atas.add(barisInput, BorderLayout.CENTER);

        // Kartu hasil
        JPanel kartu = new JPanel();
        kartu.setLayout(new BoxLayout(kartu, BoxLayout.Y_AXIS));
        kartu.setBackground(BIRU_MUDA);
        kartu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(191, 219, 254)),
                new EmptyBorder(18, 20, 18, 20)));

        JLabel judulKata = new JLabel("KATA");
        judulKata.setFont(new Font("SansSerif", Font.BOLD, 11));
        judulKata.setForeground(ABU);

        labelKata.setFont(new Font("SansSerif", Font.BOLD, 26));
        labelKata.setForeground(new Color(30, 41, 59));

        JLabel judulArti = new JLabel("ARTI");
        judulArti.setFont(new Font("SansSerif", Font.BOLD, 11));
        judulArti.setForeground(ABU);

        labelArti.setFont(new Font("SansSerif", Font.PLAIN, 20));
        labelArti.setForeground(BIRU);

        kartu.add(judulKata);
        kartu.add(Box.createVerticalStrut(4));
        kartu.add(labelKata);
        kartu.add(Box.createVerticalStrut(16));
        kartu.add(judulArti);
        kartu.add(Box.createVerticalStrut(4));
        kartu.add(labelArti);
        kartu.add(Box.createVerticalGlue());

        panel.add(atas, BorderLayout.NORTH);
        panel.add(kartu, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buatPanelDaftar() {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setOpaque(false);
        panel.setPreferredSize(new Dimension(190, 0));

        JLabel judul = new JLabel("Daftar Kata");
        judul.setFont(new Font("SansSerif", Font.BOLD, 13));

        daftarKata.setFont(new Font("SansSerif", Font.PLAIN, 14));
        daftarKata.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        daftarKata.setToolTipText("Klik sebuah kata untuk melihat artinya");

        panel.add(judul, BorderLayout.NORTH);
        panel.add(new JScrollPane(daftarKata), BorderLayout.CENTER);
        return panel;
    }

    private JPanel buatStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBorder(new EmptyBorder(6, 20, 8, 20));
        bar.setBackground(new Color(248, 250, 252));
        labelStatus.setFont(new Font("SansSerif", Font.PLAIN, 12));
        labelStatus.setForeground(ABU);
        bar.add(labelStatus, BorderLayout.WEST);
        return bar;
    }

    // ------------------------------------------------------------------
    // Event & logika
    // ------------------------------------------------------------------

    private void pasangEvent() {
        tombolCari.addActionListener(e -> prosesCari());
        inputKata.addActionListener(e -> prosesCari());   // tekan Enter
        tombolReset.addActionListener(e -> reset());

        // Filter daftar kata secara langsung saat user mengetik
        inputKata.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e)  { isiDaftar(inputKata.getText()); }
            public void removeUpdate(DocumentEvent e)  { isiDaftar(inputKata.getText()); }
            public void changedUpdate(DocumentEvent e) { isiDaftar(inputKata.getText()); }
        });

        // Klik kata di daftar -> langsung tampil artinya
        daftarKata.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String dipilih = daftarKata.getSelectedValue();
                if (dipilih != null) {
                    tampilkanArti(dipilih);
                }
            }
        });
    }

    /** Dipanggil saat tombol Cari diklik atau Enter ditekan. */
    private void prosesCari() {
        tampilkanArti(inputKata.getText());
    }

    /** Mencari kata dan menampilkan hasilnya, termasuk penanganan exception. */
    public void tampilkanArti(String kata) {
        try {
            String arti = kamus.cari(kata);
            labelKata.setText(kata.trim().toLowerCase());
            labelArti.setText(arti);
            labelArti.setForeground(BIRU);
            labelStatus.setText("Kata \"" + kata.trim().toLowerCase() + "\" ditemukan.");
        } catch (KataTidakDitemukanException ex) {
            labelKata.setText(ex.getKata());
            labelArti.setText("(tidak ditemukan)");
            labelArti.setForeground(new Color(220, 38, 38));
            labelStatus.setText("Kata \"" + ex.getKata() + "\" tidak ada di kamus.");
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),               // "Kata tidak ada di kamus"
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException ex) {
            labelKata.setText("-");
            labelArti.setText("Ketik kata bahasa Inggris lalu tekan Cari");
            labelArti.setForeground(BIRU);
            labelStatus.setText("Input masih kosong.");
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Input Kosong",
                    JOptionPane.INFORMATION_MESSAGE);
        }
        inputKata.requestFocusInWindow();
    }

    /** Mengisi daftar kata, disaring berdasarkan awalan yang diketik. */
    private void isiDaftar(String awalan) {
        String filter = awalan == null ? "" : awalan.trim().toLowerCase();
        modelDaftar.clear();
        for (String k : kamus.semuaKata()) {
            if (k.startsWith(filter)) {
                modelDaftar.addElement(k);
            }
        }
        labelStatus.setText(modelDaftar.size() + " dari " + kamus.jumlahKata() + " kata ditampilkan");
    }

    private void reset() {
        inputKata.setText("");
        labelKata.setText("-");
        labelArti.setText("Ketik kata bahasa Inggris lalu tekan Cari");
        labelArti.setForeground(BIRU);
        daftarKata.clearSelection();
        isiDaftar("");
        inputKata.requestFocusInWindow();
    }

    /** Dipakai untuk mengisi kolom input secara program (mis. untuk demo). */
    public void setInput(String teks) {
        inputKata.setText(teks);
    }
}
