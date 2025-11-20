
package model;

import java.time.LocalDateTime;

public class Producteur {
    private int idProducteur;
    private String nom;
    private String prenom;
    private String adresse;
    private String telephone;
    private double quantiteTotal;
    private LocalDateTime dateCreation;
    private String statut;
    
    // Constructeurs
    public Producteur() {}
    
    public Producteur(int idProducteur, String nom, String prenom, String adresse, 
                     String telephone, double quantiteTotal, LocalDateTime dateCreation, String statut) {
        this.idProducteur = idProducteur;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.telephone = telephone;
        this.quantiteTotal = quantiteTotal;
        this.dateCreation = dateCreation;
        this.statut = statut;
    }
    
    // Getters et Setters
    public int getIdProducteur() {
        return idProducteur;
    }
    
    public void setIdProducteur(int idProducteur) {
        this.idProducteur = idProducteur;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getAdresse() {
        return adresse;
    }
    
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
    
    public String getTelephone() {
        return telephone;
    }
    
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    
    public double getQuantiteTotal() {
        return quantiteTotal;
    }
    
    public void setQuantiteTotal(double quantiteTotal) {
        this.quantiteTotal = quantiteTotal;
    }
    
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
    
    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    @Override
    public String toString() {
        return "Producteur{" +
                "idProducteur=" + idProducteur +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", adresse='" + adresse + '\'' +
                ", telephone='" + telephone + '\'' +
                ", quantiteTotal=" + quantiteTotal +
                ", dateCreation=" + dateCreation +
                ", statut='" + statut + '\'' +
                '}';
    }
}