// game engine
public class TicTacToeGame {
    private char[][] board;
    private final char PLAYER_X = 'X'; // Player 1
    private final char PLAYER_O = 'O'; // Player 2 or AI
    private final char EMPTY = ' ';

    private boolean vsAI = true;
    private char currentPlayer = PLAYER_X; // Track player turn

    public TicTacToeGame() {
        board = new char[3][3];
        resetBoard();
    }

    //set for new round
    public void resetBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = EMPTY;
        currentPlayer = 'X'; // Player 1 starts first
    }

    //true if the move was valid, false if the cell was used
    public boolean makeMove(int row, int col, char symbol) {
        if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == EMPTY) {
            board[row][col] = symbol;
            return true;
        }
        return false;
    }

    // evaluate the game and return game status.
    public String checkStatus() {
        if (checkWin(PLAYER_X)) return "PLAYER";
        if (checkWin(PLAYER_O)) return "AI"; // Used as P2/AI win label
        if (isBoardFull()) return "DRAW";
        return "ONGOING";
    }

    private boolean checkWin(char s) {
        //check rows and coloumns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == s && board[i][1] == s && board[i][2] == s) return true;
            if (board[0][i] == s && board[1][i] == s && board[2][i] == s) return true;
        }
        //check diagonals
        if (board[0][0] == s && board[1][1] == s && board[2][2] == s) return true;
        if (board[0][2] == s && board[1][1] == s && board[2][0] == s) return true;
        return false;
    }

    private boolean isBoardFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == EMPTY) return false;
        return true;
    }

    // PvP Helpers
    public void setVsAI(boolean vsAI) { this.vsAI = vsAI; }
    public boolean isVsAI() { return vsAI; }
    public char getCurrentPlayer() { return currentPlayer; }
    public void switchPlayer() {
        currentPlayer = (currentPlayer == PLAYER_X) ? PLAYER_O : PLAYER_X;
    }

    // AI Logic (Minimax)
    public int[] getBestMove() {
        int bestScore = Integer.MIN_VALUE;
        int[] move = {-1, -1};
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == EMPTY) {
                    board[i][j] = PLAYER_O;
                    int score = minimax(0, false);
                    board[i][j] = EMPTY;    //undo move
                    if (score > bestScore) {
                        bestScore = score;
                        move[0] = i; move[1] = j;
                    }
                }
            }
        }
        return move;
    }


    /* Recursive Minimax Algorithm
    simulates every possible game outcome to pick the best move*/
    private int minimax(int depth, boolean isMax) {
        if (checkWin(PLAYER_O)) return 10 - depth;
        if (checkWin(PLAYER_X)) return depth - 10;
        if (isBoardFull()) return 0;

        if (isMax) {
            int best = Integer.MIN_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == EMPTY) {
                        board[i][j] = PLAYER_O;
                        best = Math.max(best, minimax(depth + 1, false));
                        board[i][j] = EMPTY;
                    }
                }
            }
            return best;
        } else {
            int best = Integer.MAX_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == EMPTY) {
                        board[i][j] = PLAYER_X;
                        best = Math.min(best, minimax(depth + 1, true));
                        board[i][j] = EMPTY;
                    }
                }
            }
            return best;
        }
    }
}