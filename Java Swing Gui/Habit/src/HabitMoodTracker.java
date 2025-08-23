import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.time.LocalDate;

// Core OOP classes
class Habit {
    private String name;
    private boolean completedToday;

    public Habit(String name) {
        this.name = name;
        this.completedToday = false;
    }

    public String getName() { return name; }
    public boolean isCompletedToday() { return completedToday; }
    public void setCompletedToday(boolean completed) { this.completedToday = completed; }
}

class MoodEntry {
    private LocalDate date;
    private String moodEmoji;
    private String notes;

    public MoodEntry(LocalDate date, String moodEmoji, String notes) {
        this.date = date;
        this.moodEmoji = moodEmoji;
        this.notes = notes;
    }

    public LocalDate getDate() { return date; }
    public String getMoodEmoji() { return moodEmoji; }
    public String getNotes() { return notes; }
}

class UserProfile {
    private String username;
    private java.util.List<Habit> habits = new ArrayList<>();
    private java.util.List<MoodEntry> moods = new ArrayList<>();

    public UserProfile(String username) {
        this.username = username;
    }

    public String getUsername() { return username; }
    public java.util.List<Habit> getHabits() { return habits; }
    public java.util.List<MoodEntry> getMoods() { return moods; }

    public void addHabit(Habit habit) {
        habits.add(habit);
    }

    public void addMoodEntry(MoodEntry mood) {
        moods.add(mood);
    }
}

class SuggestionEngine {
    public static java.util.List<String> suggestHabits(UserProfile user) {
        // Simple stub: if user mood has many sad faces, suggest “Exercise” etc.
        long sadCount = user.getMoods().stream()
            .filter(m -> m.getMoodEmoji().equals("😞")).count();

        java.util.List<String> suggestions = new ArrayList<>();
        if (sadCount > 2) {
            suggestions.add("Try daily exercise");
            suggestions.add("Meditate for 10 minutes");
        } else {
            suggestions.add("Keep up your good habits!");
        }
        return suggestions;
    }
}

// Main GUI application
public class HabitMoodTracker extends JFrame {
    private UserProfile user;
    private DefaultListModel<String> habitListModel = new DefaultListModel<>();
    private DefaultListModel<String> moodListModel = new DefaultListModel<>();
    private JTextField habitInput = new JTextField(15);
    private JComboBox<String> moodCombo;
    private JTextArea moodNotes = new JTextArea(3, 20);
    private JTextArea suggestionArea = new JTextArea(5, 30);

    public HabitMoodTracker() {
        setTitle("Personal Habit Builder & Mood Journal");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        user = new UserProfile("User1");

        // Layout
        JPanel panel = new JPanel(new BorderLayout());
        add(panel);

        // Habit panel
        JPanel habitPanel = new JPanel();
        habitPanel.setBorder(BorderFactory.createTitledBorder("Habits"));
        JList<String> habitList = new JList<>(habitListModel);
        JScrollPane habitScroll = new JScrollPane(habitList);
        habitScroll.setPreferredSize(new Dimension(250, 150));

        JButton addHabitBtn = new JButton("Add Habit");
        addHabitBtn.addActionListener(e -> {
            String habitName = habitInput.getText().trim();
            if (!habitName.isEmpty()) {
                Habit newHabit = new Habit(habitName);
                user.addHabit(newHabit);
                habitListModel.addElement(habitName);
                habitInput.setText("");
                updateSuggestions();
            }
        });

        habitPanel.add(new JLabel("New Habit:"));
        habitPanel.add(habitInput);
        habitPanel.add(addHabitBtn);
        habitPanel.add(habitScroll);

        // Mood panel
        JPanel moodPanel = new JPanel();
        moodPanel.setBorder(BorderFactory.createTitledBorder("Mood Journal"));
        moodPanel.setLayout(new BoxLayout(moodPanel, BoxLayout.Y_AXIS));

        String[] moods = {"😀", "😞", "😐", "😠", "😴"};
        moodCombo = new JComboBox<>(moods);
        JButton logMoodBtn = new JButton("Log Mood");
        logMoodBtn.addActionListener(e -> {
            String selectedMood = (String) moodCombo.getSelectedItem();
            String notes = moodNotes.getText().trim();
            MoodEntry entry = new MoodEntry(LocalDate.now(), selectedMood, notes);
            user.addMoodEntry(entry);
            moodListModel.addElement(LocalDate.now() + ": " + selectedMood + " " + notes);
            moodNotes.setText("");
            updateSuggestions();
        });

        JList<String> moodList = new JList<>(moodListModel);
        JScrollPane moodScroll = new JScrollPane(moodList);
        moodScroll.setPreferredSize(new Dimension(300, 150));

        moodPanel.add(new JLabel("Select Mood:"));
        moodPanel.add(moodCombo);
        moodPanel.add(new JLabel("Notes (optional):"));
        moodPanel.add(new JScrollPane(moodNotes));
        moodPanel.add(logMoodBtn);
        moodPanel.add(moodScroll);

        // Suggestions panel
        JPanel suggestionPanel = new JPanel();
        suggestionPanel.setBorder(BorderFactory.createTitledBorder("Suggestions"));
        suggestionArea.setEditable(false);
        suggestionArea.setLineWrap(true);
        suggestionArea.setWrapStyleWord(true);
        suggestionPanel.add(new JScrollPane(suggestionArea));

        // Add subpanels
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(habitPanel, BorderLayout.NORTH);
        leftPanel.add(suggestionPanel, BorderLayout.CENTER);

        panel.add(leftPanel, BorderLayout.WEST);
        panel.add(moodPanel, BorderLayout.EAST);

        updateSuggestions();
    }

    private void updateSuggestions() {
        java.util.List<String> suggestions = SuggestionEngine.suggestHabits(user);
        suggestionArea.setText("");
        for (String s : suggestions) {
            suggestionArea.append("- " + s + "\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HabitMoodTracker().setVisible(true);
        });
    }
}
