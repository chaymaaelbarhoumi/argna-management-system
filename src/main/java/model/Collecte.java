package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Collecte {
    private int idCollecte;
    private int idProducteur;
    private LocalDate dateCollecte;
    private double quantite;
    private String type; 
    private String qualite;
    private String statut;
    private LocalDateTime createdAt;
    
    // Constructeurs
    public Collecte() {}
    
    public Collecte(int idCollecte, int idProducteur, LocalDate dateCollecte, double quantite, 
                   String type, String qualite, String statut, LocalDateTime createdAt) {
        this.idCollecte = idCollecte;
        this.idProducteur = idProducteur;
        this.dateCollecte = dateCollecte;
        this.quantite = quantite;
        this.type = type;
        this.qualite = qualite;
        this.statut = statut;
        this.createdAt = createdAt;
    }
    
    // Getters et Setters
    public int getIdCollecte() {
        return idCollecte;
    }
    
    public void setIdCollecte(int idCollecte) {
        this.idCollecte = idCollecte;
    }
    
    public int getIdProducteur() {
        return idProducteur;
    }
    
    public void setIdProducteur(int idProducteur) {
        this.idProducteur = idProducteur;
    }
    
    public LocalDate getDateCollecte() {
        return dateCollecte;
    }
    
    public void setDateCollecte(LocalDate dateCollecte) {
        this.dateCollecte = dateCollecte;
    }
    
    public double getQuantite() {
        return quantite;
    }
    
    public void setQuantite(double quantite) {
        this.quantite = quantite;
    }
    
    public String getType() { // CHANGÉ
        return type;
    }
    
    public void setType(String type) { // CHANGÉ
        this.type = type;
    }
    
    public String getQualite() {
        return qualite;
    }
    
    public void setQualite(String qualite) {
        this.qualite = qualite;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    @Override
    public String toString() {
        return "Collecte{" +
                "idCollecte=" + idCollecte +
                ", idProducteur=" + idProducteur +
                ", dateCollecte=" + dateCollecte +
                ", quantite=" + quantite +
                ", type='" + type + '\'' + // CHANGÉ
                ", qualite='" + qualite + '\'' +
                ", statut='" + statut + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}