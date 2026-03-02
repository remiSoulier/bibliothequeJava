package com.biblio.ui;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

    private JPanel container;   // zone où les panels s’affichent

    public MainWindow() {
        setTitle("Gestion Bibliothèque");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        container = new JPanel(new BorderLayout());
        add(container, BorderLayout.CENTER);

        setJMenuBar(createMenuBar());
        showPanel(new ListeLivresPanel()); // panel par défaut

        setVisible(true);
    }


    // ============================================================
    //                      MENU PRINCIPAL
    // ============================================================
    private JMenuBar createMenuBar() {

        JMenuBar menuBar = new JMenuBar();


        // --------------------- MENU LIVRES ------------------------
        JMenu menuLivres = new JMenu("Livres");

        JMenuItem itemListeLivres = new JMenuItem("Liste des livres");
        itemListeLivres.addActionListener(e -> showPanel(new ListeLivresPanel()));

        JMenuItem itemAjoutLivre = new JMenuItem("Ajouter un livre");
        itemAjoutLivre.addActionListener(e -> showPanel(new AjoutLivrePanel()));

        menuLivres.add(itemListeLivres);
        menuLivres.add(itemAjoutLivre);


        // --------------------- MENU CLIENTS ------------------------
        JMenu menuClients = new JMenu("Clients");

        JMenuItem itemListeClients = new JMenuItem("Liste des clients");
        itemListeClients.addActionListener(e -> showPanel(new ListeClientsPanel()));

        JMenuItem itemAjoutClient = new JMenuItem("Ajouter un client");
        itemAjoutClient.addActionListener(e -> showPanel(new AjoutClientPanel()));

        JMenuItem itemLivresClient = new JMenuItem("Livres empruntés par un client");
        itemLivresClient.addActionListener(e -> showPanel(new ListeLivresClientPanel()));

        JMenuItem itemEmpruntsClient = new JMenuItem("Historique emprunts par client");
        itemEmpruntsClient.addActionListener(e -> showPanel(new ListeEmpruntClientPanel()));
        JMenuItem itemLivresDisponibles = new JMenuItem("Livres disponibles pour un client");
        itemLivresDisponibles.addActionListener(e -> showPanel(new ListeLivresDisponiblesPourClientPanel()));




        menuClients.add(itemListeClients);
        menuClients.add(itemAjoutClient);
        menuClients.addSeparator();
        menuClients.add(itemLivresClient);
        menuClients.add(itemEmpruntsClient);
        menuClients.add(itemLivresDisponibles);


        // --------------------- MENU EMPRUNTS ------------------------
        JMenu menuEmprunts = new JMenu("Emprunts");

        JMenuItem itemListeEmprunts = new JMenuItem("Liste des emprunts");
        itemListeEmprunts.addActionListener(e -> showPanel(new ListeEmpruntsPanel()));

        JMenuItem itemAjoutEmprunt = new JMenuItem("Nouvel emprunt");
        itemAjoutEmprunt.addActionListener(e -> showPanel(new EmpruntFormPanel()));

        menuEmprunts.add(itemListeEmprunts);
        menuEmprunts.add(itemAjoutEmprunt);


        // Ajouter les menus à la barre
        menuBar.add(menuLivres);
        menuBar.add(menuClients);
        menuBar.add(menuEmprunts);

        return menuBar;
    }


    // ============================================================
    //                      AFFICHAGE PANEL
    // ============================================================
    private void showPanel(JPanel panel) {
        container.removeAll();
        container.add(panel, BorderLayout.CENTER);
        container.revalidate();
        container.repaint();
    }
}
