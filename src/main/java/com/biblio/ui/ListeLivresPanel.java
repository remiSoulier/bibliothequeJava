package com.biblio.ui;

import com.biblio.model.Livre;
import com.biblio.service.BibliothequeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ListeLivresPanel extends JPanel {

    private BibliothequeService service = new BibliothequeService();
    private JTable table;
    private DefaultTableModel model;

    public ListeLivresPanel() {
        setLayout(new BorderLayout());

        String[] colonnes = {"ID", "Titre", "Auteur", "ISBN", "Année", "Disponible"};
        model = new DefaultTableModel(colonnes, 0);
        table = new JTable(model);

        chargerLivres();

        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        // --------- BOUTON SUPPRESSION ---------
        JButton btnSupprimer = new JButton("Supprimer le livre");
        btnSupprimer.addActionListener(e -> supprimerLivre());

        add(btnSupprimer, BorderLayout.SOUTH);
    }

    // ===================================================================
    //   Chargement des livres dans le tableau
    // ===================================================================
    private void chargerLivres() {
        model.setRowCount(0);

        List<Livre> livres = service.getLivres();
        for (Livre l : livres) {
            model.addRow(new Object[]{
                    l.getId(),
                    l.getTitre(),
                    l.getAuteur(),
                    l.getIsbn(),
                    l.getAnnee(),
                    l.isDisponible() ? "Oui" : "Non"
            });
        }
    }

    // ===================================================================
    //   Suppression d’un livre
    // ===================================================================
    private void supprimerLivre() {

        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Sélectionnez un livre dans la liste.",
                    "Aucun livre sélectionné",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idLivre = (int) table.getValueAt(row, 0);
        String titre = (String) table.getValueAt(row, 1);
        String dispo = (String) table.getValueAt(row, 5);

        // Impossible de supprimer un livre emprunté
        if ("Non".equals(dispo)) {
            JOptionPane.showMessageDialog(this,
                    "Impossible de supprimer ce livre : il est actuellement emprunté.",
                    "Livre indisponible",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Voulez-vous vraiment supprimer le livre :\n\n" + titre + " ?",
                "Confirmation de suppression",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // Suppression via service
        boolean ok = service.supprimerLivre(idLivre);

        if (!ok) {
            JOptionPane.showMessageDialog(this,
                    "Ce livre est utilisé dans un emprunt et ne peut pas être supprimé.",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Rafraîchissement
        chargerLivres();

        JOptionPane.showMessageDialog(this,
                "Le livre a été supprimé avec succès.",
                "Suppression réussie",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
