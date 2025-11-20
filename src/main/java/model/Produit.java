
package model;

import java.time.LocalDateTime;

public class Produit {
    private int idProduit;
    private String nomProduit;
    private double prixUnitaire;
    private String description;
    private String categorie;
    private int stock;
    private String statut;
    private LocalDateTime dateCreation;
    
    // Constructeurs
    public Produit() {}
    
    public Produit(int idProduit, String nomProduit, double prixUnitaire, String description, 
                  String categorie, int stock, String statut, LocalDateTime dateCreation) {
        this.idProduit = idProduit;
        this.nomProduit = nomProduit;
        this.prixUnitaire = prixUnitaire;
        this.description = description;
        this.categorie = categorie;
        this.stock = stock;
        this.statut = statut;
        this.dateCreation = dateCreation;
    }
    
    // Getters et Setters
    public int getIdProduit() {
        return idProduit;
    }
    
    public void setIdProduit(int idProduit) {
        this.idProduit = idProduit;
    }
    
    public String getNomProduit() {
        return nomProduit;
    }
    
    public void setNomProduit(String nomProduit) {
        this.nomProduit = nomProduit;
    }
    
    public double getPrixUnitaire() {
        return prixUnitaire;
    }
    
    public void setPrixUnitaire(double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getCategorie() {
        return categorie;
    }
    
    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }
    
    public int getStock() {
        return stock;
    }
    
    public void setStock(int stock) {
        this.stock = stock;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
    
    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
    
    @Override
    public String toString() {
        return "Produit{" +
                "idProduit=" + idProduit +
                ", nomProduit='" + nomProduit + '\'' +
                ", prixUnitaire=" + prixUnitaire +
                ", categorie='" + categorie + '\'' +
                ", stock=" + stock +
                ", statut='" + statut + '\'' +
                ", dateCreation=" + dateCreation +
                '}';
    }
}