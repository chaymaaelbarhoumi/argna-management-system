
package model;

import java.time.LocalDate;

public class Facture {
    private int idFacture;
    private int idCommande;
    private LocalDate dateFacture;
    private double montantTotal;
    private double tva;
    private String statutPaiement;
    private LocalDate dateEcheance;
    private String reference;
    
    // Constructeurs
    public Facture() {}
    
    public Facture(int idFacture, int idCommande, LocalDate dateFacture, double montantTotal, 
                  double tva, String statutPaiement, LocalDate dateEcheance, String reference) {
        this.idFacture = idFacture;
        this.idCommande = idCommande;
        this.dateFacture = dateFacture;
        this.montantTotal = montantTotal;
        this.tva = tva;
        this.statutPaiement = statutPaiement;
        this.dateEcheance = dateEcheance;
        this.reference = reference;
    }
    
    // Getters et Setters
    public int getIdFacture() {
        return idFacture;
    }
    
    public void setIdFacture(int idFacture) {
        this.idFacture = idFacture;
    }
    
    public int getIdCommande() {
        return idCommande;
    }
    
    public void setIdCommande(int idCommande) {
        this.idCommande = idCommande;
    }
    
    public LocalDate getDateFacture() {
        return dateFacture;
    }
    
    public void setDateFacture(LocalDate dateFacture) {
        this.dateFacture = dateFacture;
    }
    
    public double getMontantTotal() {
        return montantTotal;
    }
    
    public void setMontantTotal(double montantTotal) {
        this.montantTotal = montantTotal;
    }
    
    public double getTva() {
        return tva;
    }
    
    public void setTva(double tva) {
        this.tva = tva;
    }
    
    public String getStatutPaiement() {
        return statutPaiement;
    }
    
    public void setStatutPaiement(String statutPaiement) {
        this.statutPaiement = statutPaiement;
    }
    
    public LocalDate getDateEcheance() {
        return dateEcheance;
    }
    
    public void setDateEcheance(LocalDate dateEcheance) {
        this.dateEcheance = dateEcheance;
    }
    
    public String getReference() {
        return reference;
    }
    
    public void setReference(String reference) {
        this.reference = reference;
    }
    
    @Override
    public String toString() {
        return "Facture{" +
                "idFacture=" + idFacture +
                ", idCommande=" + idCommande +
                ", dateFacture=" + dateFacture +
                ", montantTotal=" + montantTotal +
                ", tva=" + tva +
                ", statutPaiement='" + statutPaiement + '\'' +
                ", dateEcheance=" + dateEcheance +
                ", reference='" + reference + '\'' +
                '}';
    }
}