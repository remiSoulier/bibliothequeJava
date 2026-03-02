package com.biblio.service;

import com.biblio.dao.*;
import com.biblio.model.*;

import java.time.LocalDate;
import java.util.List;

public class BibliothequeService {

    private LivreDao livreDao = new LivreDao();
    private EmpruntDao empruntDao = new EmpruntDao();
    private ClientDao clientDao = new ClientDao();

    public List<Livre> getLivres() { return livreDao.findAll(); }
    public void ajouterLivre(Livre l) { livreDao.insert(l); }
    public boolean supprimerLivre(int id) {
        return livreDao.delete(id);
    }


    public List<Emprunt> getEmprunts() { return empruntDao.findAll(); }
    public void ajouterEmprunt(Emprunt e) { empruntDao.insert(e); }
    public void retourEmprunt(int idEmprunt) {
        // Récupérer l'emprunt
        Emprunt emp = empruntDao.findById(idEmprunt);
        if (emp == null) return;

        // Enregistrer la date de retour
        empruntDao.retour(idEmprunt);

        // Vérifier si retard
        LocalDate aujourdHui = LocalDate.now();
        if (emp.getDateRetourPrevue().isBefore(aujourdHui)) {
            // Blocage du client
            clientDao.bloquer(emp.getClientId());
            System.out.println("Client " + emp.getClientId() + " bloqué (retard)");
        }
    }


    public List<Client> getClients() { return clientDao.findAll(); }
    public void ajouterClient(Client c) { clientDao.insert(c); }
    public void bloquerClient(int id) { clientDao.bloquer(id); }
}
