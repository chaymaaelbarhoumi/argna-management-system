
package dao;

import util.DatabaseConnection;
import model.Produit;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProduitDAO {
    
    public List<Produit> getAllProduits() throws SQLException {
        List<Produit> produits = new ArrayList<>();
        String sql = "SELECT * FROM produit ORDER BY id_produit";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Produit produit = new Produit(
                    rs.getInt("id_produit"),
                    rs.getString("nom_produit"),
                    rs.getDouble("prix_unitaire"),
                    rs.getString("description"),
                    rs.getString("categorie"),
                    rs.getInt("stock"),
                    rs.getString("statut"),
                    rs.getTimestamp("date_creation").toLocalDateTime()
                );
                produits.add(produit);
            }
        }
        return produits;
    }
    
    public Produit getProduitById(int id) throws SQLException {
        String sql = "SELECT * FROM produit WHERE id_produit = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Produit(
                    rs.getInt("id_produit"),
                    rs.getString("nom_produit"),
                    rs.getDouble("prix_unitaire"),
                    rs.getString("description"),
                    rs.getString("categorie"),
                    rs.getInt("stock"),
                    rs.getString("statut"),
                    rs.getTimestamp("date_creation").toLocalDateTime()
                );
            }
        }
        return null;
    }
    
    public void addProduit(Produit produit) throws SQLException {
        String sql = "INSERT INTO produit (nom_produit, prix_unitaire, description, categorie, stock, statut) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, produit.getNomProduit());
            stmt.setDouble(2, produit.getPrixUnitaire());
            stmt.setString(3, produit.getDescription());
            stmt.setString(4, produit.getCategorie());
            stmt.setInt(5, produit.getStock());
            stmt.setString(6, produit.getStatut());
            
            stmt.executeUpdate();
        }
    }    
    public void updateProduit(Produit produit) throws SQLException {
        String sql = "UPDATE produit SET nom_produit = ?, prix_unitaire = ?, description = ?, " +
                    "categorie = ?, stock = ?, statut = ? WHERE id_produit = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, produit.getNomProduit());
            stmt.setDouble(2, produit.getPrixUnitaire());
            stmt.setString(3, produit.getDescription());
            stmt.setString(4, produit.getCategorie());
            stmt.setInt(5, produit.getStock());
            stmt.setString(6, produit.getStatut());
            stmt.setInt(7, produit.getIdProduit());
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("La mise à jour du produit a échoué, aucun enregistrement trouvé.");
            }
        }
    }
    
    public void deleteProduit(int id) throws SQLException {
        String sql = "DELETE FROM produit WHERE id_produit = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("La suppression du produit a échoué, aucun enregistrement trouvé.");
            }
        }
    }
    
    public void updateStock(int produitId, int newStock) throws SQLException {
        String sql = "UPDATE produit SET stock = ? WHERE id_produit = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, newStock);
            stmt.setInt(2, produitId);
            stmt.executeUpdate();
        }
    }
}