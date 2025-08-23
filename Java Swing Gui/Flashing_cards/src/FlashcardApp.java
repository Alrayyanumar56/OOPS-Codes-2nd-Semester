import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;

// Main app class
public class FlashcardApp extends JFrame {

    // Flashcard class (OOP)
    static class Flashcard {
        private String question;
        private String answer;
        private int interval;
        private int repetition;

        public Flashcard(String question, String answer) {
            this.question = question;
            this.answer = answer;
            this.interval = 1;
            this.repetition = 0;
        }

        public String getQuestion() { return question; }
        public String getAnswer() { return answer; }

        public void markCorrect() {
            repetition++;
            interval *= 2;
        }

        public void markWrong() {
            repetition = 0;
            interval = 1;
        }
    }

    // Deck class to hold multiple flashcards
    static class Deck {
        private List<Flashcard> cards = new ArrayList<>();

        public void addCard(Flashcard card) {
            cards.add(card);
        }

        public List<Flashcard> getCards() {
            return cards;
        }
    }

    // Review session class to manage flashcards in queue
    static class ReviewSession {
        private Queue<Flashcard> queue;

        public ReviewSession(List<Flashcard> cards) {
            queue = new LinkedList<>(cards);
        }

        public boolean hasNext() {
            return !queue.isEmpty();
        }

        public Flashcard nextCard() {
            return queue.poll();
        }

        public void addCardLater(Flashcard card) {
            queue.offer(card);
        }
    }

    private JLabel cardLabel;
    private JButton flipBtn, correctBtn, wrongBtn;
    private JLabel scoreLabel;

    private Deck deck;
    private ReviewSession session;
    private Flashcard currentCard;
    private boolean showingQuestion = true;

    private int score = 0;

    public FlashcardApp() {
        setTitle("Study Flashcards with Spaced Repetition");
        setSize(600, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Create deck and add some sample cards
        deck = new Deck();
        deck.addCard(new Flashcard("What is OOP?", "Object-Oriented Programming"));
        deck.addCard(new Flashcard("Java keyword for inheritance?", "extends"));
        deck.addCard(new Flashcard("Which method starts a Java program?", "main(String[] args)"));
        deck.addCard(new Flashcard("What does JVM stand for?", "Java Virtual Machine"));

        session = new ReviewSession(deck.getCards());

        cardLabel = new JLabel("", SwingConstants.CENTER);
        cardLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        cardLabel.setOpaque(true);
        cardLabel.setBackground(Color.WHITE);
        cardLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
        cardLabel.setPreferredSize(new Dimension(550, 150));

        add(cardLabel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        flipBtn = new JButton("Flip Card");
        correctBtn = new JButton("Correct");
        wrongBtn = new JButton("Wrong");
        buttonPanel.add(flipBtn);
        buttonPanel.add(correctBtn);
        buttonPanel.add(wrongBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topPanel.add(scoreLabel);
        add(topPanel, BorderLayout.NORTH);

        // Button listeners
        flipBtn.addActionListener(e -> flipCard());
        correctBtn.addActionListener(e -> markCorrect());
        wrongBtn.addActionListener(e -> markWrong());

        loadNextCard();
    }

    private void loadNextCard() {
        if (session.hasNext()) {
            currentCard = session.nextCard();
            showingQuestion = true;
            cardLabel.setText("<html><div style='text-align:center;'>" + currentCard.getQuestion() + "</div></html>");
        } else {
            cardLabel.setText("<html><div style='text-align:center;'>Session Complete!<br>Your Score: " + score + "</div></html>");
            flipBtn.setEnabled(false);
            correctBtn.setEnabled(false);
            wrongBtn.setEnabled(false);
        }
    }

    private void flipCard() {
        if (currentCard == null) return;
        if (showingQuestion) {
            cardLabel.setText("<html><div style='text-align:center; color:blue;'>" + currentCard.getAnswer() + "</div></html>");
        } else {
            cardLabel.setText("<html><div style='text-align:center;'>" + currentCard.getQuestion() + "</div></html>");
        }
        showingQuestion = !showingQuestion;
    }

    private void markCorrect() {
        if (currentCard == null) return;
        currentCard.markCorrect();
        score++;
        scoreLabel.setText("Score: " + score);
        session.addCardLater(currentCard);
        loadNextCard();
    }

    private void markWrong() {
        if (currentCard == null) return;
        currentCard.markWrong();
        session.addCardLater(currentCard);
        loadNextCard();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlashcardApp app = new FlashcardApp();
            app.setVisible(true);
        });
    }
}
