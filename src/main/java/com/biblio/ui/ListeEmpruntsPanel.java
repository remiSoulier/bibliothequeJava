package com.biblio.ui;

import com.biblio.model.Client;
import com.biblio.model.Emprunt;
import com.biblio.model.Livre;
import com.biblio.service.BibliothequeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ListeEmpruntsPanel extends JPanel {

    private BibliothequeService service = new BibliothequeService();
    private JTable table;

    public ListeEmpruntsPanel() {
        setLayout(new BorderLayout());

        // --------- Colonnes (ID emprunt caché + affichage) ---------
        String[] colonnes = {
                "ID",          // ID emprunt (caché)
                "Livre",
                "Client",
                "Date emprunt",
                "Retour prévu",
                "Retour effectif"
        };

        DefaultTableModel model = new DefaultTableModel(colonnes, 0);
        table = new JTable(model);
        table.setDefaultRenderer(Object.class, new RetardRenderer());


        List<Livre> livres = service.getLivres();
        List<Client> clients = service.getClients();

        // --------- Remplir la table ---------
        for (Emprunt e : service.getEmprunts()) {

            Livre livre = livres.stream()
                    .filter(l -> l.getId() == e.getLivreId())
                    .findFirst().orElse(null);
            String titreLivre = (livre != null)
                    ? livre.getTitre()
                    : "Livre #" + e.getLivreId();

            Client client = clients.stream()
                    .filter(c -> c.getId() == e.getClientId())
                    .findFirst().orElse(null);
            String nomClient = (client != null)
                    ? client.getNom() + " " + client.getPrenom()
                    : "Client #" + e.getClientId();

            model.addRow(new Object[]{
                    e.getId(),                                   // ID caché
                    titreLivre,
                    nomClient,
                    e.getDateEmprunt(),
                    e.getDateRetourPrevue(),
                    e.getDateRetourEffective() != null ?
                            e.getDateRetourEffective() : "En cours"
            });
        }

        // --------- Masquer la colonne ID ---------
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);
        table.getColumnModel().getColumn(0).setPreferredWidth(0);

        // --------- BOUTON RETOUR ---------
        JButton retourBtn = new JButton("Enregistrer le retour");

        retourBtn.addActionListener(ev -> {

            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Sélectionnez un emprunt.");
                return;
            }

            Object retour = table.getValueAt(row, 5);
            if (!"En cours".equals(retour.toString())) {
                JOptionPane.showMessageDialog(this, "Ce livre est déjà retourné.");
                return;
            }

            // --------- Récupération de l’ID caché ---------
            int idEmprunt = (int) table.getValueAt(row, 0);

            // --------- Enregistrer le retour ---------
            service.retourEmprunt(idEmprunt);

            // --------- Mise à jour ligne ---------
            table.setValueAt(java.time.LocalDate.now(), row, 5);

            JOptionPane.showMessageDialog(this, "Retour enregistré !");
        });

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(retourBtn, BorderLayout.SOUTH);
    }
}
