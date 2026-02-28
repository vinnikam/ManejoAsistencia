import interaccion.Ventana;

import javax.swing.*;

public class InicioVentana {
    public static void main(String[] args) {
        try {
            // Establece el Look and Feel del sistema operativo actual
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> new Ventana().setVisible(true));
    }
}
