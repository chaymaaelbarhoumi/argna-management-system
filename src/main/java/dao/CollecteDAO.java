
package dao;

import util.DatabaseConnection;
import model.Collecte;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CollecteDAO {
    
    public List<Collecte> getAllCollectes() throws SQLException {
        List<Collecte> collectes = new ArrayList<>();
        String sql = "SELECT * FROM collecte ORDER BY id_collecte DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Collecte collecte = new Collecte(
                    rs.getInt("id_collecte"),
                    rs.getInt("idproducteur"),
                    rs.getDate("date_collecte").toLocalDate(),
                    rs.getDouble("quantite"),
                    rs.getString("type"), 
                    rs.getString("qualite"),
                    rs.getString("statut"),
                    rs.getTimestamp("created_at") != null ? 
                        rs.getTimestamp("created_at").toLocalDateTime() : null
                );
                collectes.add(collecte);
            }
        }
        return collectes;
    }
    
    public Collecte getCollecteById(int id) throws SQLException {
        String sql = "SELECT * FROM collecte WHERE id_collecte = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Collecte(
                    rs.getInt("id_collecte"),
                    rs.getInt("idproducteur"),
                    rs.getDate("date_collecte").toLocalDate(),
                    rs.getDouble("quantite"),
                    rs.getString("type"), 
                    rs.getString("qualite"),
                    rs.getString("statut"),
                    rs.getTimestamp("created_at") != null ? 
                        rs.getTimestamp("created_at").toLocalDateTime() : null
                );
            }
        }
        return null;
    }
    
    public void addCollecte(Collecte collecte) throws SQLException {
        String sql = "INSERT INTO collecte (idproducteur, date_collecte, quantite, type, qualite, statut) " + // CHANGÉ
                    "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, collecte.getIdProducteur());
            stmt.setDate(2, Date.valueOf(collecte.getDateCollecte()));
            stmt.setDouble(3, collecte.getQuantite());
            stmt.setString(4, collecte.getType()); // CHANGÉ
            stmt.setString(5, collecte.getQualite());
            stmt.setString(6, collecte.getStatut());
            
            stmt.executeUpdate();
        }
    }
    
    public void updateCollecte(Collecte collecte) throws SQLException {
        String sql = "UPDATE collecte SET idproducteur = ?, date_collecte = ?, quantite = ?, " +
                    "type = ?, qualite = ?, statut = ? WHERE id_collecte = ?"; // CHANGÉ
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, collecte.getIdProducteur());
            stmt.setDate(2, Date.valueOf(collecte.getDateCollecte()));
            stmt.setDouble(3, collecte.getQuantite());
            stmt.setString(4, collecte.getType()); // CHANGÉ
            stmt.setString(5, collecte.getQualite());
            stmt.setString(6, collecte.getStatut());
            stmt.setInt(7, collecte.getIdCollecte());
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("La mise à jour de la collecte a échoué, aucun enregistrement trouvé.");
            }
        }
    }
    
    public void deleteCollecte(int id) throws SQLException {
        String sql = "DELETE FROM collecte WHERE id_collecte = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("La suppression de la collecte a échoué, aucun enregistrement trouvé.");
            }
        }
    }
    
    public List<Collecte> getCollectesByProducteur(int producteurId) throws SQLException {
        List<Collecte> collectes = new ArrayList<>();
        String sql = "SELECT * FROM collecte WHERE idproducteur = ? ORDER BY date_collecte DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, producteurId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Collecte collecte = new Collecte(
                    rs.getInt("id_collecte"),
                    rs.getInt("idproducteur"),
                    rs.getDate("date_collecte").toLocalDate(),
                    rs.getDouble("quantite"),
                    rs.getString("type"),
                    rs.getString("qualite"),
                    rs.getString("statut"),
                    rs.getTimestamp("created_at") != null ? 
                        rs.getTimestamp("created_at").toLocalDateTime() : null
                );
                collectes.add(collecte);
            }
        }
        return collectes;
    }
}