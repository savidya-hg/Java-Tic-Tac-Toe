import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Run the GUI
        SwingUtilities.invokeLater(() -> {
            TicTacToeUI gameWindow = new TicTacToeUI();
            gameWindow.setVisible(true);
        });
    }
}