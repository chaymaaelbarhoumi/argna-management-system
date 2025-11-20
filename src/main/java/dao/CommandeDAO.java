
package dao;

import util.DatabaseConnection;
import model.Commande;
import model.LigneCommande;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CommandeDAO {
    
    public List<Commande> getAllCommandes() throws SQLException {
        List<Commande> commandes = new ArrayList<>();
        String sql = "SELECT * FROM commande ORDER BY id_commande DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Commande commande = new Commande(
                    rs.getInt("id_commande"),
                    rs.getInt("id_client"),
                    rs.getInt("id_utilisateur"),
                    rs.getTimestamp("date_commande").toLocalDateTime(),
                    rs.getDouble("total"),
                    rs.getString("statut"),
                    rs.getString("mode_paiement"),
                    rs.getTimestamp("date_livraison") != null ? 
                        rs.getTimestamp("date_livraison").toLocalDateTime() : null
                );
                commandes.add(commande);
            }
        }
        return commandes;
    }
    
    // Créer une nouvelle commande
    public int createCommande(Commande commande) throws SQLException {
        String sql = "INSERT INTO commande (id_client, id_utilisateur, total, statut, mode_paiement) " +
                    "VALUES (?, ?, ?, ?, ?) RETURNING id_commande";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, commande.getIdClient());
            stmt.setInt(2, commande.getIdUtilisateur());
            stmt.setDouble(3, commande.getTotal());
            stmt.setString(4, commande.getStatut());
            stmt.setString(5, commande.getModePaiement());
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id_commande");
            }
        }
        return -1;
    }
    
    // Ajouter une ligne de commande
    public void addLigneCommande(LigneCommande ligne) throws SQLException {
        String sql = "INSERT INTO ligne_commande (id_commande, id_produit, quantite, prix_unitaire, sous_total) " +
                    "VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, ligne.getIdCommande());
            stmt.setInt(2, ligne.getIdProduit());
            stmt.setInt(3, ligne.getQuantite());
            stmt.setDouble(4, ligne.getPrixUnitaire());
            stmt.setDouble(5, ligne.getSousTotal());
            
            stmt.executeUpdate();
        }
    }
    
    // Mettre à jour le statut d'une commande
    public void updateStatutCommande(int idCommande, String nouveauStatut) throws SQLException {
        String sql = "UPDATE commande SET statut = ? WHERE id_commande = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, nouveauStatut);
            stmt.setInt(2, idCommande);
            stmt.executeUpdate();
        }
    }
}