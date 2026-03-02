package com.biblio.ui;

import com.biblio.model.Client;
import com.biblio.model.Emprunt;
import com.biblio.model.Livre;
import com.biblio.service.BibliothequeService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;

public class EmpruntFormPanel extends JPanel {

    private BibliothequeService service = new BibliothequeService();

    public EmpruntFormPanel() {
        setLayout(new GridLayout(5, 2, 10, 10));

        JComboBox<Livre> livresDispo = new JComboBox<>();
        JComboBox<Client> clientsBox = new JComboBox<>();
        JButton btn = new JButton("Valider");

        // Livres disponibles
        for (Livre l : service.getLivres()) {
            if (l.isDisponible()) {
                livresDispo.addItem(l);
            }
        }

        // Clients
        for (Client c : service.getClients()) {
            clientsBox.addItem(c);
        }

        // Date par défaut = aujourd'hui + 1 mois
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MONTH, 1);
        Date defaultDate = cal.getTime();

        SpinnerDateModel dateModel = new SpinnerDateModel(
                defaultDate,
                null,
                null,
                Calendar.DAY_OF_MONTH
        );

        JSpinner dateSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(editor);

        add(new JLabel("Livre :"));
        add(livresDispo);

        add(new JLabel("Client :"));
        add(clientsBox);

        add(new JLabel("Date de retour prévue :"));
        add(dateSpinner);

        add(new JLabel(""));
        add(btn);

        btn.addActionListener(e -> {
            Livre livre = (Livre) livresDispo.getSelectedItem();
            Client client = (Client) clientsBox.getSelectedItem();

            if (livre == null) {
                JOptionPane.showMessageDialog(this, "Aucun livre disponible.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (client == null) {
                JOptionPane.showMessageDialog(this, "Aucun client trouvé.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (client.isBloque()) {
                JOptionPane.showMessageDialog(this, "Ce client est bloqué, emprunt impossible.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Date d = (Date) dateSpinner.getValue();
            LocalDate dateRetourPrevue = d.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

            if (dateRetourPrevue.isBefore(LocalDate.now())) {
                JOptionPane.showMessageDialog(this, "La date de retour doit être postérieure à aujourd’hui.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Emprunt emp = new Emprunt(
                    0,
                    livre.getId(),
                    client.getId(),
                    LocalDate.now(),
                    dateRetourPrevue,
                    null
            );

            service.ajouterEmprunt(emp);
            JOptionPane.showMessageDialog(this, "Emprunt enregistré !");
        });
    }
}
