package com.example.introjavafx.Model;

public class Produit {
    private int id;
    private String libelle;
    private double prix;
    private int quantite;
    private int idUser;

    public Produit() {
    }

    public Produit(int id, String libelle, double prix, int quantite, int idUser) {
        this.id = id;
        this.libelle = libelle;
        this.prix = prix;
        this.quantite = quantite;
        this.idUser = idUser;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public int getIdUsers() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    @Override
    public String toString() {
        return "id=" + id +
                " -- libelle=" + libelle +
                " -- prix=" + prix +
                " -- quantite=" + quantite +
                '}';
    }
}
