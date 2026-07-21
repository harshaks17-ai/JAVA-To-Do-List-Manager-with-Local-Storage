package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.TableRowSorter;
import model.Task;
import model.TaskCategory;
import service.TaskService;

public class MainFrame extends JFrame {

    // ==========================
    // SERVICE
    // ==========================

    private final TaskService taskService;

    // ==========================
    // TABLE
    // ==========================

    private JTable taskTable;
    private TaskTableModel tableModel;
    private TableRowSorter<TaskTableModel> sorter;

    // ==========================
    // SEARCH
    // ==========================

    private JTextField searchField;
    private JComboBox<String> categoryFilter;

    // ==========================
    // DASHBOARD
    // ==========================

    private DashboardCard totalCard;
    private DashboardCard pendingCard;
    private DashboardCard completedCard;
    private DashboardCard overdueCard;

    // ==========================
    // BUTTONS
    // ==========================

    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton completeButton;
    private JButton refreshButton;
    private JButton exitButton;

    // ==========================
    // STATUS BAR
    // ==========================

    private JLabel statusLabel;

    // ==========================
    // CONSTRUCTOR
    // ==========================

    public MainFrame() {

        taskService = new TaskService();

        initializeUI();

        registerEvents();

        tableModel.fireTableDataChanged();

        refreshDashboard();

    }

    // ==========================
    // UI INITIALIZATION
    // ==========================

    private void initializeUI() {

        setTitle("TaskFlow - To Do List Manager");

        setSize(1250,750);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout(15,15));

        getContentPane().setBackground(Theme.BACKGROUND);

        ((JComponent)getContentPane())
                .setBorder(new EmptyBorder(15,15,15,15));

        add(createTopPanel(),BorderLayout.NORTH);

        add(createCenterPanel(),BorderLayout.CENTER);

        add(createBottomPanel(),BorderLayout.SOUTH);

    }

    // ==========================
    // TOP PANEL
    // ==========================

    private JPanel createTopPanel() {

        JPanel panel = new JPanel(new BorderLayout(15,15));

        panel.setBackground(Theme.BACKGROUND);

        panel.add(createHeader(),BorderLayout.NORTH);

        panel.add(createSearchPanel(),BorderLayout.CENTER);

        panel.add(createDashboardPanel(),BorderLayout.SOUTH);

        return panel;

    }
        // ==========================
    // HEADER
    // ==========================

    private JPanel createHeader() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(Theme.PANEL);

        panel.setBorder(new EmptyBorder(15,20,15,20));

        JLabel title = new JLabel("TASKFLOW");

        title.setFont(new Font("Segoe UI", Font.BOLD,30));

        title.setForeground(Theme.TEXT);

        JLabel subtitle =
                new JLabel("Professional To-Do List Manager");

        subtitle.setFont(new Font("Segoe UI",Font.PLAIN,14));

        subtitle.setForeground(Theme.SUBTEXT);

        JPanel textPanel = new JPanel();

        textPanel.setBackground(Theme.PANEL);

        textPanel.setLayout(new BoxLayout(textPanel,
                BoxLayout.Y_AXIS));

        textPanel.add(title);

        textPanel.add(subtitle);

        panel.add(textPanel,BorderLayout.WEST);

        return panel;

    }

    // ==========================
    // SEARCH PANEL
    // ==========================

    private JPanel createSearchPanel() {

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        panel.setBackground(Theme.BACKGROUND);

        JLabel searchLabel = new JLabel("Search");

        searchLabel.setFont(Theme.NORMAL_FONT);

        searchField = new JTextField(25);

        searchField.setFont(Theme.NORMAL_FONT);

        JLabel filterLabel = new JLabel("Category");

        filterLabel.setFont(Theme.NORMAL_FONT);

        categoryFilter = new JComboBox<>();

        categoryFilter.addItem("All");

        for(TaskCategory category : TaskCategory.values()){

            categoryFilter.addItem(category.name());

        }

        categoryFilter.setFont(Theme.NORMAL_FONT);

        panel.add(searchLabel);

        panel.add(searchField);

        panel.add(Box.createHorizontalStrut(20));

        panel.add(filterLabel);

        panel.add(categoryFilter);

        return panel;

    }

    // ==========================
    // DASHBOARD
    // ==========================

    private JPanel createDashboardPanel(){

        JPanel panel =
                new JPanel(new GridLayout(1,4,20,20));

        panel.setBackground(Theme.BACKGROUND);

        totalCard =
                new DashboardCard("Total Tasks",
                        Theme.PRIMARY);

        pendingCard =
                new DashboardCard("Pending",
                        Theme.WARNING);

        completedCard =
                new DashboardCard("Completed",
                        Theme.SUCCESS);

        overdueCard =
                new DashboardCard("Overdue",
                        Theme.DANGER);

        panel.add(totalCard);

        panel.add(pendingCard);

        panel.add(completedCard);

        panel.add(overdueCard);

        return panel;

    }
        // ==========================
    // CENTER PANEL
    // ==========================

    private JPanel createCenterPanel() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(Theme.BACKGROUND);

        tableModel = new TaskTableModel(taskService.getAllTasks());

        taskTable = new JTable(tableModel);

        sorter = new TableRowSorter<>(tableModel);

        taskTable.setRowSorter(sorter);

        taskTable.setDefaultRenderer(Object.class,
                new TaskTableRenderer());

        taskTable.setRowHeight(32);

        taskTable.setFont(Theme.NORMAL_FONT);

        taskTable.getTableHeader().setFont(Theme.HEADER_FONT);

        taskTable.getTableHeader().setBackground(Theme.TABLE_HEADER);

        taskTable.setGridColor(new Color(220,220,220));

        taskTable.setSelectionBackground(Theme.TABLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(taskTable);

        scrollPane.setBorder(BorderFactory.createLineBorder(
                new Color(210,210,210)));

        panel.add(scrollPane,BorderLayout.CENTER);

        return panel;

    }

    // ==========================
    // BOTTOM PANEL
    // ==========================

    private JPanel createBottomPanel() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(Theme.PANEL);

        panel.setBorder(new EmptyBorder(10,0,0,0));

        JPanel toolbar = new JPanel(
                new FlowLayout(FlowLayout.CENTER,15,10));

        toolbar.setBackground(Theme.PANEL);

        addButton =
                createButton("Add Task",Theme.PRIMARY);

        editButton =
                createButton("Edit",Theme.WARNING);

        deleteButton =
                createButton("Delete",Theme.DANGER);

        completeButton =
                createButton("Complete",Theme.SUCCESS);

        refreshButton =
                createButton("Refresh",Theme.PRIMARY);

        exitButton =
                createButton("Exit",Color.DARK_GRAY);

        toolbar.add(addButton);
        toolbar.add(editButton);
        toolbar.add(deleteButton);
        toolbar.add(completeButton);
        toolbar.add(refreshButton);
        toolbar.add(exitButton);

        statusLabel = new JLabel("Ready");

        statusLabel.setBorder(
                new EmptyBorder(5,10,5,10));

        statusLabel.setFont(Theme.NORMAL_FONT);

        panel.add(toolbar,BorderLayout.CENTER);

        panel.add(statusLabel,BorderLayout.SOUTH);

        return panel;

    }

    // ==========================
    // BUTTON CREATOR
    // ==========================

    private JButton createButton(String text, Color color) {

    JButton button = new JButton(text);

    button.setBackground(color);

    button.setForeground(Color.WHITE);

    button.setFont(Theme.BUTTON_FONT);

    button.setFocusPainted(false);

    button.setPreferredSize(new Dimension(140,42));

    return button;

}
            // ==========================
    // REGISTER EVENTS
    // ==========================

    private void registerEvents() {

        exitButton.addActionListener(e -> System.exit(0));

        refreshButton.addActionListener(e -> {

            tableModel.fireTableDataChanged();

            refreshDashboard();

            statusLabel.setText("Task list refreshed.");

        });

        addButton.addActionListener(e -> {

            AddTaskDialog dialog =
                    new AddTaskDialog(this, taskService);

            dialog.setVisible(true);

            if(dialog.isTaskAdded()){

                tableModel.fireTableDataChanged();

                refreshDashboard();

                statusLabel.setText("Task added successfully.");

            }

        });
        editButton.addActionListener(e -> {

    int row = taskTable.getSelectedRow();

    if (row == -1) {

        JOptionPane.showMessageDialog(
                this,
                "Select a task first.");

        return;

    }

    row = taskTable.convertRowIndexToModel(row);

    Task task = tableModel.getTask(row);

    EditTaskDialog dialog =
            new EditTaskDialog(this, taskService, task);

    dialog.setVisible(true);

    if (dialog.isUpdated()) {

        tableModel.fireTableDataChanged();

        refreshDashboard();

        statusLabel.setText("Task updated successfully.");

    }

});
deleteButton.addActionListener(e -> {

    int row = taskTable.getSelectedRow();

    if (row == -1) {

        JOptionPane.showMessageDialog(
                this,
                "Please select a task to delete.");

        return;

    }

    row = taskTable.convertRowIndexToModel(row);

    Task task = tableModel.getTask(row);

    int option = JOptionPane.showConfirmDialog(
            this,
            "Delete \"" + task.getTitle() + "\" ?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

    if (option == JOptionPane.YES_OPTION) {

        taskService.deleteTask(task.getTaskId());

        tableModel.fireTableDataChanged();

        refreshDashboard();

        statusLabel.setText("Task deleted successfully.");

    }

});
completeButton.addActionListener(e -> {

    int row = taskTable.getSelectedRow();

    if (row == -1) {

        JOptionPane.showMessageDialog(
                this,
                "Please select a task.");

        return;

    }

    row = taskTable.convertRowIndexToModel(row);

    Task task = tableModel.getTask(row);

    taskService.markTaskCompleted(task.getTaskId());

    tableModel.fireTableDataChanged();

    refreshDashboard();

    statusLabel.setText("Task marked as completed.");

});

        searchField.addActionListener(e -> applyFilters());

        categoryFilter.addActionListener(e -> applyFilters());

    }

    // ==========================
    // FILTERS
    // ==========================

    private void applyFilters() {

        String keyword =
                searchField.getText().trim().toLowerCase();

        String category =
                categoryFilter.getSelectedItem().toString();

        RowFilter<TaskTableModel,Object> filter =
                new RowFilter<>() {

            @Override
            public boolean include(
                    Entry<? extends TaskTableModel,
                    ? extends Object> entry) {

                String title =
                        entry.getStringValue(1).toLowerCase();

                String taskCategory =
                        entry.getStringValue(5);

                boolean matchesSearch =
                        keyword.isEmpty()
                        || title.contains(keyword);

                boolean matchesCategory =
                        category.equals("All")
                        || taskCategory.equals(category);

                return matchesSearch && matchesCategory;

            }

        };

        sorter.setRowFilter(filter);

    }

    // ==========================
    // REFRESH TABLE
    // ==========================

    private void refreshTable() {

        tableModel.fireTableDataChanged();

    }

    // ==========================
    // REFRESH DASHBOARD
    // ==========================

    private void refreshDashboard() {

        totalCard.setValue(
                taskService.getTotalTasks());

        pendingCard.setValue(
                taskService.getPendingCount());

        completedCard.setValue(
                taskService.getCompletedCount());

        overdueCard.setValue(
                taskService.getOverdueCount());

    }

}