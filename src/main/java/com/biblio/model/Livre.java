package com.biblio.model;

public class Livre {
    private int id;
    private String titre;
    private String auteur;
    private String isbn;
    private int annee;
    private boolean disponible;

    public Livre() {}

    public Livre(int id, String titre, String auteur, String isbn, int annee, boolean disponible) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.isbn = isbn;
        this.annee = annee;
        this.disponible = disponible;
    }

    public int getId() { return id; }
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public String getIsbn() { return isbn; }
    public int getAnnee() { return annee; }
    public boolean isDisponible() { return disponible; }

    public void setId(int id) { this.id = id; }
    public void setTitre(String titre) { this.titre = titre; }
    public void setAuteur(String auteur) { this.auteur = auteur; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setAnnee(int annee) { this.annee = annee; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }


    @Override
    public String toString() {
        return titre+"  -  "+auteur+" ("+annee+")";
    }
}
