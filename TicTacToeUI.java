import javax.swing.*;
import java.awt.*;

// ui
public class TicTacToeUI extends JFrame {
    // layout and navigation
    private JPanel cardPanel; 
    private CardLayout cardLayout;

    // game logic instance
    private TicTacToeGame engine = new TicTacToeGame();

    // UI components for game screen
    private JButton[][] buttons = new JButton[3][3];
    private JLabel scoreLabel;
    
    // statistics
    private int playerWins = 0;
    private int aiWins = 0;
    private int draws = 0;

    public TicTacToeUI() {
        // frame setup
        setTitle("Tic Tac Toe");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // two main screens
        setupMenu();
        setupGame();

        add(cardPanel);
    }

    // main menu screen with title n btns
    private void setupMenu() {
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(new Color(30, 30, 30)); // dark theme

        // title Label
        JLabel title = new JLabel("TIC TAC TOE");
        title.setFont(new Font("Serif", Font.BOLD, 50));
        title.setForeground(new Color(0, 200, 255));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // btns
        JButton playAI = createStyledButton("Play Against AI");
        JButton playPlayer = createStyledButton("Play Against Player");

        // transition to game
        playAI.addActionListener(e -> cardLayout.show(cardPanel, "GAME"));

        // layout Spacing
        menuPanel.add(Box.createVerticalGlue());
        menuPanel.add(title);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 40)));
        menuPanel.add(playAI);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        menuPanel.add(playPlayer);
        menuPanel.add(Box.createVerticalGlue());

        cardPanel.add(menuPanel, "MENU");
    }

    // score and 3x3 grid
    private void setupGame() {
        JPanel gameContainer = new JPanel(new BorderLayout());
        gameContainer.setBackground(new Color(30, 30, 30));

        // score top right
        scoreLabel = new JLabel("Player: 0 | AI: 0 | Draws: 0  ", SwingConstants.RIGHT);
        scoreLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        scoreLabel.setForeground(Color.WHITE);
        gameContainer.add(scoreLabel, BorderLayout.NORTH);

        // 3x3 grid
        JPanel grid = new JPanel(new GridLayout(3, 3, 10, 10)); // 10px spacing
        grid.setBackground(new Color(30, 30, 30));
        grid.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton("");
                buttons[i][j].setFont(new Font("Arial", Font.BOLD, 60));
                buttons[i][j].setFocusPainted(false);
                buttons[i][j].setBackground(new Color(50, 50, 50));
                buttons[i][j].setForeground(Color.WHITE);

                int row = i;
                int col = j;
                
                // clicking grid logic
                buttons[i][j].addActionListener(e -> handleTurn(row, col));
                grid.add(buttons[i][j]);
            }
        }

        gameContainer.add(grid, BorderLayout.CENTER);
        cardPanel.add(gameContainer, "GAME");
    }

     // logic - players move check win AI move check win
    private void handleTurn(int r, int c) {
        // player move
        if (engine.makeMove(r, c, 'X')) {
            buttons[r][c].setText("X");
            buttons[r][c].setForeground(new Color(255, 80, 80)); // Red for X

            if (isGameOver()) return;

            // AI logic - minimax
            int[] aiMove = engine.getBestMove();
            if (aiMove[0] != -1) {
                engine.makeMove(aiMove[0], aiMove[1], 'O');
                buttons[aiMove[0]][aiMove[1]].setText("O");
                buttons[aiMove[0]][aiMove[1]].setForeground(new Color(80, 255, 80)); // Green for O
                
                isGameOver();
            }
        }
    }

    // checks for winner and update UI
    private boolean isGameOver() {
        String status = engine.checkStatus();
        if (status.equals("ONGOING")) return false;

        // update counts
        if (status.equals("PLAYER")) playerWins++;
        else if (status.equals("AI")) aiWins++;
        else draws++;

        // update score
        scoreLabel.setText("Player: " + playerWins + " | AI: " + aiWins + " | Draws: " + draws + "  ");

        // inform user
        JOptionPane.showMessageDialog(this, "Game Over! Result: " + status);
        
        resetBoardUI();
        return true;
    }


    // reset the engine and btns
    private void resetBoardUI() {
        engine.resetBoard();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
            }
        }
    }

    // btn styling
    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(300, 50));
        btn.setFont(new Font("SansSerif", Font.PLAIN, 18));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFocusPainted(false);
        return btn;
    }
}