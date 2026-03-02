package com.biblio.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.time.LocalDate;

public class RetardRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus,
                                                   int row, int column) {

        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        try {
            // On cherche la colonne "Retour prévu"
            Object retourPrevu = table.getValueAt(row, findColumn(table, "Retour prévu"));
            Object retourEff = table.getValueAt(row, findColumn(table, "Retour effectif"));

            boolean estRendu = retourEff != null && !retourEff.toString().equals("En cours");

            if (!estRendu) {
                LocalDate prev = LocalDate.parse(retourPrevu.toString());
                LocalDate now = LocalDate.now();

                if (prev.isBefore(now)) {
                    // retard → rouge clair
                    c.setBackground(new Color(255, 160, 160));
                } else {
                    c.setBackground(Color.WHITE);
                }

                if (isSelected) {
                    c.setBackground(new Color(255, 190, 190));
                }
            } else {
                c.setBackground(Color.WHITE);
            }

        } catch (Exception e) {
            c.setBackground(Color.WHITE);
        }

        return c;
    }

    private int findColumn(JTable t, String name) {
        for (int i = 0; i < t.getColumnCount(); i++) {
            if (t.getColumnName(i).equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }
}
