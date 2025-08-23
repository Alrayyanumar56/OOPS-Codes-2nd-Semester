import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import javax.sound.sampled.*;
import java.awt.event.*;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.io.*;

class Task{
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

    @Override // overridden from java.lang.Object
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        return String.format("%s (Due: %s, Priority: %s) - %s",
            name,                   // 1st %s → task name
            sdf.format(deadline),   // 2nd %s → formatted date
            priority,               // 3rd %s → priority level
            completed ? "Done" : "Pending"); // 4th %s → status
    }
}
public class SimpleToDoList extends JFrame {
    private DefaultListModel<Task> taskListModel = new DefaultListModel<>();
    private JList<Task> taskList = new JList<>(taskListModel);
    //DefaultListModel holds the tasks, JList displays them
    //taskListModel.addElement(new Task("Math homework", ...));
    
    public SimpleToDoList() {
        super("Task To-Do List");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        

      
        // Main panel with border layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        add(mainPanel);
        
        // Task list in center
        taskList.setFont(new Font("Arial", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(taskList);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Input panel at top
        JPanel inputPanel = new JPanel();
        mainPanel.add(inputPanel, BorderLayout.NORTH);
        setupInputPanel(inputPanel);
        mainPanel.add(createButtonPanel(), BorderLayout.SOUTH);
        
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(createButtonPanel(), BorderLayout.CENTER);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);


        
        taskList.setCellRenderer(new DefaultListCellRenderer()//customize how items appear in my list but we started with default 
        {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, 
                    int index, boolean isSelected, boolean cellHasFocus) {
            	// 1. Get the default label (basic appearance)
                JLabel label = (JLabel) super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus);
             // 2. Check if this is really a Task object
                if (value instanceof Task) {
                    Task task = (Task) value;
                 // 3. Customize appearance based on completion status
                    if (task.isCompleted()) {
                        label.setForeground(Color.GRAY);
                        label.setFont(label.getFont().deriveFont(Font.ITALIC));
                    } else {
                        label.setForeground(Color.BLACK);
                    }
                }
             // 4. Return the customized label
                return label;
            }
        });
        

    }
    JTextField taskNameField = new JTextField(20);
    JTextField deadlineField = new JTextField(10);
    JComboBox<String> priorityCombo = new JComboBox<>(new String[]{"High", "Medium", "Low"});
    JTextField subjectField = new JTextField(15);
    JButton addButton = new JButton("Add Task");
    
    private void setupInputPanel(JPanel inputPanel) {
        inputPanel.add(new JLabel("Subject:"));
        inputPanel.add(subjectField);
        
        inputPanel.add(new JLabel("Task:"));
        inputPanel.add(taskNameField);
        
        inputPanel.add(new JLabel("Deadline (dd-mm-yyyy):"));
        inputPanel.add(deadlineField);
        
        inputPanel.add(new JLabel("Priority:"));
        inputPanel.add(priorityCombo);
        
        inputPanel.add(addButton);
        
        // Add action listener for the button
        addButton.addActionListener(e -> addTask());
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
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");//Setting Up Date Formatting
            Date deadline = sdf.parse(dateStr);//Converting the Text Date
            
            Task newTask = new Task(name, deadline, priority, subject);//Creating and Adding the Task
            taskListModel.addElement(newTask);
            
            // Clear input fields
            taskNameField.setText("");
            deadlineField.setText("");
            subjectField.setText("");
            
        } catch (Exception ex)// Error Handling
        {
            JOptionPane.showMessageDialog(this, 
                "Invalid date format! Use dd-mm-yyyy.", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private JButton removeButton = new JButton("Remove");
    private JButton doneButton = new JButton("Mark Done");

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        
        removeButton.addActionListener(e -> removeSelectedTask());
        doneButton.addActionListener(e -> markTaskDone());
        
        panel.add(removeButton);
        panel.add(doneButton);
        
        return panel;
    }
    
    private void removeSelectedTask() {
        int selectedIndex = taskList.getSelectedIndex();
        if (selectedIndex != -1) {
            taskListModel.remove(selectedIndex);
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
            taskList.repaint(); // Refresh the display
        } else {
            JOptionPane.showMessageDialog(this, 
                "No task selected!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JLabel statusLabel = new JLabel("Tasks: 0");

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
        SwingUtilities.invokeLater(() -> //This ensures your GUI updates smoothly and never freezes!
        {
            SimpleToDoList app = new SimpleToDoList();
            app.setVisible(true);
        });
    }
}
