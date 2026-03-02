package com.biblio.ui;

import com.biblio.model.Client;
import com.biblio.service.BibliothequeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ListeClientsPanel extends JPanel {

    private BibliothequeService service = new BibliothequeService();
    private JTable table;

    public ListeClientsPanel() {
        setLayout(new BorderLayout());

        String[] colonnes = {"ID", "Nom", "Prénom", "Bloqué"};
        DefaultTableModel model = new DefaultTableModel(colonnes, 0);

        for (Client c : service.getClients()) {
            model.addRow(new Object[]{
                    c.getId(),
                    c.getNom(),
                    c.getPrenom(),
                    c.isBloque() ? "Oui" : "Non"
            });
        }

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton bloquerBtn = new JButton("Bloquer le client");
        bloquerBtn.addActionListener(e -> {

            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Sélectionnez un client.");
                return;
            }

            int id = (int) table.getValueAt(row, 0);
            service.bloquerClient(id);

            table.setValueAt("Oui", row, 3);
            JOptionPane.showMessageDialog(this, "Client bloqué !");
        });

        add(bloquerBtn, BorderLayout.SOUTH);
    }
}
