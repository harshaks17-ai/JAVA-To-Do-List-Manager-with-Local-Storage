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

public class EditTaskDialog extends JDialog {

    private JTextField titleField;
    private JTextArea descriptionArea;
    private JComboBox<TaskPriority> priorityBox;
    private JComboBox<TaskCategory> categoryBox;
    private JTextField dueDateField;

    private JButton updateButton;
    private JButton cancelButton;

    private final TaskService taskService;
    private final Task task;

    private boolean updated = false;

    public EditTaskDialog(JFrame parent,
                          TaskService taskService,
                          Task task) {

        super(parent,"Edit Task",true);

        this.taskService = taskService;

        this.task = task;

        initializeUI();

        loadTask();

    }

    public boolean isUpdated(){

        return updated;

    }

    private void initializeUI(){

        setSize(500,500);

        setLocationRelativeTo(getParent());

        setResizable(false);

        JPanel main =
                new JPanel(new BorderLayout());

        main.setBorder(
                new EmptyBorder(20,20,20,20));

        main.setBackground(Theme.BACKGROUND);

        main.add(createForm(),
                BorderLayout.CENTER);

        main.add(createButtons(),
                BorderLayout.SOUTH);

        add(main);

    }

    private JPanel createForm(){

        JPanel panel =
                new JPanel(new GridBagLayout());

        panel.setBackground(Theme.BACKGROUND);

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(8,8,8,8);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.gridx=0;
        gbc.gridy=0;

        panel.add(new JLabel("Title"),gbc);

        gbc.gridx=1;

        titleField=new JTextField();

        panel.add(titleField,gbc);

        gbc.gridx=0;
        gbc.gridy++;

        panel.add(new JLabel("Description"),gbc);

        gbc.gridx=1;

        descriptionArea=
                new JTextArea(4,20);

        JScrollPane scroll=
                new JScrollPane(descriptionArea);

        panel.add(scroll,gbc);

        gbc.gridx=0;
        gbc.gridy++;

        panel.add(new JLabel("Priority"),gbc);

        gbc.gridx=1;

        priorityBox=
                new JComboBox<>(TaskPriority.values());

        panel.add(priorityBox,gbc);

        gbc.gridx=0;
        gbc.gridy++;

        panel.add(new JLabel("Category"),gbc);

        gbc.gridx=1;

        categoryBox=
                new JComboBox<>(TaskCategory.values());

        panel.add(categoryBox,gbc);

        gbc.gridx=0;
        gbc.gridy++;

        panel.add(new JLabel("Due Date"),gbc);

        gbc.gridx=1;

        dueDateField=new JTextField();

        panel.add(dueDateField,gbc);

        return panel;

    }

    private JPanel createButtons(){

        JPanel panel=
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT));

        panel.setBackground(Theme.BACKGROUND);

        updateButton=
                new JButton("Update");

        cancelButton=
                new JButton("Cancel");

        updateButton.setBackground(
                Theme.PRIMARY);

        updateButton.setForeground(
                Color.WHITE);

        cancelButton.setBackground(
                Theme.DANGER);

        cancelButton.setForeground(
                Color.WHITE);

        panel.add(updateButton);

        panel.add(cancelButton);

        updateButton.addActionListener(
                e->updateTask());

        cancelButton.addActionListener(
                e->dispose());

        return panel;

    }

    private void loadTask(){

        titleField.setText(task.getTitle());

        descriptionArea.setText(
                task.getDescription());

        priorityBox.setSelectedItem(
                task.getPriority());

        categoryBox.setSelectedItem(
                task.getCategory());

        dueDateField.setText(
                task.getDueDate().toString());

    }

    private void updateTask(){

        try{

            String title=
                    titleField.getText().trim();

            if(!InputValidator.isValidTitle(title)){

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Title");

                return;

            }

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

            taskService.updateTask(task);

            updated=true;

            dispose();

        }

        catch(Exception ex){

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Date");

        }

    }

}