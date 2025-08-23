import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.text.SimpleDateFormat;
import javax.sound.sampled.*;
import java.io.*;

class Task {
    private String name;
    private Date deadline;
    private String priority;
    private boolean completed;
    private String subject;
    
    public Task(String name, Date deadline, String priority, String subject) {
        this.name = name;
        this.deadline = deadline;
        this.priority = priority;
        this.completed = false;
        this.subject = subject;
    }
    
    public String getName() { return name; }
    public Date getDeadline() { return deadline; }
    public String getPriority() { return priority; }
    public boolean isCompleted() { return completed; }
    public String getSubject() { return subject; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        return String.format("%s - %s (Due: %s) [%s] - %s",
            subject,
            name,
            sdf.format(deadline),
            priority,
            completed ? "Done" : "Pending");
    }
}

public class SimpleToDoList extends JFrame {
    private DefaultListModel<Task> taskListModel = new DefaultListModel<>();
    private JList<Task> taskList = new JList<>(taskListModel);
    private JLabel statusLabel = new JLabel("Tasks: 0");
    
    JTextField taskNameField = new JTextField(20);
    JTextField deadlineField = new JTextField(10);
    JComboBox<String> priorityCombo = new JComboBox<>(new String[]{"High", "Medium", "Low"});
    JTextField subjectField = new JTextField(15);

    public SimpleToDoList() {
        super("Simple To-Do List");
        setSize(700, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Gradient background panel
        JPanel panel = new JPanel(new BorderLayout(15, 15)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(135, 206, 250);
                Color color2 = Color.WHITE;
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        add(panel);

        // Input panel with transparent background and FlowLayout
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        inputPanel.setOpaque(false);

        inputPanel.add(new JLabel("Subject:"));
        subjectField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        inputPanel.add(subjectField);

        inputPanel.add(new JLabel("Task Name:"));
        taskNameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        inputPanel.add(taskNameField);

        inputPanel.add(new JLabel("Deadline (dd-MM-yyyy):"));
        deadlineField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        inputPanel.add(deadlineField);

        inputPanel.add(new JLabel("Priority:"));
        priorityCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        inputPanel.add(priorityCombo);

        JButton addButton = createStyledButton("Add Task", new Color(0, 123, 255));
        addButton.setToolTipText("Click to add a new task");
        inputPanel.add(addButton);

        panel.add(inputPanel, BorderLayout.NORTH);

        // Customized list cell renderer with alternating colors
        taskList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                                                          int index, boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Task) {
                    Task task = (Task) value;
                    if (task.isCompleted()) {
                        label.setForeground(new Color(0, 128, 0));
                        label.setFont(label.getFont().deriveFont(Font.BOLD | Font.ITALIC));
                    } else {
                        label.setForeground(Color.DARK_GRAY);
                        label.setFont(label.getFont().deriveFont(Font.PLAIN));
                    }
                    if (index % 2 == 0) {
                        label.setBackground(isSelected ? new Color(173, 216, 230) : new Color(224, 238, 255));
                    } else {
                        label.setBackground(isSelected ? new Color(135, 206, 250) : Color.WHITE);
                    }
                }
                return label;
            }
        });
        taskList.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBorder(new TitledBorder(
            new LineBorder(new Color(0, 123, 255), 2, true),
            "Your Tasks",
            TitledBorder.LEADING,
            TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 16),
            new Color(0, 70, 160)
        ));
        panel.add(scrollPane, BorderLayout.CENTER);

        // Bottom panel with buttons and status label
        JPanel bottomPanel = new JPanel(new BorderLayout(15, 10));
        bottomPanel.setOpaque(false);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        btnPanel.setOpaque(false);

        JButton removeBtn = createStyledButton("Remove Selected", new Color(220, 53, 69));
        removeBtn.setToolTipText("Remove selected task");
        JButton markDoneBtn = createStyledButton("Mark Selected Done", new Color(40, 167, 69));
        markDoneBtn.setToolTipText("Mark selected task as done");

        btnPanel.add(removeBtn);
        btnPanel.add(markDoneBtn);

        bottomPanel.add(btnPanel, BorderLayout.WEST);

        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        statusLabel.setForeground(new Color(25, 25, 112));
        statusLabel.setBorder(new EmptyBorder(8, 12, 8, 12));
        statusLabel.setOpaque(true);
        statusLabel.setBackground(new Color(224, 238, 255));
        bottomPanel.add(statusLabel, BorderLayout.EAST);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        // Button actions
        addButton.addActionListener(e -> {
            addTask();
            playSound("add");
            flashTaskList();
        });

        removeBtn.addActionListener(e -> {
            removeSelectedTask();
            playSound("remove");
        });

        markDoneBtn.addActionListener(e -> {
            markTaskDone();
            playSound("done");
        });

        // Keyboard control: pressing Enter in input fields triggers addTask
        ActionListener enterListener = e -> {
            addTask();
            playSound("add");
            flashTaskList();
        };
        taskNameField.addActionListener(enterListener);
        deadlineField.addActionListener(enterListener);
        subjectField.addActionListener(enterListener);

        // Keyboard shortcuts: Delete = remove, Ctrl+D = mark done
        taskList.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_DELETE) {
                    removeSelectedTask();
                    playSound("remove");
                }
                if (e.getKeyCode() == KeyEvent.VK_D && e.isControlDown()) {
                    markTaskDone();
                    playSound("done");
                }
            }
        });
    }

    // Helper: Styled button factory method
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void flashTaskList() {
        Color original = taskList.getBackground();
        Timer timer = new Timer(100, null);
        timer.addActionListener(new ActionListener() {
            int count = 0;
            boolean toggle = false;

            public void actionPerformed(ActionEvent e) {
                if (count >= 6) {
                    taskList.setBackground(original);
                    timer.stop();
                } else {
                    taskList.setBackground(toggle ? new Color(200, 255, 200) : original);
                    toggle = !toggle;
                    count++;
                }
            }
        });
        timer.start();
    }

    private void playSound(String action) {
        Toolkit.getDefaultToolkit().beep();
    }

    private void addTask() {
        String name = taskNameField.getText().trim();
        String dateStr = deadlineField.getText().trim();
        String priority = (String) priorityCombo.getSelectedItem();
        String subject = subjectField.getText().trim();
        
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Task name cannot be empty!", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            Date deadline = sdf.parse(dateStr);
            
            Task newTask = new Task(name, deadline, priority, subject);
            taskListModel.addElement(newTask);
            
            taskNameField.setText("");
            deadlineField.setText("");
            subjectField.setText("");
            
            updateStatus();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Invalid date format! Use dd-mm-yyyy.", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void removeSelectedTask() {
        int selectedIndex = taskList.getSelectedIndex();
        if (selectedIndex != -1) {
            taskListModel.remove(selectedIndex);
            updateStatus();
        } else {
            JOptionPane.showMessageDialog(this, 
                "No task selected!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void markTaskDone() {
        int selectedIndex = taskList.getSelectedIndex();
        if (selectedIndex != -1) {
            Task task = taskListModel.get(selectedIndex);
            task.setCompleted(true);
            taskList.repaint();
            updateStatus();
        } else {
            JOptionPane.showMessageDialog(this, 
                "No task selected!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStatus() {
        int total = taskListModel.getSize();
        long completed = 0;
        
        for (int i = 0; i < total; i++) {
            if (taskListModel.get(i).isCompleted()) {
                completed++;
            }
        }
        
        statusLabel.setText(String.format("Tasks: %d | Completed: %d", total, completed));
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SimpleToDoList app = new SimpleToDoList();
            app.setVisible(true);
        });
    }
}