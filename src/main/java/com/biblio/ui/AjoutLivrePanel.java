package com.biblio.ui;

import com.biblio.model.Livre;
import com.biblio.service.BibliothequeService;

import javax.swing.*;
import java.awt.*;

public class AjoutLivrePanel extends JPanel {

    public AjoutLivrePanel() {
        setLayout(new GridLayout(5, 2, 10, 10));

        JTextField titreField = new JTextField();
        JTextField auteurField = new JTextField();
        JTextField isbnField = new JTextField();
        JTextField anneeField = new JTextField();

        JButton btn = new JButton("Ajouter");

        add(new JLabel("Titre :"));
        add(titreField);

        add(new JLabel("Auteur :"));
        add(auteurField);

        add(new JLabel("ISBN (13 chiffres) :"));
        add(isbnField);

        add(new JLabel("Année :"));
        add(anneeField);

        add(new JLabel(""));
        add(btn);

        btn.addActionListener(e -> {

            if (titreField.getText().trim().isEmpty() ||
                    auteurField.getText().trim().isEmpty() ||
                    isbnField.getText().trim().isEmpty() ||
                    anneeField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Veuillez remplir tous les champs.",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            String isbn = isbnField.getText().trim();
            if (!isbn.matches("\\d{13}")) {
                JOptionPane.showMessageDialog(this,
                        "ISBN invalide : il doit contenir exactement 13 chiffres.",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            int annee;
            try {
                annee = Integer.parseInt(anneeField.getText().trim());
                if (annee < 1500 || annee > 2100) {
                    JOptionPane.showMessageDialog(this,
                            "L'année doit être comprise entre 1500 et 2100.",
                            "Erreur",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "L'année doit être un nombre valide.",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            BibliothequeService service = new BibliothequeService();
            service.ajouterLivre(new Livre(
                    0,
                    titreField.getText().trim(),
                    auteurField.getText().trim(),
                    isbn,
                    annee,
                    true
            ));

            JOptionPane.showMessageDialog(this, "Livre ajouté avec succès !");
            titreField.setText("");
            auteurField.setText("");
            isbnField.setText("");
            anneeField.setText("");
        });
    }
}
