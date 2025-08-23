import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class PomodoroXPTracker {

    static class Task {
        String title;
        boolean completed;

        Task(String title) {
            this.title = title;
            this.completed = false;
        }

        void complete() {
            completed = true;
        }

        public String toString() {
            return (completed ? "[✔] " : "[ ] ") + title;
        }
    }

    static class User {
        int xp = 0;
        int level = 1;

        void addXP(int amount) {
            xp += amount;
            if (xp >= level * 100) {
                xp = 0;
                level++;
                JOptionPane.showMessageDialog(null, "🎉 Level Up! You're now level " + level);
            }
        }
    }

    private JFrame frame;
    private DefaultListModel<Task> taskListModel;
    private JList<Task> taskList;
    private JLabel xpLabel;
    private JLabel timerLabel;
    private Timer pomodoroTimer;
    private int timeLeft = 1500; // 25 minutes
    private User user;

    public PomodoroXPTracker() {
        user = new User();
        frame = new JFrame("🔥 Pomodoro XP Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 600);
        frame.setLocationRelativeTo(null);

        taskListModel = new DefaultListModel<>();
        taskList = new JList<>(taskListModel);
        taskList.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(taskList);

        JButton addButton = new JButton("➕ Add Task");
        JButton completeButton = new JButton("✅ Complete Task");
        JButton startTimerButton = new JButton("⏱ Start Pomodoro");

        addButton.setBackground(new Color(34, 139, 34));
        addButton.setForeground(Color.WHITE);
        completeButton.setBackground(new Color(70, 130, 180));
        completeButton.setForeground(Color.WHITE);
        startTimerButton.setBackground(new Color(255, 69, 0));
        startTimerButton.setForeground(Color.WHITE);

        xpLabel = new JLabel("XP: 0 | Level: 1");
        xpLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        xpLabel.setHorizontalAlignment(SwingConstants.CENTER);

        timerLabel = new JLabel("Timer: 25:00", SwingConstants.CENTER);
        timerLabel.setFont(new Font("Consolas", Font.BOLD, 28));
        timerLabel.setForeground(Color.RED);

        addButton.addActionListener(e -> {
            String title = JOptionPane.showInputDialog("Enter task title:");
            if (title != null && !title.trim().isEmpty()) {
                taskListModel.addElement(new Task(title));
            }
        });

        completeButton.addActionListener(e -> {
            Task selected = taskList.getSelectedValue();
            if (selected != null && !selected.completed) {
                selected.complete();
                taskList.repaint();
                user.addXP(10);
                xpLabel.setText("XP: " + user.xp + " | Level: " + user.level);
            }
        });

        startTimerButton.addActionListener(e -> startPomodoro());

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        buttonPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        buttonPanel.add(addButton);
        buttonPanel.add(completeButton);
        buttonPanel.add(startTimerButton);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        mainPanel.add(buttonPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(xpLabel, BorderLayout.SOUTH);

        frame.setLayout(new BorderLayout());
        frame.add(mainPanel, BorderLayout.CENTER);
        frame.add(timerLabel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    private void startPomodoro() {
        if (pomodoroTimer != null && pomodoroTimer.isRunning()) {
            return;
        }

        timeLeft = 1500;
        pomodoroTimer = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                if (timeLeft <= 0) {
                    pomodoroTimer.stop();
                    JOptionPane.showMessageDialog(frame, "🍅 Pomodoro Completed! Take a short break.");
                } else {
                    timeLeft--;
                    int minutes = timeLeft / 60;
                    int seconds = timeLeft % 60;
                    timerLabel.setText(String.format("Timer: %02d:%02d", minutes, seconds));
                }
            }
        });
        pomodoroTimer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PomodoroXPTracker::new);
    }
}