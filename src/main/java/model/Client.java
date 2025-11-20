
package model;

import java.time.LocalDate;

public class Client {
    private int idClient;
    private String nom;
    private String prenom;
    private String adresse;
    private String telephone;
    private String email;
    private String typeClient;
    private LocalDate dateInscription;
    
    // Constructeurs
    public Client() {}
    
    public Client(int idClient, String nom, String prenom, String adresse, 
                 String telephone, String email, String typeClient, LocalDate dateInscription) {
        this.idClient = idClient;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.telephone = telephone;
        this.email = email;
        this.typeClient = typeClient;
        this.dateInscription = dateInscription;
    }
    
    // Getters et Setters
    public int getIdClient() {
        return idClient;
    }
    
    public void setIdClient(int idClient) {
        this.idClient = idClient;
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
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getTypeClient() {
        return typeClient;
    }
    
    public void setTypeClient(String typeClient) {
        this.typeClient = typeClient;
    }
    
    public LocalDate getDateInscription() {
        return dateInscription;
    }
    
    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }
    
    @Override
    public String toString() {
        return "Client{" +
                "idClient=" + idClient +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", adresse='" + adresse + '\'' +
                ", telephone='" + telephone + '\'' +
                ", email='" + email + '\'' +
                ", typeClient='" + typeClient + '\'' +
                ", dateInscription=" + dateInscription +
                '}';
    }
    
    public String getNomComplet() {
        return nom + " " + prenom;
    }
}