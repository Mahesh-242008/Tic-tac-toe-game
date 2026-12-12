import javax.swing.*;
import java.awt.*;

/**
 * Two-player Tic-Tac-Toe using Swing (included with Java, no extra setup).
 * Save as Main.java, then:  javac Main.java  and  java Main
 */
public class Main extends JFrame {

    private static final int SIZE = 3;
    private static final char EMPTY = ' ';

    private final char[][] board = new char[SIZE][SIZE];
    private final JButton[][] buttons = new JButton[SIZE][SIZE];
    private final JLabel statusLabel = new JLabel("", SwingConstants.CENTER);

    private char currentPlayer;
    private boolean gameOver;
    private int moveCount;

    public Main() {
        super("Tic-Tac-Toe");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Status label (top)
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 20));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        add(statusLabel, BorderLayout.NORTH);

        // 3x3 grid (center)
        JPanel gridPanel = new JPanel(new GridLayout(SIZE, SIZE, 6, 6));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                JButton cell = new JButton();
                cell.setFont(new Font("SansSerif", Font.BOLD, 48));
                cell.setFocusPainted(false);
                cell.setPreferredSize(new Dimension(100, 100));

                final int r = row, c = col;
                cell.addActionListener(e -> handleMove(r, c)); // event handling

                buttons[row][col] = cell;
                gridPanel.add(cell);
            }
        }
        add(gridPanel, BorderLayout.CENTER);

        // Restart button (bottom)
        JButton restart = new JButton("Restart");
        restart.addActionListener(e -> resetGame());
        JPanel bottom = new JPanel();
        bottom.add(restart);
        add(bottom, BorderLayout.SOUTH);

        resetGame();
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    /** Handles a click on the cell at (row, col). */
    private void handleMove(int row, int col) {
        if (gameOver || board[row][col] != EMPTY) {
            return; // ignore clicks on filled cells or after the game ends
        }

        board[row][col] = currentPlayer;
        moveCount++;

        JButton cell = buttons[row][col];
        cell.setText(String.valueOf(currentPlayer));
        cell.setForeground(currentPlayer == 'X'
                ? new Color(37, 99, 235)
                : new Color(220, 38, 38));

        int[][] winLine = findWinningLine();
        if (winLine != null) {
            gameOver = true;
            for (int[] pos : winLine) {
                buttons[pos[0]][pos[1]].setBackground(new Color(187, 247, 208));
                buttons[pos[0]][pos[1]].setOpaque(true);
            }
            statusLabel.setText("Player " + currentPlayer + " wins!");
        } else if (moveCount == SIZE * SIZE) {
            gameOver = true;
            statusLabel.setText("It's a draw!");
        } else {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            statusLabel.setText("Player " + currentPlayer + "'s turn");
        }
    }

    /** Returns the three winning coordinates, or null if nobody has won. */
    private int[][] findWinningLine() {
        // Rows and columns
        for (int i = 0; i < SIZE; i++) {
            if (board[i][0] != EMPTY
                    && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return new int[][]{{i, 0}, {i, 1}, {i, 2}};
            }
            if (board[0][i] != EMPTY
                    && board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                return new int[][]{{0, i}, {1, i}, {2, i}};
            }
        }
        // Diagonals
        if (board[1][1] != EMPTY) {
            if (board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
                return new int[][]{{0, 0}, {1, 1}, {2, 2}};
            }
            if (board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
                return new int[][]{{0, 2}, {1, 1}, {2, 0}};
            }
        }
        return null;
    }

    /** Clears the board and starts a new game with X going first. */
    private void resetGame() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                board[row][col] = EMPTY;
                buttons[row][col].setText("");
                buttons[row][col].setOpaque(false);
                buttons[row][col].setBackground(null);
            }
        }
        currentPlayer = 'X';
        gameOver = false;
        moveCount = 0;
        statusLabel.setText("Player X's turn");
    }

    public static void main(String[] args) {
        // Cross-platform look so button colors (win highlight) show on macOS too
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) { }
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}