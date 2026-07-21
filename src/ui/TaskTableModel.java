package ui;

import model.Task;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class TaskTableModel extends AbstractTableModel {

    private List<Task> taskList;

    private final String[] columns = {
            "ID",
            "Title",
            "Priority",
            "Status",
            "Due Date",
            "Category"
    };

    public TaskTableModel(List<Task> taskList) {
        this.taskList = taskList;
    }

    @Override
    public int getRowCount() {
        return taskList.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {

        Task task = taskList.get(rowIndex);

        switch (columnIndex) {

            case 0:
                return task.getTaskId();

            case 1:
                return task.getTitle();

            case 2:
                return task.getPriority();

            case 3:
                return task.getStatus();

            case 4:
                return task.getDueDate();

            case 5:
                return task.getCategory();

            default:
                return null;
        }

    }

    public Task getTask(int row) {
        return taskList.get(row);
    }

    public void refreshTable() {
        fireTableDataChanged();
    }

}