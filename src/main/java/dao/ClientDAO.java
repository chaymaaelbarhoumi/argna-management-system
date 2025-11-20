
package dao;

import util.DatabaseConnection;
import model.Client;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientDAO {
    
    public List<Client> getAllClients() throws SQLException {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT * FROM client ORDER BY id_client";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Client client = new Client(
                    rs.getInt("id_client"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("adresse"),
                    rs.getString("telephone"),
                    rs.getString("email"),
                    rs.getString("type_client"),
                    rs.getDate("date_inscription").toLocalDate()
                );
                clients.add(client);
            }
        }
        return clients;
    }
    
    public Client getClientById(int id) throws SQLException {
        String sql = "SELECT * FROM client WHERE id_client = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Client(
                    rs.getInt("id_client"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("adresse"),
                    rs.getString("telephone"),
                    rs.getString("email"),
                    rs.getString("type_client"),
                    rs.getDate("date_inscription").toLocalDate()
                );
            }
        }
        return null;
    }
    
    // Méthode pour créer un client automatiquement lors d'une commande
    public int createClientFromCommande(String nom, String prenom, String telephone, String email) throws SQLException {
        String sql = "INSERT INTO client (nom, prenom, telephone, email, type_client) VALUES (?, ?, ?, ?, ?) RETURNING id_client";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, nom);
            stmt.setString(2, prenom);
            stmt.setString(3, telephone);
            stmt.setString(4, email);
            stmt.setString(5, "particulier"); // Type par défaut
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id_client");
            }
        }
        return -1;
    }
    
    public void addClient(Client client) throws SQLException {
        String sql = "INSERT INTO client (nom, prenom, adresse, telephone, email, type_client) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, client.getNom());
            stmt.setString(2, client.getPrenom());
            stmt.setString(3, client.getAdresse());
            stmt.setString(4, client.getTelephone());
            stmt.setString(5, client.getEmail());
            stmt.setString(6, client.getTypeClient());
            
            stmt.executeUpdate();
        }
    }
    
    public void updateClient(Client client) throws SQLException {
        String sql = "UPDATE client SET nom = ?, prenom = ?, adresse = ?, telephone = ?, " +
                    "email = ?, type_client = ? WHERE id_client = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, client.getNom());
            stmt.setString(2, client.getPrenom());
            stmt.setString(3, client.getAdresse());
            stmt.setString(4, client.getTelephone());
            stmt.setString(5, client.getEmail());
            stmt.setString(6, client.getTypeClient());
            stmt.setInt(7, client.getIdClient());
            
            stmt.executeUpdate();
        }
    }
    
    public void deleteClient(int id) throws SQLException {
        String sql = "DELETE FROM client WHERE id_client = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}