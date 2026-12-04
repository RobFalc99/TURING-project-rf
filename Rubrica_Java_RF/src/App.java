import javax.swing.SwingUtilities;
import rubrica.ui.RubricaFrame;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new RubricaFrame().setVisible(true);
        });
    }
}