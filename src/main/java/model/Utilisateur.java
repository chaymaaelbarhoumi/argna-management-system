
package model;

import java.time.LocalDateTime;

public class Utilisateur {
    private int idUtilisateur;
    private String login;
    private String motDePasse;
    private String role;
    private String email;
    private LocalDateTime dateCreation;
    private LocalDateTime dernierLogin;
    private String statut;
    
    // Constructeurs
    public Utilisateur() {}
    
    public Utilisateur(int idUtilisateur, String login, String motDePasse, String role, 
                      String email, LocalDateTime dateCreation, LocalDateTime dernierLogin, String statut) {
        this.idUtilisateur = idUtilisateur;
        this.login = login;
        this.motDePasse = motDePasse;
        this.role = role;
        this.email = email;
        this.dateCreation = dateCreation;
        this.dernierLogin = dernierLogin;
        this.statut = statut;
    }
    
    // Getters et Setters
    public int getIdUtilisateur() {
        return idUtilisateur;
    }
    
    public void setIdUtilisateur(int idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }
    
    public String getLogin() {
        return login;
    }
    
    public void setLogin(String login) {
        this.login = login;
    }
    
    public String getMotDePasse() {
        return motDePasse;
    }
    
    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
    
    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
    
    public LocalDateTime getDernierLogin() {
        return dernierLogin;
    }
    
    public void setDernierLogin(LocalDateTime dernierLogin) {
        this.dernierLogin = dernierLogin;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    @Override
    public String toString() {
        return "Utilisateur{" +
                "idUtilisateur=" + idUtilisateur +
                ", login='" + login + '\'' +
                ", role='" + role + '\'' +
                ", email='" + email + '\'' +
                ", dateCreation=" + dateCreation +
                ", dernierLogin=" + dernierLogin +
                ", statut='" + statut + '\'' +
                '}';
    }
}