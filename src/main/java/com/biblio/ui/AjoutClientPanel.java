package com.biblio.ui;

import com.biblio.model.Client;
import com.biblio.service.BibliothequeService;

import javax.swing.*;
import java.awt.*;

public class AjoutClientPanel extends JPanel {

    public AjoutClientPanel() {
        setLayout(new GridLayout(3,2,10,10));

        JTextField nomField = new JTextField();
        JTextField prenomField = new JTextField();
        JButton btn = new JButton("Ajouter");

        add(new JLabel("Nom :")); add(nomField);
        add(new JLabel("Prénom :")); add(prenomField);
        add(new JLabel("")); add(btn);

        btn.addActionListener(e -> {
            if (nomField.getText().isEmpty() || prenomField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Champs manquants");
                return;
            }

            BibliothequeService service = new BibliothequeService();
            service.ajouterClient(new Client(0, nomField.getText(), prenomField.getText(), false));

            JOptionPane.showMessageDialog(this, "Client ajouté !");
            nomField.setText("");
            prenomField.setText("");
        });
    }
}
