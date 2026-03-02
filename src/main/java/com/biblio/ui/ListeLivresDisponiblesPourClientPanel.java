package com.biblio.ui;

import com.biblio.model.Client;
import com.biblio.model.Emprunt;
import com.biblio.model.Livre;
import com.biblio.service.BibliothequeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.Date;
import java.util.Calendar;

public class ListeLivresDisponiblesPourClientPanel extends JPanel {

    private BibliothequeService service = new BibliothequeService();
    private JTable table;
    private DefaultTableModel model;

    public ListeLivresDisponiblesPourClientPanel() {

        setLayout(new BorderLayout());

        // ---------------------- CHOIX CLIENT -------------------------
        JComboBox<Client> clients = new JComboBox<>();
        for (Client c : service.getClients()) {
            clients.addItem(c);
        }
        add(clients, BorderLayout.NORTH);

        // ---------------------- TABLE LIVRES DISPONIBLES -------------
        String[] colonnes = {"ID Livre", "Titre", "Auteur", "ISBN", "Année"};
        model = new DefaultTableModel(colonnes, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ---------------------- BOUTON EMPRUNT -----------------------
        JButton btnEmprunt = new JButton("Emprunter le livre sélectionné");
        add(btnEmprunt, BorderLayout.SOUTH);

        // ---------------------- AFFICHAGE DES LIVRES -----------------
        clients.addActionListener(e -> refreshTable((Client) clients.getSelectedItem()));

        // ---------------------- LOGIQUE EMPRUNT -----------------------
        btnEmprunt.addActionListener(e -> {

            Client client = (Client) clients.getSelectedItem();
            if (client == null) {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner un client.");
                return;
            }

            if (client.isBloque()) {
                JOptionPane.showMessageDialog(this,
                        "Ce client est bloqué et ne peut pas emprunter.",
                        "Client bloqué", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Sélectionnez un livre dans la liste.");
                return;
            }

            int idLivre = (int) table.getValueAt(row, 0);

            // --------- DATE RETOUR PAR DEFAUT = +1 mois ---------
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.MONTH, 1);
            LocalDate dateRetour = cal.toInstant()
                    .atZone(java.time.ZoneId.systemDefault())
                    .toLocalDate();

            // --------- CREATION EMPRUNT ---------
            Emprunt emp = new Emprunt(
                    0,
                    idLivre,
                    client.getId(),
                    LocalDate.now(),
                    dateRetour,
                    null
            );

            service.ajouterEmprunt(emp);

            JOptionPane.showMessageDialog(this, "Emprunt enregistré pour : "
                    + client.getNom() + " " + client.getPrenom());

            refreshTable(client);
        });
    }

    // ============================================================
    //       Recharge la table des livres disponibles
    // ============================================================
    private void refreshTable(Client client) {
        model.setRowCount(0);

        if (client == null) return;

        for (Livre l : service.getLivres()) {
            if (l.isDisponible()) {
                model.addRow(new Object[]{
                        l.getId(),
                        l.getTitre(),
                        l.getAuteur(),
                        l.getIsbn(),
                        l.getAnnee()
                });
            }
        }

        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Aucun livre disponible pour le moment.",
                    "Information",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
