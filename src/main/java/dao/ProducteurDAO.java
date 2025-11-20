
package dao;


import util.DatabaseConnection;
import model.Producteur;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProducteurDAO {
    
    public List<Producteur> getAllProducteurs() throws SQLException {
        List<Producteur> producteurs = new ArrayList<>();
        String sql = "SELECT * FROM producteur ORDER BY idproducteur";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Producteur producteur = new Producteur(
                    rs.getInt("idproducteur"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("adresse"),
                    rs.getString("telephone"),
                    rs.getDouble("quantite_total"),
                    rs.getTimestamp("date_creation").toLocalDateTime(),
                    rs.getString("statut")
                );
                producteurs.add(producteur);
            }
        }
        return producteurs;
    }
    
    public Producteur getProducteurById(int id) throws SQLException {
        String sql = "SELECT * FROM producteur WHERE idproducteur = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Producteur(
                    rs.getInt("idproducteur"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("adresse"),
                    rs.getString("telephone"),
                    rs.getDouble("quantite_total"),
                    rs.getTimestamp("date_creation").toLocalDateTime(),
                    rs.getString("statut")
                );
            }
        }
        return null;
    }
    
    public void addProducteur(Producteur producteur) throws SQLException {
        String sql = "INSERT INTO producteur (nom, prenom, adresse, telephone, quantite_total, statut) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, producteur.getNom());
            stmt.setString(2, producteur.getPrenom());
            stmt.setString(3, producteur.getAdresse());
            stmt.setString(4, producteur.getTelephone());
            stmt.setDouble(5, producteur.getQuantiteTotal());
            stmt.setString(6, producteur.getStatut());
            
            stmt.executeUpdate();
        }
    }
    
    public void updateProducteur(Producteur producteur) throws SQLException {
        String sql = "UPDATE producteur SET nom = ?, prenom = ?, adresse = ?, telephone = ?, " +
                    "quantite_total = ?, statut = ? WHERE idproducteur = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, producteur.getNom());
            stmt.setString(2, producteur.getPrenom());
            stmt.setString(3, producteur.getAdresse());
            stmt.setString(4, producteur.getTelephone());
            stmt.setDouble(5, producteur.getQuantiteTotal());
            stmt.setString(6, producteur.getStatut());
            stmt.setInt(7, producteur.getIdProducteur());
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("La mise à jour du producteur a échoué, aucun enregistrement trouvé.");
            }
        }
    }
    
    public void deleteProducteur(int id) throws SQLException {
        String sql = "DELETE FROM producteur WHERE idproducteur = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("La suppression du producteur a échoué, aucun enregistrement trouvé.");
            }
        }
    }
    
    public int getProducteurCount() throws SQLException {
        String sql = "SELECT COUNT(*) FROM producteur";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
}