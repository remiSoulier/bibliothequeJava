package com.biblio.model;

import java.time.LocalDate;

public class Emprunt {

    private int id;
    private int livreId;
    private int clientId;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;
    private LocalDate dateRetourEffective;

    public Emprunt() {}

    public Emprunt(int id, int livreId, int clientId,
                   LocalDate dateEmprunt, LocalDate dateRetourPrevue,
                   LocalDate dateRetourEffective) {
        this.id = id;
        this.livreId = livreId;
        this.clientId = clientId;
        this.dateEmprunt = dateEmprunt;
        this.dateRetourPrevue = dateRetourPrevue;
        this.dateRetourEffective = dateRetourEffective;
    }

    public int getId() { return id; }
    public int getLivreId() { return livreId; }
    public int getClientId() { return clientId; }
    public LocalDate getDateEmprunt() { return dateEmprunt; }
    public LocalDate getDateRetourPrevue() { return dateRetourPrevue; }
    public LocalDate getDateRetourEffective() { return dateRetourEffective; }

    public void setId(int id) { this.id = id; }
    public void setLivreId(int livreId) { this.livreId = livreId; }
    public void setClientId(int clientId) { this.clientId = clientId; }
    public void setDateEmprunt(LocalDate dateEmprunt) { this.dateEmprunt = dateEmprunt; }
    public void setDateRetourPrevue(LocalDate dateRetourPrevue) { this.dateRetourPrevue = dateRetourPrevue; }
    public void setDateRetourEffective(LocalDate dateRetourEffective) { this.dateRetourEffective = dateRetourEffective; }
}
