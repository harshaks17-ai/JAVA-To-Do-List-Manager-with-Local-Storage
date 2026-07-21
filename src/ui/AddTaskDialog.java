package ui;

import model.Task;
import model.TaskCategory;
import model.TaskPriority;
import service.TaskService;
import utility.InputValidator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;

public class AddTaskDialog extends JDialog {

    private JTextField titleField;
    private JTextArea descriptionArea;
    private JComboBox<TaskPriority> priorityBox;
    private JComboBox<TaskCategory> categoryBox;
    private JTextField dueDateField;

    private JButton saveButton;
    private JButton cancelButton;

    private final TaskService taskService;

    private boolean taskAdded = false;

    public AddTaskDialog(JFrame parent, TaskService taskService) {

        super(parent, "Add Task", true);

        this.taskService = taskService;

        initializeUI();

    }

    public boolean isTaskAdded() {

        return taskAdded;

    }

    private void initializeUI() {

        setSize(500,500);

        setLocationRelativeTo(getParent());

        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout(15,15));

        panel.setBorder(new EmptyBorder(20,20,20,20));

        panel.setBackground(Theme.BACKGROUND);

        panel.add(createForm(), BorderLayout.CENTER);

        panel.add(createButtons(), BorderLayout.SOUTH);

        add(panel);

    }

    private JPanel createForm() {

        JPanel panel = new JPanel(new GridBagLayout());

        panel.setBackground(Theme.BACKGROUND);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8,8,8,8);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;

        panel.add(new JLabel("Title"), gbc);

        gbc.gridx = 1;

        titleField = new JTextField();

        panel.add(titleField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;

        panel.add(new JLabel("Description"), gbc);

        gbc.gridx = 1;

        descriptionArea = new JTextArea(4,20);

        descriptionArea.setLineWrap(true);

        descriptionArea.setWrapStyleWord(true);

        JScrollPane scroll =
                new JScrollPane(descriptionArea);

        panel.add(scroll, gbc);

        gbc.gridx = 0;
        gbc.gridy++;

        panel.add(new JLabel("Priority"), gbc);

        gbc.gridx = 1;

        priorityBox =
                new JComboBox<>(TaskPriority.values());

        panel.add(priorityBox, gbc);

        gbc.gridx = 0;
        gbc.gridy++;

        panel.add(new JLabel("Category"), gbc);

        gbc.gridx = 1;

        categoryBox =
                new JComboBox<>(TaskCategory.values());

        panel.add(categoryBox, gbc);

        gbc.gridx = 0;
        gbc.gridy++;

        panel.add(new JLabel("Due Date"), gbc);

        gbc.gridx = 1;

        dueDateField =
                new JTextField("2026-07-30");

        panel.add(dueDateField, gbc);

        return panel;

    }

    private JPanel createButtons() {

        JPanel panel =
                new JPanel(new FlowLayout(
                        FlowLayout.RIGHT));

        panel.setBackground(Theme.BACKGROUND);

        saveButton = new JButton("Save");

        cancelButton = new JButton("Cancel");

        saveButton.setBackground(Theme.SUCCESS);

        saveButton.setForeground(Color.WHITE);

        cancelButton.setBackground(Theme.DANGER);

        cancelButton.setForeground(Color.WHITE);

        panel.add(saveButton);

        panel.add(cancelButton);

        saveButton.addActionListener(e -> saveTask());

        cancelButton.addActionListener(e -> dispose());

        return panel;

    }

    private void saveTask() {

        try {

            String title = titleField.getText().trim();

            if(!InputValidator.isValidTitle(title)){

                JOptionPane.showMessageDialog(
                        this,
                        "Enter a valid title.");

                return;

            }

            Task task = new Task();

            task.setTitle(title);

            task.setDescription(
                    descriptionArea.getText());

            task.setPriority(
                    (TaskPriority)
                            priorityBox.getSelectedItem());

            task.setCategory(
                    (TaskCategory)
                            categoryBox.getSelectedItem());

            task.setDueDate(
                    LocalDate.parse(
                            dueDateField.getText()));

            taskService.addTask(task);

            taskAdded = true;

            dispose();

        }

        catch (Exception ex){

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Due Date.\n\nUse yyyy-mm-dd",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);

        }

    }

}