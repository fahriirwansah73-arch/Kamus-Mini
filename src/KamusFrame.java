
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.plaf.basic.BasicButtonUI;

public class KamusFrame extends JFrame {

    private final KamusData data;

    private JTextField inputKata;
    private JLabel hasilArti;
    private JLabel status;

    private JPopupMenu suggestionPopup;

    private final Color NAVY = new Color(24, 45, 78);
    private final Color BLUE = new Color(35, 95, 190);
    private final Color BG = new Color(242, 246, 252);
    private final Color TEXT = new Color(35, 49, 69);
    private final Color MUTED = new Color(110, 125, 145);

    public KamusFrame() {

        data = new KamusData();

        setTitle("Kamus Mini - English to Indonesian");
        setSize(780, 590);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // PANEL UTAMA
        JPanel root = new JPanel(new BorderLayout(0, 20));
        root.setBackground(BG);
        root.setBorder(new EmptyBorder(25, 35, 25, 35));

        // HEADER
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(22, 25, 22, 25));

        JLabel title = new JLabel("KAMUS MINI");
        title.setFont(new Font("SansSerif", Font.BOLD, 29));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "English - Indonesian Dictionary"
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(new Color(215, 225, 242));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(title);
        header.add(Box.createVerticalStrut(7));
        header.add(subtitle);

        // PANEL KONTEN
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Color.WHITE);
        content.setBorder(new EmptyBorder(25, 30, 25, 30));

        JLabel label = new JLabel(
                "Masukkan kata bahasa Inggris"
        );
        label.setFont(new Font("SansSerif", Font.BOLD, 15));
        label.setForeground(TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        // INPUT KATA
        inputKata = new JTextField();
        inputKata.setFont(new Font("SansSerif", Font.PLAIN, 16));
        inputKata.setForeground(TEXT);
        inputKata.setBackground(Color.WHITE);
        inputKata.setCaretColor(BLUE);

        inputKata.setPreferredSize(new Dimension(500, 46));
        inputKata.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 46)
        );

        inputKata.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(205, 217, 235), 1
                        ),
                        new EmptyBorder(8, 12, 8, 12)
                )
        );

        inputKata.setAlignmentX(Component.LEFT_ALIGNMENT);

        // POPUP REKOMENDASI
        suggestionPopup = new JPopupMenu();
        suggestionPopup.setBorder(
                BorderFactory.createLineBorder(
                        new Color(205, 217, 235)
                )
        );

        // MENDETEKSI PERUBAHAN INPUT
        inputKata.getDocument().addDocumentListener(
                new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                SwingUtilities.invokeLater(
                        () -> updateSuggestions()
                );
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                SwingUtilities.invokeLater(
                        () -> updateSuggestions()
                );
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                SwingUtilities.invokeLater(
                        () -> updateSuggestions()
                );
            }
        }
        );

        // TOMBOL TERJEMAHKAN
        JButton tombolCari = new JButton("TERJEMAHKAN");

        tombolCari.setFont(
                new Font("SansSerif", Font.BOLD, 13)
        );
        tombolCari.setForeground(Color.WHITE);
        tombolCari.setBackground(BLUE);
        tombolCari.setUI(new BasicButtonUI());
        tombolCari.setOpaque(true);
        tombolCari.setContentAreaFilled(true);
        tombolCari.setBorderPainted(false);
        tombolCari.setFocusPainted(false);
        tombolCari.setBorder(
                new EmptyBorder(14, 25, 14, 25)
        );
        tombolCari.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                )
        );

        // TOMBOL RESET
        JButton tombolReset = new JButton("RESET");

        tombolReset.setFont(
                new Font("SansSerif", Font.BOLD, 13)
        );
        tombolReset.setForeground(NAVY);
        tombolReset.setBackground(
                new Color(230, 237, 247)
        );
        tombolReset.setUI(new BasicButtonUI());
        tombolReset.setOpaque(true);
        tombolReset.setContentAreaFilled(true);
        tombolReset.setBorderPainted(false);
        tombolReset.setFocusPainted(false);
        tombolReset.setBorder(
                new EmptyBorder(14, 25, 14, 25)
        );
        tombolReset.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                )
        );

        // PANEL TOMBOL
        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 0)
        );

        buttons.setBackground(Color.WHITE);
        buttons.setAlignmentX(Component.LEFT_ALIGNMENT);

        buttons.add(tombolCari);
        buttons.add(tombolReset);

        // LABEL HASIL
        JLabel resultLabel = new JLabel(
                "HASIL TERJEMAHAN"
        );

        resultLabel.setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );
        resultLabel.setForeground(MUTED);
        resultLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // PANEL HASIL
        JPanel resultPanel = new JPanel();

        resultPanel.setLayout(
                new BoxLayout(resultPanel, BoxLayout.Y_AXIS)
        );

        resultPanel.setBackground(
                new Color(242, 247, 255)
        );

        resultPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(215, 226, 244)
                        ),
                        new EmptyBorder(18, 20, 18, 20)
                )
        );

        resultPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        resultPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 105)
        );

        hasilArti = new JLabel(
                "Terjemahan akan muncul di sini"
        );

        hasilArti.setFont(
                new Font("SansSerif", Font.BOLD, 21)
        );

        hasilArti.setForeground(NAVY);

        status = new JLabel(
                "Silakan masukkan kata untuk memulai."
        );

        status.setFont(
                new Font("SansSerif", Font.PLAIN, 12)
        );

        status.setForeground(MUTED);

        resultPanel.add(hasilArti);
        resultPanel.add(Box.createVerticalStrut(8));
        resultPanel.add(status);

        // JUMLAH KOSAKATA
        JLabel jumlahKata = new JLabel(
                "Total kosakata tersedia: " + data.jumlahKata()
        );

        jumlahKata.setFont(
                new Font("SansSerif", Font.PLAIN, 12)
        );

        jumlahKata.setForeground(MUTED);
        jumlahKata.setAlignmentX(Component.LEFT_ALIGNMENT);

        // SUSUN KOMPONEN
        content.add(label);
        content.add(Box.createVerticalStrut(12));
        content.add(inputKata);
        content.add(Box.createVerticalStrut(16));
        content.add(buttons);
        content.add(Box.createVerticalStrut(30));
        content.add(resultLabel);
        content.add(Box.createVerticalStrut(12));
        content.add(resultPanel);
        content.add(Box.createVerticalStrut(20));
        content.add(jumlahKata);

        // AKSI TOMBOL CARI
        tombolCari.addActionListener(e -> {
            suggestionPopup.setVisible(false);
            terjemahkan();
        });

        // ENTER UNTUK MENCARI
        inputKata.addActionListener(e -> {
            suggestionPopup.setVisible(false);
            terjemahkan();
        });

        // AKSI RESET
        tombolReset.addActionListener(e -> {

            suggestionPopup.setVisible(false);

            inputKata.setText("");

            hasilArti.setText(
                    "Terjemahan akan muncul di sini"
            );

            status.setText(
                    "Silakan masukkan kata untuk memulai."
            );

            inputKata.requestFocusInWindow();
        });

        // FOOTER
        JLabel footer = new JLabel(
                "Kamus Mini | Java HashMap Project"
        );

        footer.setFont(
                new Font("SansSerif", Font.PLAIN, 11)
        );

        footer.setForeground(MUTED);

        footer.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        // MENYATUKAN PANEL
        root.add(header, BorderLayout.NORTH);
        root.add(content, BorderLayout.CENTER);
        root.add(footer, BorderLayout.SOUTH);

        add(root);
    }

    // FITUR AUTOCOMPLETE
    private void updateSuggestions() {

        String keyword = inputKata.getText().trim();

        suggestionPopup.setVisible(false);
        suggestionPopup.removeAll();

        if (keyword.isEmpty()) {
            return;
        }

        // Mengambil rekomendasi dari HashMap
        java.util.List<String> suggestions
                = data.getSuggestions(keyword);

        if (suggestions.isEmpty()) {
            return;
        }

        // Membuat daftar rekomendasi
        for (String kata : suggestions) {

            String arti = data.cariArti(kata);

            JMenuItem item = new JMenuItem(
                    kata + "     —     " + arti
            );

            item.setFont(
                    new Font("SansSerif", Font.PLAIN, 13)
            );

            item.setForeground(TEXT);
            item.setBackground(Color.WHITE);

            item.setBorder(
                    new EmptyBorder(9, 12, 9, 12)
            );

            // Ketika rekomendasi diklik
            item.addActionListener(e -> {

                suggestionPopup.setVisible(false);

                inputKata.setText(kata);

                terjemahkan();

                inputKata.requestFocusInWindow();
            });

            suggestionPopup.add(item);
        }

        // Menampilkan rekomendasi di bawah input
        if (inputKata.isShowing()) {

            suggestionPopup.show(
                    inputKata,
                    0,
                    inputKata.getHeight()
            );
        }
    }

    // PROSES PENCARIAN TERJEMAHAN
    private void terjemahkan() {

        String kata = inputKata.getText().trim();

        if (kata.isEmpty()) {

            hasilArti.setText(
                    "Masukkan kata terlebih dahulu"
            );

            status.setText(
                    "Kolom pencarian masih kosong."
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Silakan masukkan kata terlebih dahulu!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );

            inputKata.requestFocusInWindow();
            return;
        }

        String arti = data.cariArti(kata);

        if (arti == null) {

            hasilArti.setText(
                    "Kata tidak ditemukan"
            );

            status.setText(
                    "Pencarian gagal. Silakan coba kata lain."
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Kata tidak ada di kamus",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );

        } else {

            hasilArti.setText(arti);

            status.setText(
                    "Terjemahan ditemukan untuk: " + kata
            );
        }
    }
}
