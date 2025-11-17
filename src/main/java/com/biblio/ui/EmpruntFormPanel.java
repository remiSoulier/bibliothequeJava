package com.biblio.ui;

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
        setLayout(new GridLayout(4, 2, 10, 10));

        JComboBox<Livre> livresDispo = new JComboBox<>();

        JTextField emprunteurField = new JTextField();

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

        JButton btn = new JButton("Valider");

        for (Livre l : service.getLivres()) {
            if (l.isDisponible()) {
                livresDispo.addItem(l);
            }
        }


        add(new JLabel("Livre (titre) :"));
        add(livresDispo);

        add(new JLabel("Emprunteur :"));
        add(emprunteurField);

        add(new JLabel("Retour prévu :"));
        add(dateSpinner);

        add(new JLabel(""));
        add(btn);

        btn.addActionListener(e -> {

            Livre livre = (Livre) livresDispo.getSelectedItem();
            if (livre == null) {
                JOptionPane.showMessageDialog(this,
                        "Aucun livre disponible.",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            String emprunteur = emprunteurField.getText().trim();
            if (emprunteur.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Veuillez entrer le nom de l'emprunteur.",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Date selectedDate = (Date) dateSpinner.getValue();
            LocalDate dateRetourPrevue = selectedDate.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();

            if (dateRetourPrevue.isBefore(LocalDate.now())) {
                JOptionPane.showMessageDialog(this,
                        "La date de retour doit être postérieure à aujourd’hui.",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Emprunt emp = new Emprunt(
                    0,
                    livre.getId(),
                    emprunteur,
                    LocalDate.now(),
                    dateRetourPrevue,
                    null
            );

            service.ajouterEmprunt(emp);

            JOptionPane.showMessageDialog(this,
                    "Emprunt enregistré avec succès !");
        });
    }
}
