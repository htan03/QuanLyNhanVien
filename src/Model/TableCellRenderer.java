/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author ADMIN
 */
public class TableCellRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Color color;

                if ("1".equals(value.toString())) {
                    color = Color.GREEN;
                } else if ("2".equals(value.toString())) {
                    color = Color.LIGHT_GRAY;
                } else if ("0".equals(value.toString())) {
                    color = Color.RED;
                } else {
                    color = Color.BLACK; // fallback
                }

                int diameter = 12;
                int x = (getWidth() - diameter) / 2;
                int y = (getHeight() - diameter) / 2;

                g.setColor(color);
                g.fillOval(x, y, diameter, diameter);
            }
        };

        panel.setOpaque(true);
        if (isSelected) {
            panel.setBackground(table.getSelectionBackground());
        } else {
            panel.setBackground(table.getBackground());
        }

        return panel;
    }
}
