
package model;

import java.time.LocalDateTime;

public class Commande {
    private int idCommande;
    private int idClient;
    private int idUtilisateur;
    private LocalDateTime dateCommande;
    private double total;
    private String statut;
    private String modePaiement;
    private LocalDateTime dateLivraison;
    
    // Constructeurs
    public Commande() {}
    
    public Commande(int idCommande, int idClient, int idUtilisateur, LocalDateTime dateCommande, 
                   double total, String statut, String modePaiement, LocalDateTime dateLivraison) {
        this.idCommande = idCommande;
        this.idClient = idClient;
        this.idUtilisateur = idUtilisateur;
        this.dateCommande = dateCommande;
        this.total = total;
        this.statut = statut;
        this.modePaiement = modePaiement;
        this.dateLivraison = dateLivraison;
    }
    
    // Getters et Setters
    public int getIdCommande() {
        return idCommande;
    }
    
    public void setIdCommande(int idCommande) {
        this.idCommande = idCommande;
    }
    
    public int getIdClient() {
        return idClient;
    }
    
    public void setIdClient(int idClient) {
        this.idClient = idClient;
    }
    
    public int getIdUtilisateur() {
        return idUtilisateur;
    }
    
    public void setIdUtilisateur(int idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }
    
    public LocalDateTime getDateCommande() {
        return dateCommande;
    }
    
    public void setDateCommande(LocalDateTime dateCommande) {
        this.dateCommande = dateCommande;
    }
    
    public double getTotal() {
        return total;
    }
    
    public void setTotal(double total) {
        this.total = total;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    public String getModePaiement() {
        return modePaiement;
    }
    
    public void setModePaiement(String modePaiement) {
        this.modePaiement = modePaiement;
    }
    
    public LocalDateTime getDateLivraison() {
        return dateLivraison;
    }
    
    public void setDateLivraison(LocalDateTime dateLivraison) {
        this.dateLivraison = dateLivraison;
    }
    
    @Override
    public String toString() {
        return "Commande{" +
                "idCommande=" + idCommande +
                ", idClient=" + idClient +
                ", idUtilisateur=" + idUtilisateur +
                ", dateCommande=" + dateCommande +
                ", total=" + total +
                ", statut='" + statut + '\'' +
                ", modePaiement='" + modePaiement + '\'' +
                ", dateLivraison=" + dateLivraison +
                '}';
    }
}
