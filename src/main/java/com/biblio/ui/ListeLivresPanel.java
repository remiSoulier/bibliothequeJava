package com.biblio.ui;

import com.biblio.model.Livre;
import com.biblio.service.BibliothequeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ListeLivresPanel extends JPanel {

    private BibliothequeService service = new BibliothequeService();
    private JTable table;

    public ListeLivresPanel() {
        setLayout(new BorderLayout());

        String[] colonnes = {"ID", "Titre", "Auteur", "ISBN", "Année", "Disponible"};
        DefaultTableModel model = new DefaultTableModel(colonnes, 0);

        for (Livre l : service.getLivres()) {
            model.addRow(new Object[]{
                    l.getId(), l.getTitre(), l.getAuteur(), l.getIsbn(), l.getAnnee(), l.isDisponible()
            });
        }

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }
}
