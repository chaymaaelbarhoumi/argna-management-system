
package model;

import java.time.LocalDateTime;

public class Paiement {
    private int idPaiement;
    private int idFacture;
    private double montant;
    private LocalDateTime datePaiement;
    private String modePaiement;
    private String reference;
    private String statut;
    
    // Constructeurs
    public Paiement() {}
    
    public Paiement(int idPaiement, int idFacture, double montant, LocalDateTime datePaiement, 
                   String modePaiement, String reference, String statut) {
        this.idPaiement = idPaiement;
        this.idFacture = idFacture;
        this.montant = montant;
        this.datePaiement = datePaiement;
        this.modePaiement = modePaiement;
        this.reference = reference;
        this.statut = statut;
    }
    
    // Getters et Setters
    public int getIdPaiement() {
        return idPaiement;
    }
    
    public void setIdPaiement(int idPaiement) {
        this.idPaiement = idPaiement;
    }
    
    public int getIdFacture() {
        return idFacture;
    }
    
    public void setIdFacture(int idFacture) {
        this.idFacture = idFacture;
    }
    
    public double getMontant() {
        return montant;
    }
    
    public void setMontant(double montant) {
        this.montant = montant;
    }
    
    public LocalDateTime getDatePaiement() {
        return datePaiement;
    }
    
    public void setDatePaiement(LocalDateTime datePaiement) {
        this.datePaiement = datePaiement;
    }
    
    public String getModePaiement() {
        return modePaiement;
    }
    
    public void setModePaiement(String modePaiement) {
        this.modePaiement = modePaiement;
    }
    
    public String getReference() {
        return reference;
    }
    
    public void setReference(String reference) {
        this.reference = reference;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    @Override
    public String toString() {
        return "Paiement{" +
                "idPaiement=" + idPaiement +
                ", idFacture=" + idFacture +
                ", montant=" + montant +
                ", datePaiement=" + datePaiement +
                ", modePaiement='" + modePaiement + '\'' +
                ", reference='" + reference + '\'' +
                ", statut='" + statut + '\'' +
                '}';
    }
}
