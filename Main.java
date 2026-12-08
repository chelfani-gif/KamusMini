package kamusmini;

import javax.swing.SwingUtilities;

/**
 * Titik masuk program Kamus Mini.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KamusGUI().setVisible(true));
    }
}
