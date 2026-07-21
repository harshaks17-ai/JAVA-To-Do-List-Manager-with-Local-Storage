package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardCard extends JPanel {

    private JLabel titleLabel;
    private JLabel valueLabel;

    public DashboardCard(String title, Color color) {

        setLayout(new BorderLayout());

        setBackground(color);

        setBorder(new EmptyBorder(15,15,15,15));

        titleLabel = new JLabel(title);

        titleLabel.setForeground(Color.WHITE);

        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        valueLabel = new JLabel("0");

        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);

        valueLabel.setForeground(Color.WHITE);

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));

        add(titleLabel, BorderLayout.NORTH);

        add(valueLabel, BorderLayout.CENTER);

    }

    public void setValue(int value) {

        valueLabel.setText(String.valueOf(value));

    }

}