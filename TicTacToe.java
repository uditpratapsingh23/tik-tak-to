import javax.swing.*;
import java.awt.*;

public class TicTacToe extends JFrame {
    private final JButton[] cells = new JButton[9];
    private char currentPlayer = 'X';
    private boolean gameActive = true;

    public TicTacToe() {
        setTitle("Tic-Tac-Toe");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 480);
        setLocationRelativeTo(null);

        JLabel status = new JLabel("Player X's turn", SwingConstants.CENTER);
        status.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));

        JPanel board = new JPanel(new GridLayout(3, 3, 8, 8));
        board.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (int i = 0; i < cells.length; i++) {
            JButton cell = new JButton();
            cell.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 56));
            cell.setFocusPainted(false);
            board.add(cell);
            cells[i] = cell;

            cell.addActionListener(event -> {
                if (!gameActive || !cell.getText().isEmpty()) {
                    return;
                }
                cell.setText(String.valueOf(currentPlayer));
                checkResult(status);
            });
        }

        JButton reset = new JButton("Restart Game");
        reset.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 18));
        reset.addActionListener(event -> resetGame(status));

        setLayout(new BorderLayout());
        add(status, BorderLayout.NORTH);
        add(board, BorderLayout.CENTER);
        add(reset, BorderLayout.SOUTH);
    }

    private void checkResult(JLabel status) {
        int[][] winningLines = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
        };

        for (int[] line : winningLines) {
            String mark = cells[line[0]].getText();
            if (!mark.isEmpty()
                    && mark.equals(cells[line[1]].getText())
                    && mark.equals(cells[line[2]].getText())) {
                status.setText("Player " + currentPlayer + " wins!");
                gameActive = false;
                for (JButton cell : cells) {
                    cell.setEnabled(false);
                }
                return;
            }
        }

        boolean draw = true;
        for (JButton cell : cells) {
            if (cell.getText().isEmpty()) {
                draw = false;
                break;
            }
        }

        if (draw) {
            status.setText("It's a draw!");
            gameActive = false;
        } else {
            currentPlayer = currentPlayer == 'X' ? 'O' : 'X';
            status.setText("Player " + currentPlayer + "'s turn");
        }
    }

    private void resetGame(JLabel status) {
        currentPlayer = 'X';
        gameActive = true;
        status.setText("Player X's turn");
        for (JButton cell : cells) {
            cell.setText("");
            cell.setEnabled(true);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToe().setVisible(true));
    }
}
