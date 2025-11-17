package com.biblio.service;

import com.biblio.dao.EmpruntDAO;

import com.biblio.dao.LivreDao;
import com.biblio.model.Emprunt;
import com.biblio.model.Livre;

import java.util.List;

public class BibliothequeService {

    private LivreDao livreDao = new LivreDao();
    private EmpruntDAO empruntDao = new EmpruntDAO();


    public List<Livre> getLivres() { return livreDao.findAll(); }
    public void ajouterLivre(Livre l) { livreDao.insert(l); }

    public List<Emprunt> getEmprunts() { return empruntDao.findAll(); }
    public void ajouterEmprunt(Emprunt e) { empruntDao.insert(e); }
    public void retourEmprunt(int id) { empruntDao.retour(id); }
}
