
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class KamusMini {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {

                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );

            } catch (Exception e) {

                System.out.println(
                        "Menggunakan tampilan default Java."
                );
            }

            KamusFrame aplikasi = new KamusFrame();

            aplikasi.setVisible(true);
        });
    }
}
