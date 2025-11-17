package com.biblio.ui;

import com.biblio.model.Emprunt;
import com.biblio.service.BibliothequeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ListeEmpruntsPanel extends JPanel {

    private BibliothequeService service = new BibliothequeService();
    private JTable table;

    public ListeEmpruntsPanel() {
        setLayout(new BorderLayout());

        String[] colonnes = {"ID", "Livre ID", "Emprunteur", "Date emprunt", "Retour prévu", "Retour effectif"};
        DefaultTableModel model = new DefaultTableModel(colonnes, 0);

        for (Emprunt e : service.getEmprunts()) {
            model.addRow(new Object[]{
                    e.getId(),
                    e.getLivreId(),
                    e.getEmprunteur(),
                    e.getDateEmprunt(),
                    e.getDateRetourPrevue(),
                    e.getDateRetourEffective() != null ? e.getDateRetourEffective() : "-"
            });
        }

        table = new JTable(model);

        JButton retourBtn = new JButton("Retour du livre");
        retourBtn.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                        "Veuillez sélectionner un emprunt.",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Object dateRetourEff = table.getValueAt(row, 5);
            if (dateRetourEff != null && !"-".equals(dateRetourEff.toString())) {
                JOptionPane.showMessageDialog(this,
                        "Ce livre a déjà été retourné.",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            int idEmprunt = (int) table.getValueAt(row, 0);
            service.retourEmprunt(idEmprunt);

            JOptionPane.showMessageDialog(this, "Retour enregistré !");
        });


        add(new JScrollPane(table), BorderLayout.CENTER);
        add(retourBtn, BorderLayout.SOUTH);
    }
}
