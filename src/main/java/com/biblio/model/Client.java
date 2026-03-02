package com.biblio.model;

public class Client {
    private int id;
    private String nom;
    private String prenom;
    private boolean bloque;

    public Client() {}

    public Client(int id, String nom, String prenom, boolean bloque) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.bloque = bloque;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public boolean isBloque() { return bloque; }

    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setBloque(boolean bloque) { this.bloque = bloque; }

    @Override
    public String toString() {
        return nom + " " + prenom;
    }
}
