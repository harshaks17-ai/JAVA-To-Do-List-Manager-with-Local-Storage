package ui;

import model.TaskStatus;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class TaskTableRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column) {

        Component component = super.getTableCellRendererComponent(
                table,
                value,
                isSelected,
                hasFocus,
                row,
                column
        );

        component.setFont(Theme.NORMAL_FONT);

        if (!isSelected) {
            component.setBackground(Color.WHITE);
            component.setForeground(Theme.TEXT);
        }

        Object status = table.getValueAt(row, 3);

        if ("COMPLETED".equals(status.toString())) {

            if (!isSelected) {
                component.setBackground(new Color(220, 255, 220));
            }

        }

        Object priority = table.getValueAt(row, 2);

        if ("CRITICAL".equals(priority.toString())) {

            component.setForeground(Color.RED);

        }

        if (column == 0 ||
                column == 2 ||
                column == 3 ||
                column == 4 ||
                column == 5) {

            setHorizontalAlignment(SwingConstants.CENTER);

        } else {

            setHorizontalAlignment(SwingConstants.LEFT);

        }

        return component;

    }

}