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
    private JLabel turnLabel;
    
    // statistics
    private int p1Wins = 0;
    private int p2Wins = 0;
    private int draws = 0;

    public TicTacToeUI() {
        // frame setup
        setTitle("Tic Tac St");
        setSize(500, 650); 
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
        playAI.addActionListener(e -> {
            engine.setVsAI(true);
            resetGameSession();
            cardLayout.show(cardPanel, "GAME");
        });

        playPlayer.addActionListener(e -> {
            engine.setVsAI(false);
            resetGameSession();
            cardLayout.show(cardPanel, "GAME");
        });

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

        // header Panel
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(new Color(30, 30, 30));

        scoreLabel = new JLabel("P1: 0 | P2/AI: 0 | Draws: 0  ", SwingConstants.RIGHT);
        scoreLabel.setForeground(Color.WHITE);
        
        turnLabel = new JLabel("Player 1's Turn", SwingConstants.CENTER);
        turnLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        turnLabel.setForeground(Color.BLUE); // Player 1 Color

        header.add(scoreLabel);
        header.add(turnLabel);
        gameContainer.add(header, BorderLayout.NORTH);

        // 3x3 grid panel
        JPanel grid = new JPanel(new GridLayout(3, 3, 10, 10));
        grid.setBackground(new Color(30, 30, 30));
        grid.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton("");
                buttons[i][j].setFont(new Font("Arial", Font.BOLD, 60));
                buttons[i][j].setFocusPainted(false);
                buttons[i][j].setBackground(new Color(50, 50, 50));
                // buttons[i][j].setForeground(Color.WHITE);

                int row = i;
                int col = j;
                
                // clicking grid logic
                buttons[i][j].addActionListener(e -> handleTurn(row, col));
                grid.add(buttons[i][j]);
            }
        }
        gameContainer.add(grid, BorderLayout.CENTER);

        //Back btn
        JButton backBtn = new JButton("Menu");
        backBtn.addActionListener(e -> cardLayout.show(cardPanel, "MENU"));
        gameContainer.add(backBtn, BorderLayout.SOUTH);

        cardPanel.add(gameContainer, "GAME");
    }

     // logic - players move check win AI move check win
    private void handleTurn(int r, int c) {
        char currentSymbol = engine.getCurrentPlayer();
        // player move
        if (engine.makeMove(r, c, currentSymbol)) {
            buttons[r][c].setText(String.valueOf(currentSymbol));
            buttons[r][c].setForeground(currentSymbol == 'X' ? Color.BLUE : Color.RED);

            if (isGameOver()) return;

            // AI logic - minimax
            if (engine.isVsAI()) {
                int[] aiMove = engine.getBestMove();
                if (aiMove[0] != -1) {
                    engine.makeMove(aiMove[0], aiMove[1], 'O');
                    buttons[aiMove[0]][aiMove[1]].setText("O");
                    buttons[aiMove[0]][aiMove[1]].setForeground(Color.RED);
                    isGameOver();
                }
            } else {
                engine.switchPlayer();
                updateTurnLabel();
            }
        }
    }

    private void updateTurnLabel() {
        if (engine.getCurrentPlayer() == 'X') {
            turnLabel.setText("Player 1's Turn");
            turnLabel.setForeground(Color.BLUE);
        } else {
            turnLabel.setText("Player 2's Turn");
            turnLabel.setForeground(Color.RED);
        }
    }

    // checks for winner and update UI
    private boolean isGameOver() {
        String result = engine.checkStatus();
        if (result.equals("ONGOING")) return false;

        // update counts
        if (result.equals("PLAYER")) p1Wins++;
        else if (result.equals("AI")) p2Wins++;
        else draws++;

        // update score
        scoreLabel.setText("P1: " + p1Wins + " | P2/AI: " + p2Wins + " | Draws: " + draws + "  ");

        // inform user
        JOptionPane.showMessageDialog(this, "Result: " + result);
        
        resetBoardUI();
        return true;
    }


    // reset the engine and btns
    private void resetBoardUI() {
        engine.resetBoard();
        updateTurnLabel();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
            }
        }
    }

    private void resetGameSession() {
        p1Wins = 0; p2Wins = 0; draws = 0;
        scoreLabel.setText("P1: 0 | P2/AI: 0 | Draws: 0  ");
        resetBoardUI();
    }

    // btn styling
    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(300, 50));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        return btn;
    }
}