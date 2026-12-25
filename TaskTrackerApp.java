import javax.swing.*;
import java.awt.*;

public class TaskTrackerApp extends JFrame {
    private final TaskManager manager;
    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> taskList = new JList<>(listModel);
    private final JTextField titleField = new JTextField();

    public TaskTrackerApp() {
        manager = new TaskManager("tasks.txt");

        setTitle("Task Tracker");
        setSize(420, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        // Top: Input + Add button
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        JButton addButton = new JButton("Add Task");
        topPanel.add(titleField, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Center: Task list
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        add(scrollPane, BorderLayout.CENTER);

        // Bottom: Complete button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton completeButton = new JButton("Mark Completed");
        bottomPanel.add(completeButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // Button Actions
        addButton.addActionListener(e -> {
            String title = titleField.getText().trim();
            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title cannot be empty.");
                return;
            }
            manager.addTask(title);
            titleField.setText("");
            refreshTasks();
        });

        completeButton.addActionListener(e -> {
            String selected = taskList.getSelectedValue();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Select a task first.");
                return;
            }
            try {
                // Assumes Task.toString() starts with ID like "1. [ ] Buy milk" or "1 | ..."
                int id = Integer.parseInt(selected.trim().split("[^0-9]")[0]);
                manager.completeTask(id);
                refreshTasks();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Could not read task ID.");
            }
        });

        refreshTasks();
    }

    private void refreshTasks() {
        listModel.clear();
        for (Task task : manager.getTasks()) {
            listModel.addElement(task.toString());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TaskTrackerApp().setVisible(true));
    }
}