package com.biblio.ui;

import com.biblio.model.Client;
import com.biblio.model.Emprunt;
import com.biblio.model.Livre;
import com.biblio.service.BibliothequeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ListeEmpruntClientPanel extends JPanel {

    private BibliothequeService service = new BibliothequeService();

    public ListeEmpruntClientPanel() {
        setLayout(new BorderLayout());

        JComboBox<Client> clients = new JComboBox<>();
        for (Client c : service.getClients()) {
            clients.addItem(c);
        }

        add(clients, BorderLayout.NORTH);

        String[] colonnes = {"Livre", "Date Emprunt", "Retour Prévu", "Retour Effectif"};
        DefaultTableModel model = new DefaultTableModel(colonnes, 0);
        JTable table = new JTable(model);
        table.setDefaultRenderer(Object.class, new RetardRenderer());

        add(new JScrollPane(table), BorderLayout.CENTER);

        clients.addActionListener(e -> {
            model.setRowCount(0);

            Client client = (Client) clients.getSelectedItem();
            if (client == null) return;

            for (Emprunt emp : service.getEmprunts()) {
                if (emp.getClientId() == client.getId()) {

                    Livre l = service.getLivres()
                            .stream()
                            .filter(x -> x.getId() == emp.getLivreId())
                            .findFirst()
                            .orElse(null);

                    if (l != null) {
                        model.addRow(new Object[]{
                                l.getTitre(),
                                emp.getDateEmprunt(),
                                emp.getDateRetourPrevue(),
                                emp.getDateRetourEffective() != null ?
                                        emp.getDateRetourEffective() : "En cours"
                        });
                    }
                }
            }
        });
    }
}
