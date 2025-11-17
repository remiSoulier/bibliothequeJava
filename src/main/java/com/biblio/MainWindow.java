package com.biblio;

import com.biblio.ui.AjoutLivrePanel;
import com.biblio.ui.EmpruntFormPanel;
import com.biblio.ui.ListeEmpruntsPanel;
import com.biblio.ui.ListeLivresPanel;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

    private JPanel mainPanel;

    public MainWindow() {
        setTitle("Gestion de Bibliothèque");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JMenuBar menu = new JMenuBar();

        JMenu livres = new JMenu("Livres");
        JMenuItem listeLivres = new JMenuItem("Liste des livres");
        JMenuItem ajouterLivre = new JMenuItem("Ajouter un livre");

        livres.add(listeLivres);
        livres.add(ajouterLivre);
        menu.add(livres);

        JMenu emprunts = new JMenu("Emprunts");
        JMenuItem listeEmprunts = new JMenuItem("Liste des emprunts");
        JMenuItem nouvelEmprunt = new JMenuItem("Nouvel emprunt");

        emprunts.add(listeEmprunts);
        emprunts.add(nouvelEmprunt);
        menu.add(emprunts);

        setJMenuBar(menu);

        // ----- PANEL CENTRAL -----
        mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(new JLabel("Bienvenue dans la gestion de la bibliothèque",
                SwingConstants.CENTER), BorderLayout.CENTER);
        add(mainPanel);


        listeLivres.addActionListener(e -> showPanel(new ListeLivresPanel()));
        ajouterLivre.addActionListener(e -> showPanel(new AjoutLivrePanel()));


        listeEmprunts.addActionListener(e -> showPanel(new ListeEmpruntsPanel()));
        nouvelEmprunt.addActionListener(e -> showPanel(new EmpruntFormPanel()));

        setVisible(true);
    }


    private void showPanel(JPanel panel) {
        mainPanel.removeAll();
        mainPanel.add(panel, BorderLayout.CENTER);
        mainPanel.revalidate();
        mainPanel.repaint();
    }
}
