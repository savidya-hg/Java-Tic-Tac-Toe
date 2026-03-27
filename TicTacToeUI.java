import javax.swing.*;
import java.awt.*;

// UI //
public class TicTacToeUI extends JFrame {
    private JPanel cardPanel; // switching between Menu and Game
    private CardLayout cardLayout;

    public TicTacToeUI() {
        setTitle("Tic Tac St");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        setupMenu();
        setupGamePlaceholder();

        add(cardPanel);
    }

    private void setupMenu() {
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(new Color(40, 44, 52));

        JLabel title = new JLabel("TIC TAC ST");
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton playAI = new JButton("Play Against AI");
        JButton playPlayer = new JButton("Play Against Player");

        // center buttons
        playAI.setAlignmentX(Component.CENTER_ALIGNMENT);
        playPlayer.setAlignmentX(Component.CENTER_ALIGNMENT);

        // switch to game screen
        playAI.addActionListener(e -> cardLayout.show(cardPanel, "GAME"));

        menuPanel.add(Box.createVerticalGlue());
        menuPanel.add(title);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 50)));
        menuPanel.add(playAI);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        menuPanel.add(playPlayer);
        menuPanel.add(Box.createVerticalGlue());

        cardPanel.add(menuPanel, "MENU");
    }

    private void setupGamePlaceholder() {
        JPanel gamePlaceholder = new JPanel();
        gamePlaceholder.add(new JLabel("Game Board will load here..."));
        cardPanel.add(gamePlaceholder, "GAME");
    }
}