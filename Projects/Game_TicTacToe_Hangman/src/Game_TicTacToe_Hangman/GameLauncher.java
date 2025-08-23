package Game_TicTacToe_Hangman;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

// ------------ Main Launcher ------------
public class GameLauncher extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private MenuPanel menu;
    private TicTacToeGame ticTacToe;
    private HangmanGame hangman;

    public GameLauncher() {
        setTitle("Game Launcher");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 500);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        menu = new MenuPanel();
        ticTacToe = new TicTacToeGame();
        hangman = new HangmanGame();

        mainPanel.add(menu, "Menu");
        mainPanel.add(ticTacToe, "TicTacToe");
        mainPanel.add(hangman, "Hangman");

        add(mainPanel);
        cardLayout.show(mainPanel, "Menu");

        // Events
        menu.getTicTacToeButton().addActionListener(e -> {
            ticTacToe.resetGame();
            cardLayout.show(mainPanel, "TicTacToe");
        });

        menu.getHangmanButton().addActionListener(e -> {
            hangman.resetGame();
            cardLayout.show(mainPanel, "Hangman");
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GameLauncher().setVisible(true));
    }
}

// ------------ Menu Panel ------------
class MenuPanel extends JPanel {
    private JButton ticTacToeButton;
    private JButton hangmanButton;

    public MenuPanel() {
        setLayout(new GridLayout(3, 1, 10, 10));
        JLabel title = new JLabel("Choose a Game", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        ticTacToeButton = new JButton("Tic Tac Toe");
        hangmanButton = new JButton("Hangman");

        add(title);
        add(ticTacToeButton);
        add(hangmanButton);
    }

    public JButton getTicTacToeButton() {
        return ticTacToeButton;
    }

    public JButton getHangmanButton() {
        return hangmanButton;
    }
}

// ------------ Tic Tac Toe ------------
class TicTacToeGame extends JPanel {
    private JButton[] buttons = new JButton[9];
    private char currentPlayer;
    private boolean gameEnded;

    public TicTacToeGame() {
        setLayout(new GridLayout(3, 3));
        initializeBoard();
    }

    private void initializeBoard() {
        for (int i = 0; i < 9; i++) {
            final int index = i;
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 40));
            buttons[i].addActionListener(e -> handleMove(index));
            add(buttons[i]);
        }
        resetGame();
    }

    private void handleMove(int index) {
        if (gameEnded || !buttons[index].getText().equals("")) return;

        buttons[index].setText(String.valueOf(currentPlayer));
        if (checkWin()) {
            gameEnded = true;
            JOptionPane.showMessageDialog(this, "Player " + currentPlayer + " wins!");
            askReplay();
        } else if (isDraw()) {
            gameEnded = true;
            JOptionPane.showMessageDialog(this, "It's a draw!");
            askReplay();
        } else {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }

    private boolean checkWin() {
        String p = String.valueOf(currentPlayer);
        return checkLine(p, 0, 1, 2) || checkLine(p, 3, 4, 5) || checkLine(p, 6, 7, 8) || // rows
               checkLine(p, 0, 3, 6) || checkLine(p, 1, 4, 7) || checkLine(p, 2, 5, 8) || // cols
               checkLine(p, 0, 4, 8) || checkLine(p, 2, 4, 6);                           // diagonals
    }

    private boolean checkLine(String p, int a, int b, int c) {
        return buttons[a].getText().equals(p) &&
               buttons[b].getText().equals(p) &&
               buttons[c].getText().equals(p);
    }

    private boolean isDraw() {
        for (JButton b : buttons) {
            if (b.getText().equals("")) return false;
        }
        return true;
    }

    private void askReplay() {
        int option = JOptionPane.showConfirmDialog(this, "Play Again?", "Tic Tac Toe", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            resetGame();
        }
    }

    public void resetGame() {
        currentPlayer = 'X';
        gameEnded = false;
        for (JButton b : buttons) {
            b.setText("");
        }
    }
}

// ------------ Hangman ------------
class HangmanGame extends JPanel {
    private final String[] words = {
        "bow", "apple", "chest", "nail", "tornado", "youtube", "lightning",
        "traffic", "waterfall", "mcdonalds", "patrick", "superman",
        "tooth", "sunflower", "keyboard", "island", "pikachu", "nintendo",
        "facebook", "eyebrow", "spongebob", "creeper", "octopus", "church"
    };
    private String selectedWord;
    private char[] guessedWord;
    private int misses;

    private JLabel wordLabel, hangmanLabel;
    private JTextField input;
    private JButton guessButton;

    public HangmanGame() {
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new GridLayout(2, 1));
        wordLabel = new JLabel("", SwingConstants.CENTER);
        wordLabel.setFont(new Font("Monospaced", Font.BOLD, 30));
        hangmanLabel = new JLabel("", SwingConstants.CENTER);
        top.add(wordLabel);
        top.add(hangmanLabel);

        JPanel bottom = new JPanel();
        input = new JTextField(1);
        guessButton = new JButton("Guess");
        bottom.add(new JLabel("Enter letter: "));
        bottom.add(input);
        bottom.add(guessButton);

        add(top, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        guessButton.addActionListener(e -> processGuess());

        resetGame();
    }

    public void resetGame() {
        Random rand = new Random();
        selectedWord = words[rand.nextInt(words.length)];
        guessedWord = new char[selectedWord.length()];
        for (int i = 0; i < guessedWord.length; i++) guessedWord[i] = '_';
        misses = 0;
        updateUIState();
    }

    private void processGuess() {
        String txt = input.getText().toLowerCase();
        if (txt.length() != 1 || !Character.isLetter(txt.charAt(0))) return;
        char guess = txt.charAt(0);
        input.setText("");

        boolean found = false;
        for (int i = 0; i < selectedWord.length(); i++) {
            if (selectedWord.charAt(i) == guess && guessedWord[i] == '_') {
                guessedWord[i] = guess;
                found = true;
            }
        }

        if (!found) misses++;

        updateUIState();

        if (String.valueOf(guessedWord).equals(selectedWord)) {
            JOptionPane.showMessageDialog(this, "You saved your friend! Word: " + selectedWord);
            askReplay();
        } else if (misses >= 6) {
            hangmanLabel.setText(drawHangman());
            JOptionPane.showMessageDialog(this, "You failed! Word was: " + selectedWord);
            askReplay();
        }
    }

    private void updateUIState() {
        wordLabel.setText(String.valueOf(guessedWord).replaceAll("", " ").trim());
        hangmanLabel.setText(drawHangman());
    }

    private String drawHangman() {
        String[] stages = {
            "  +---+\n      |\n      |\n      |",
            "  +---+\n  O   |\n      |\n      |",
            "  +---+\n  O   |\n  |   |\n      |",
            "  +---+\n  O   |\n /|   |\n      |",
            "  +---+\n  O   |\n /|\\  |\n      |",
            "  +---+\n  O   |\n /|\\  |\n /    |",
            "  +---+\n  O   |\n /|\\  |\n / \\  |"
        };
        return "<html><pre>" + stages[misses] + "</pre></html>";
    }

    private void askReplay() {
        int option = JOptionPane.showConfirmDialog(this, "Play Again?", "Hangman", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            resetGame();
        }
    }
}
