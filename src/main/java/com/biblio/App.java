package com.biblio;

import com.biblio.ui.MainWindow;

import javax.swing.*;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainWindow::new);
    }
}
