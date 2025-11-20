
package controller;


import dao.*;
import model.*;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class MainController {
    private static Scanner scanner = new Scanner(System.in);
    private static ProducteurDAO producteurDAO = new ProducteurDAO();
    private static ProduitDAO produitDAO = new ProduitDAO();
    private static CollecteDAO collecteDAO = new CollecteDAO();
    private static ClientDAO clientDAO = new ClientDAO();
    private static CommandeDAO commandeDAO = new CommandeDAO();
    
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   SYSTÈME DE GESTION ARGAN	   ");
        System.out.println("=========================================");
        
        boolean running = true;
        while (running) {
            showMenu();
            int choice = getIntInput("Choisissez une option: ");
            
            switch (choice) {
                case 1:
                    testProducteurs();
                    break;
                case 2:
                    testProduits();
                    break;
                case 3:
                    testCollectes();
                    break;
                case 4:
                    testClients();
                    break;
                case 5:
                    testCommandes();
                    break;
                case 6:
                    testAjoutProducteur();
                    break;
                case 7:
                    testAjoutProduit();
                    break;
                case 8:
                    testAjoutCollecte();
                    break;
                case 9:
                    testModifierProducteur();
                    break;
                case 10:
                    testSupprimerProducteur();
                    break;
                case 11:
                    testModifierProduit();
                    break;
                case 12:
                    testSupprimerProduit();
                    break;
                case 13:
                    testModifierCollecte();
                    break;
                case 14:
                    testSupprimerCollecte();
                    break;
                case 15:
                    testModifierClient();
                    break;
                case 16:
                    testSupprimerClient();
                    break;
                case 17:
                    testStatistiques();
                    break;
                case 18:
                    testRechercheProducteur();
                    break;
                case 0:
                    running = false;
                    System.out.println("Au revoir!");
                    break;
                default:
                    System.out.println("Option invalide!");
            }
        }
        
        scanner.close();
    }
    
    private static void showMenu() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1. Afficher tous les producteurs");
        System.out.println("2. Afficher tous les produits");
        System.out.println("3. Afficher toutes les collectes");
        System.out.println("4. Afficher tous les clients");
        System.out.println("5. Afficher toutes les commandes");
        System.out.println("6. Ajouter un producteur");
        System.out.println("7. Ajouter un produit");
        System.out.println("8. Ajouter une collecte");
        System.out.println("9. Modifier un producteur");
        System.out.println("10. Supprimer un producteur");
        System.out.println("11. Modifier un produit");
        System.out.println("12. Supprimer un produit");
        System.out.println("13. Modifier une collecte");
        System.out.println("14. Supprimer une collecte");
        System.out.println("15. Modifier un client");
        System.out.println("16. Supprimer un client");
        System.out.println("17. Statistiques");
        System.out.println("18. Rechercher un producteur");
        System.out.println("0. Quitter");
        System.out.println("======================");
    }
    
    private static void testProducteurs() {
        System.out.println("\n=== LISTE DES PRODUCTEURS ===");
        try {
            List<Producteur> producteurs = producteurDAO.getAllProducteurs();
            if (producteurs.isEmpty()) {
                System.out.println("Aucun producteur trouvé.");
            } else {
                System.out.printf("%-4s %-15s %-15s %-15s %-10s %-12s %-10s%n",
                    "ID", "Nom", "Prénom", "Téléphone", "Quantité", "Date Création", "Statut");
                System.out.println("----------------------------------------------------------------------------------------");
                
                for (Producteur p : producteurs) {
                    System.out.printf("%-4d %-15s %-15s %-15s %-10.2f %-12s %-10s%n",
                        p.getIdProducteur(),
                        p.getNom(),
                        p.getPrenom(),
                        p.getTelephone(),
                        p.getQuantiteTotal(),
                        p.getDateCreation().toLocalDate(),
                        p.getStatut());
                }
                System.out.println("Total: " + producteurs.size() + " producteur(s)");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du chargement des producteurs: " + e.getMessage());
        }
    }
    
    private static void testProduits() {
        System.out.println("\n=== LISTE DES PRODUITS ===");
        try {
            List<Produit> produits = produitDAO.getAllProduits();
            if (produits.isEmpty()) {
                System.out.println("Aucun produit trouvé.");
            } else {
                System.out.printf("%-4s %-20s %-12s %-15s %-8s %-12s%n",
                    "ID", "Nom", "Prix", "Catégorie", "Stock", "Statut");
                System.out.println("----------------------------------------------------------------");
                
                for (Produit p : produits) {
                    System.out.printf("%-4d %-20s %-12.2f %-15s %-8d %-12s%n",
                        p.getIdProduit(),
                        p.getNomProduit(),
                        p.getPrixUnitaire(),
                        p.getCategorie(),
                        p.getStock(),
                        p.getStatut());
                }
                System.out.println("Total: " + produits.size() + " produit(s)");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du chargement des produits: " + e.getMessage());
        }
    }
    
    private static void testCollectes() {
        System.out.println("\n=== LISTE DES COLLECTES ===");
        try {
            List<Collecte> collectes = collecteDAO.getAllCollectes();
            if (collectes.isEmpty()) {
                System.out.println("Aucune collecte trouvée.");
            } else {
                System.out.printf("%-4s %-4s %-12s %-8s %-12s %-10s %-10s%n",
                    "ID", "Prod", "Date", "Quantité", "Type Lait", "Qualité", "Statut");
                System.out.println("----------------------------------------------------------------");
                
                for (Collecte c : collectes) {
                    System.out.printf("%-4d %-4d %-12s %-8.2f %-12s %-10s %-10s%n",
                        c.getIdCollecte(),
                        c.getIdProducteur(),
                        c.getDateCollecte(),
                        c.getQuantite(),
                        c.getType(),
                        c.getQualite(),
                        c.getStatut());
                }
                System.out.println("Total: " + collectes.size() + " collecte(s)");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du chargement des collectes: " + e.getMessage());
        }
    }
    
    private static void testClients() {
        System.out.println("\n=== LISTE DES CLIENTS ===");
        try {
            List<Client> clients = clientDAO.getAllClients();
            if (clients.isEmpty()) {
                System.out.println("Aucun client trouvé.");
            } else {
                System.out.printf("%-4s %-15s %-15s %-15s %-20s %-12s%n",
                    "ID", "Nom", "Prénom", "Téléphone", "Email", "Type");
                System.out.println("------------------------------------------------------------------------");
                
                for (Client c : clients) {
                    System.out.printf("%-4d %-15s %-15s %-15s %-20s %-12s%n",
                        c.getIdClient(),
                        c.getNom(),
                        c.getPrenom(),
                        c.getTelephone(),
                        c.getEmail(),
                        c.getTypeClient());
                }
                System.out.println("Total: " + clients.size() + " client(s)");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du chargement des clients: " + e.getMessage());
        }
    }
    
    private static void testCommandes() {
        System.out.println("\n=== LISTE DES COMMANDES ===");
        try {
            List<Commande> commandes = commandeDAO.getAllCommandes();
            if (commandes.isEmpty()) {
                System.out.println("Aucune commande trouvée.");
            } else {
                System.out.printf("%-4s %-4s %-4s %-12s %-10s %-15s %-12s%n",
                    "ID", "Client", "User", "Date", "Total", "Statut", "Paiement");
                System.out.println("----------------------------------------------------------------------");
                
                for (Commande c : commandes) {
                    System.out.printf("%-4d %-4d %-4d %-12s %-10.2f %-15s %-12s%n",
                        c.getIdCommande(),
                        c.getIdClient(),
                        c.getIdUtilisateur(),
                        c.getDateCommande().toLocalDate(),
                        c.getTotal(),
                        c.getStatut(),
                        c.getModePaiement());
                }
                System.out.println("Total: " + commandes.size() + " commande(s)");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du chargement des commandes: " + e.getMessage());
        }
    }
    
    private static void testAjoutProducteur() {
        System.out.println("\n=== AJOUT D'UN PRODUCTEUR ===");
        
        String nom = getStringInput("Nom: ");
        String prenom = getStringInput("Prénom: ");
        String adresse = getStringInput("Adresse: ");
        String telephone = getStringInput("Téléphone: ");
        double quantite = getDoubleInput("Quantité totale: ");
        
        Producteur producteur = new Producteur(0, nom, prenom, adresse, telephone, quantite, null, "actif");
        
        try {
            producteurDAO.addProducteur(producteur);
            System.out.println("✅ Producteur ajouté avec succès!");
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de l'ajout du producteur: " + e.getMessage());
        }
    }
    
    private static void testAjoutProduit() {
        System.out.println("\n=== AJOUT D'UN PRODUIT ===");
        
        String nom = getStringInput("Nom du produit: ");
        double prix = getDoubleInput("Prix unitaire: ");
        String description = getStringInput("Description: ");
        String categorie = getStringInput("Catégorie: ");
        int stock = getIntInput("Stock initial: ");
        
        Produit produit = new Produit(0, nom, prix, description, categorie, stock, "disponible", null);
        
        try {
            produitDAO.addProduit(produit);
            System.out.println("✅ Produit ajouté avec succès!");
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de l'ajout du produit: " + e.getMessage());
        }
    }
    
    private static void testAjoutCollecte() {
        System.out.println("\n=== AJOUT D'UNE COLLECTE ===");
        
        try {
            // Afficher les producteurs disponibles
            List<Producteur> producteurs = producteurDAO.getAllProducteurs();
            if (producteurs.isEmpty()) {
                System.out.println("Aucun producteur disponible. Veuillez d'abord ajouter un producteur.");
                return;
            }
            
            System.out.println("Producteurs disponibles:");
            for (Producteur p : producteurs) {
                System.out.println(p.getIdProducteur() + " - " + p.getNom() + " " + p.getPrenom());
            }
            
            int idProducteur = getIntInput("ID du producteur: ");
            String dateCollecte = getStringInput("Date collecte (YYYY-MM-DD): ");
            double quantite = getDoubleInput("Quantité: ");
            String typeLait = getStringInput("Type de lait: ");
            String qualite = getStringInput("Qualité (excellente/bonne/moyenne/mauvaise): ");
            
            Collecte collecte = new Collecte(0, idProducteur, 
                java.time.LocalDate.parse(dateCollecte), 
                quantite, typeLait, qualite, "validée", null);
            
            collecteDAO.addCollecte(collecte);
            System.out.println("✅ Collecte ajoutée avec succès!");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de l'ajout de la collecte: " + e.getMessage());
        }
    }
    
    private static void testModifierProducteur() {
        System.out.println("\n=== MODIFIER UN PRODUCTEUR ===");
        
        try {
            testProducteurs(); // Afficher la liste
            
            int id = getIntInput("ID du producteur à modifier: ");
            Producteur producteur = producteurDAO.getProducteurById(id);
            
            if (producteur == null) {
                System.out.println("❌ Producteur non trouvé!");
                return;
            }
            
            System.out.println("Producteur actuel: " + producteur.getNom() + " " + producteur.getPrenom());
            
            String nouveauNom = getStringInput("Nouveau nom (actuel: " + producteur.getNom() + "): ");
            String nouveauPrenom = getStringInput("Nouveau prénom (actuel: " + producteur.getPrenom() + "): ");
            String nouvelleAdresse = getStringInput("Nouvelle adresse (actuel: " + producteur.getAdresse() + "): ");
            String nouveauTelephone = getStringInput("Nouveau téléphone (actuel: " + producteur.getTelephone() + "): ");
            double nouvelleQuantite = getDoubleInput("Nouvelle quantité (actuel: " + producteur.getQuantiteTotal() + "): ");
            String nouveauStatut = getStringInput("Nouveau statut (actuel: " + producteur.getStatut() + "): ");
            
            // Garder les valeurs actuelles si l'utilisateur appuie sur Entrée
            if (!nouveauNom.isEmpty()) producteur.setNom(nouveauNom);
            if (!nouveauPrenom.isEmpty()) producteur.setPrenom(nouveauPrenom);
            if (!nouvelleAdresse.isEmpty()) producteur.setAdresse(nouvelleAdresse);
            if (!nouveauTelephone.isEmpty()) producteur.setTelephone(nouveauTelephone);
            producteur.setQuantiteTotal(nouvelleQuantite);
            if (!nouveauStatut.isEmpty()) producteur.setStatut(nouveauStatut);
            
            producteurDAO.updateProducteur(producteur);
            System.out.println("✅ Producteur modifié avec succès!");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la modification: " + e.getMessage());
        }
    }
    
    private static void testSupprimerProducteur() {
        System.out.println("\n=== SUPPRIMER UN PRODUCTEUR ===");
        
        try {
            testProducteurs(); // Afficher la liste
            
            int id = getIntInput("ID du producteur à supprimer: ");
            
            // Vérifier si le producteur existe
            Producteur producteur = producteurDAO.getProducteurById(id);
            if (producteur == null) {
                System.out.println("❌ Producteur non trouvé!");
                return;
            }
            
            // Demander confirmation
            System.out.println("Vous allez supprimer: " + producteur.getNom() + " " + producteur.getPrenom());
            String confirmation = getStringInput("Êtes-vous sûr? (oui/non): ");
            if (confirmation.equalsIgnoreCase("oui")) {
                producteurDAO.deleteProducteur(id);
                System.out.println("✅ Producteur supprimé avec succès!");
            } else {
                System.out.println("Suppression annulée.");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la suppression: " + e.getMessage());
        }
    }
    
    private static void testModifierProduit() {
        System.out.println("\n=== MODIFIER UN PRODUIT ===");
        
        try {
            testProduits(); // Afficher la liste
            
            int id = getIntInput("ID du produit à modifier: ");
            Produit produit = produitDAO.getProduitById(id);
            
            if (produit == null) {
                System.out.println("❌ Produit non trouvé!");
                return;
            }
            
            System.out.println("Produit actuel: " + produit.getNomProduit());
            
            String nouveauNom = getStringInput("Nouveau nom (actuel: " + produit.getNomProduit() + "): ");
            double nouveauPrix = getDoubleInput("Nouveau prix (actuel: " + produit.getPrixUnitaire() + "): ");
            String nouvelleDescription = getStringInput("Nouvelle description (actuel: " + produit.getDescription() + "): ");
            String nouvelleCategorie = getStringInput("Nouvelle catégorie (actuel: " + produit.getCategorie() + "): ");
            int nouveauStock = getIntInput("Nouveau stock (actuel: " + produit.getStock() + "): ");
            String nouveauStatut = getStringInput("Nouveau statut (actuel: " + produit.getStatut() + "): ");
            
            if (!nouveauNom.isEmpty()) produit.setNomProduit(nouveauNom);
            produit.setPrixUnitaire(nouveauPrix);
            if (!nouvelleDescription.isEmpty()) produit.setDescription(nouvelleDescription);
            if (!nouvelleCategorie.isEmpty()) produit.setCategorie(nouvelleCategorie);
            produit.setStock(nouveauStock);
            if (!nouveauStatut.isEmpty()) produit.setStatut(nouveauStatut);
            
            produitDAO.updateProduit(produit);
            System.out.println("✅ Produit modifié avec succès!");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la modification: " + e.getMessage());
        }
    }
    
    private static void testSupprimerProduit() {
        System.out.println("\n=== SUPPRIMER UN PRODUIT ===");
        
        try {
            testProduits(); // Afficher la liste
            
            int id = getIntInput("ID du produit à supprimer: ");
            
            Produit produit = produitDAO.getProduitById(id);
            if (produit == null) {
                System.out.println("❌ Produit non trouvé!");
                return;
            }
            
            System.out.println("Vous allez supprimer: " + produit.getNomProduit());
            String confirmation = getStringInput("Êtes-vous sûr? (oui/non): ");
            if (confirmation.equalsIgnoreCase("oui")) {
                produitDAO.deleteProduit(id);
                System.out.println("✅ Produit supprimé avec succès!");
            } else {
                System.out.println("Suppression annulée.");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la suppression: " + e.getMessage());
        }
    }
    
    private static void testModifierCollecte() {
        System.out.println("\n=== MODIFIER UNE COLLECTE ===");
        
        try {
            testCollectes(); // Afficher la liste
            
            int id = getIntInput("ID de la collecte à modifier: ");
            Collecte collecte = collecteDAO.getCollecteById(id);
            
            if (collecte == null) {
                System.out.println("❌ Collecte non trouvée!");
                return;
            }
            
            System.out.println("Collecte actuelle - Date: " + collecte.getDateCollecte() + ", Quantité: " + collecte.getQuantite());
            
            // Afficher les producteurs
            List<Producteur> producteurs = producteurDAO.getAllProducteurs();
            System.out.println("Producteurs disponibles:");
            for (Producteur p : producteurs) {
                System.out.println(p.getIdProducteur() + " - " + p.getNom() + " " + p.getPrenom());
            }
            
            int nouveauProducteurId = getIntInput("Nouvel ID producteur (actuel: " + collecte.getIdProducteur() + "): ");
            String nouvelleDate = getStringInput("Nouvelle date (YYYY-MM-DD) (actuel: " + collecte.getDateCollecte() + "): ");
            double nouvelleQuantite = getDoubleInput("Nouvelle quantité (actuel: " + collecte.getQuantite() + "): ");
            String nouveauTypeLait = getStringInput("Nouveau type lait (actuel: " + collecte.getType() + "): ");
            String nouvelleQualite = getStringInput("Nouvelle qualité (actuel: " + collecte.getQualite() + "): ");
            String nouveauStatut = getStringInput("Nouveau statut (actuel: " + collecte.getStatut() + "): ");
            
            if (nouveauProducteurId > 0) collecte.setIdProducteur(nouveauProducteurId);
            if (!nouvelleDate.isEmpty()) collecte.setDateCollecte(java.time.LocalDate.parse(nouvelleDate));
            collecte.setQuantite(nouvelleQuantite);
            if (!nouveauTypeLait.isEmpty()) collecte.setType(nouveauTypeLait);
            if (!nouvelleQualite.isEmpty()) collecte.setQualite(nouvelleQualite);
            if (!nouveauStatut.isEmpty()) collecte.setStatut(nouveauStatut);
            
            collecteDAO.updateCollecte(collecte);
            System.out.println("✅ Collecte modifiée avec succès!");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la modification: " + e.getMessage());
        }
    }
    
    private static void testSupprimerCollecte() {
        System.out.println("\n=== SUPPRIMER UNE COLLECTE ===");
        
        try {
            testCollectes(); 
            
            int id = getIntInput("ID de la collecte à supprimer: ");
            
            Collecte collecte = collecteDAO.getCollecteById(id);
            if (collecte == null) {
                System.out.println("❌ Collecte non trouvée!");
                return;
            }
            
            System.out.println("Vous allez supprimer la collecte du: " + collecte.getDateCollecte());
            String confirmation = getStringInput("Êtes-vous sûr? (oui/non): ");
            if (confirmation.equalsIgnoreCase("oui")) {
                collecteDAO.deleteCollecte(id);
                System.out.println("✅ Collecte supprimée avec succès!");
            } else {
                System.out.println("Suppression annulée.");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la suppression: " + e.getMessage());
        }
    }
    
    private static void testModifierClient() {
        System.out.println("\n=== MODIFIER UN CLIENT ===");
        
        try {
            testClients(); // Afficher la liste
            
            int id = getIntInput("ID du client à modifier: ");
            Client client = clientDAO.getClientById(id);
            
            if (client == null) {
                System.out.println("❌ Client non trouvé!");
                return;
            }
            
            System.out.println("Client actuel: " + client.getNom() + " " + client.getPrenom());
            
            String nouveauNom = getStringInput("Nouveau nom (actuel: " + client.getNom() + "): ");
            String nouveauPrenom = getStringInput("Nouveau prénom (actuel: " + client.getPrenom() + "): ");
            String nouvelleAdresse = getStringInput("Nouvelle adresse (actuel: " + client.getAdresse() + "): ");
            String nouveauTelephone = getStringInput("Nouveau téléphone (actuel: " + client.getTelephone() + "): ");
            String nouvelEmail = getStringInput("Nouvel email (actuel: " + client.getEmail() + "): ");
            String nouveauType = getStringInput("Nouveau type (actuel: " + client.getTypeClient() + "): ");
            
            if (!nouveauNom.isEmpty()) client.setNom(nouveauNom);
            if (!nouveauPrenom.isEmpty()) client.setPrenom(nouveauPrenom);
            if (!nouvelleAdresse.isEmpty()) client.setAdresse(nouvelleAdresse);
            if (!nouveauTelephone.isEmpty()) client.setTelephone(nouveauTelephone);
            if (!nouvelEmail.isEmpty()) client.setEmail(nouvelEmail);
            if (!nouveauType.isEmpty()) client.setTypeClient(nouveauType);
            
            clientDAO.updateClient(client);
            System.out.println("✅ Client modifié avec succès!");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la modification: " + e.getMessage());
        }
    }
    
    private static void testSupprimerClient() {
        System.out.println("\n=== SUPPRIMER UN CLIENT ===");
        
        try {
            testClients(); // Afficher la liste
            
            int id = getIntInput("ID du client à supprimer: ");
            
            Client client = clientDAO.getClientById(id);
            if (client == null) {
                System.out.println("❌ Client non trouvé!");
                return;
            }
            
            System.out.println("Vous allez supprimer: " + client.getNom() + " " + client.getPrenom());
            String confirmation = getStringInput("Êtes-vous sûr? (oui/non): ");
            if (confirmation.equalsIgnoreCase("oui")) {
                clientDAO.deleteClient(id);
                System.out.println("✅ Client supprimé avec succès!");
            } else {
                System.out.println("Suppression annulée.");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la suppression: " + e.getMessage());
        }
    }
    
    private static void testRechercheProducteur() {
        System.out.println("\n=== RECHERCHER UN PRODUCTEUR ===");
        
        try {
            int id = getIntInput("ID du producteur à rechercher: ");
            Producteur producteur = producteurDAO.getProducteurById(id);
            
            if (producteur == null) {
                System.out.println("❌ Aucun producteur trouvé avec l'ID: " + id);
            } else {
                System.out.println("\n✅ Producteur trouvé:");
                System.out.println("ID: " + producteur.getIdProducteur());
                System.out.println("Nom: " + producteur.getNom());
                System.out.println("Prénom: " + producteur.getPrenom());
                System.out.println("Adresse: " + producteur.getAdresse());
                System.out.println("Téléphone: " + producteur.getTelephone());
                System.out.println("Quantité totale: " + producteur.getQuantiteTotal());
                System.out.println("Statut: " + producteur.getStatut());
                System.out.println("Date création: " + producteur.getDateCreation().toLocalDate());
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la recherche: " + e.getMessage());
        }
    }
    
    private static void testStatistiques() {
        System.out.println("\n=== STATISTIQUES ===");
        
        try {
            // Statistiques des producteurs
            List<Producteur> producteurs = producteurDAO.getAllProducteurs();
            double totalQuantite = 0;
            for (Producteur p : producteurs) {
                totalQuantite += p.getQuantiteTotal();
            }
            
            // Statistiques des produits
            List<Produit> produits = produitDAO.getAllProduits();
            int totalStock = 0;
            double valeurStock = 0;
            for (Produit p : produits) {
                totalStock += p.getStock();
                valeurStock += p.getPrixUnitaire() * p.getStock();
            }
            
            // Statistiques des commandes
            List<Commande> commandes = commandeDAO.getAllCommandes();
            double chiffreAffaires = 0;
            for (Commande c : commandes) {
                chiffreAffaires += c.getTotal();
            }
            
            // Statistiques des clients
            List<Client> clients = clientDAO.getAllClients();
            
            // Statistiques des collectes
            List<Collecte> collectes = collecteDAO.getAllCollectes();
            double totalCollecte = 0;
            for (Collecte c : collectes) {
                totalCollecte += c.getQuantite();
            }
            
            System.out.println("📊 STATISTIQUES GÉNÉRALES:");
            System.out.println("• Nombre de producteurs: " + producteurs.size());
            System.out.println("• Quantité totale collectée: " + totalQuantite + " L");
            System.out.println("• Nombre de collectes: " + collectes.size());
            System.out.println("• Volume total collecté: " + totalCollecte + " L");
            System.out.println("• Nombre de produits: " + produits.size());
            System.out.println("• Stock total: " + totalStock + " unités");
            System.out.println("• Valeur du stock: " + String.format("%.2f", valeurStock) + " DH");
            System.out.println("• Nombre de clients: " + clients.size());
            System.out.println("• Nombre de commandes: " + commandes.size());
            System.out.println("• Chiffre d'affaires: " + String.format("%.2f", chiffreAffaires) + " DH");
            
            // Top 5 produits par stock
            System.out.println("\n🏆 TOP 5 PRODUITS (STOCK):");
            produits.sort((p1, p2) -> Integer.compare(p2.getStock(), p1.getStock()));
            int limit = Math.min(5, produits.size());
            for (int i = 0; i < limit; i++) {
                Produit p = produits.get(i);
                System.out.println("  • " + p.getNomProduit() + " - " + p.getStock() + " unités");
            }
            
            // Producteurs les plus actifs
            System.out.println("\n🌟 PRODUCTEURS LES PLUS ACTIFS:");
            producteurs.sort((p1, p2) -> Double.compare(p2.getQuantiteTotal(), p1.getQuantiteTotal()));
            limit = Math.min(3, producteurs.size());
            for (int i = 0; i < limit; i++) {
                Producteur p = producteurs.get(i);
                System.out.println("  • " + p.getNom() + " " + p.getPrenom() + " - " + p.getQuantiteTotal() + " L");
            }
                
        } catch (SQLException e) {
            System.err.println("Erreur lors du calcul des statistiques: " + e.getMessage());
        }
    }
    
    // Méthodes utilitaires pour la saisie
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre valide!");
            }
        }
    }
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre décimal valide!");
            }
        }
    }
}