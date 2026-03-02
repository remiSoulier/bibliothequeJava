package com.biblio.ui;

import com.biblio.model.Client;
import com.biblio.model.Emprunt;
import com.biblio.model.Livre;
import com.biblio.service.BibliothequeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ListeLivresClientPanel extends JPanel {

    private BibliothequeService service = new BibliothequeService();

    public ListeLivresClientPanel() {

        setLayout(new BorderLayout());

        // ------------------- CHOIX CLIENT -------------------
        JComboBox<Client> clients = new JComboBox<>();
        for (Client c : service.getClients()) {
            clients.addItem(c);
        }
        add(clients, BorderLayout.NORTH);

        // ------------------- TABLE (même structure que ListeEmpruntClientPanel) -------------------
        String[] colonnes = {
                "Livre",
                "Date emprunt",
                "Retour prévu",
                "Retour effectif"
        };

        DefaultTableModel model = new DefaultTableModel(colonnes, 0);
        JTable table = new JTable(model);

        // ---- même renderer que ListeEmpruntClientPanel ----
        table.setDefaultRenderer(Object.class, new RetardRenderer());

        add(new JScrollPane(table), BorderLayout.CENTER);

        // ------------------- LOGIQUE DE REMPLISSAGE -------------------
        clients.addActionListener(e -> {

            model.setRowCount(0);
            Client client = (Client) clients.getSelectedItem();
            if (client == null) return;

            for (Emprunt emp : service.getEmprunts()) {

                // Seulement les emprunts EN COURS
                if (emp.getClientId() == client.getId()
                        && emp.getDateRetourEffective() == null) {

                    Livre l = service.getLivres().stream()
                            .filter(x -> x.getId() == emp.getLivreId())
                            .findFirst()
                            .orElse(null);

                    if (l != null) {
                        model.addRow(new Object[]{
                                l.getTitre(),
                                emp.getDateEmprunt(),
                                emp.getDateRetourPrevue(),
                                "En cours"
                        });
                    }
                }
            }
        });
    }
}
