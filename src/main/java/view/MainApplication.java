
package view;


import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Alert.AlertType;
import dao.ProducteurDAO;
import dao.ProduitDAO;
import dao.CollecteDAO;
import dao.ClientDAO;
import dao.CommandeDAO;
import model.Producteur;
import model.Produit;
import model.Collecte;
import model.Client;
import model.Commande;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class MainApplication extends Application {
    
    private TableView<Producteur> producteurTable = new TableView<>();
    private TableView<Produit> produitTable = new TableView<>();
    private TableView<Collecte> collecteTable = new TableView<>();
    private TableView<Client> clientTable = new TableView<>();
    private TableView<Commande> commandeTable = new TableView<>();
    
    private ObservableList<Producteur> producteurData = FXCollections.observableArrayList();
    private ObservableList<Produit> produitData = FXCollections.observableArrayList();
    private ObservableList<Collecte> collecteData = FXCollections.observableArrayList();
    private ObservableList<Client> clientData = FXCollections.observableArrayList();
    private ObservableList<Commande> commandeData = FXCollections.observableArrayList();
    
    private ProducteurDAO producteurDAO = new ProducteurDAO();
    private ProduitDAO produitDAO = new ProduitDAO();
    private CollecteDAO collecteDAO = new CollecteDAO();
    private ClientDAO clientDAO = new ClientDAO();
    private CommandeDAO commandeDAO = new CommandeDAO();
    
    public static void main(String[] args) {
        launch(args);
    }
    
    @Override
    public void start(Stage primaryStage) {
        try {
            primaryStage.setTitle("Système de Gestion Argan - PostgreSQL");
            
            // Créer les onglets
            TabPane tabPane = new TabPane();
            
            // Onglet Producteurs
            Tab producteurTab = new Tab("Producteurs");
            producteurTab.setContent(createProducteurTab()); 
            producteurTab.setClosable(false);
            
            // Onglet Produits
            Tab produitTab = new Tab("Produits");
            produitTab.setContent(createProduitTab());
            produitTab.setClosable(false);
            
            // Onglet Collectes
            Tab collecteTab = new Tab("Collectes");
            collecteTab.setContent(createCollecteTab());
            collecteTab.setClosable(false);
            
            // Onglet Clients
            Tab clientTab = new Tab("Clients");
            clientTab.setContent(createClientTab());
            clientTab.setClosable(false);
            
            // Onglet Commandes
            Tab commandeTab = new Tab("Commandes");
            commandeTab.setContent(createCommandeTab());
            commandeTab.setClosable(false);
            
            tabPane.getTabs().addAll(producteurTab, produitTab, collecteTab, clientTab, commandeTab);
            
            // Charger les données initiales
            loadProducteurData();
            loadProduitData();
            loadCollecteData();
            loadClientData();
            loadCommandeData();
            
            Scene scene = new Scene(tabPane, 1200, 700);
            
            // CSS
            try {
                scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
            } catch (Exception e) {
                System.out.println("CSS non chargé: " + e.getMessage());
            }
            
            primaryStage.setScene(scene);
            primaryStage.show();
            
        } catch (Exception e) {
            showAlert("Erreur", "Erreur au démarrage: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // ==================== ONGLET PRODUCTEURS ====================
    private VBox createProducteurTab() {
        // Table des producteurs
        TableColumn<Producteur, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("idProducteur"));
        idCol.setPrefWidth(50);
        
        TableColumn<Producteur, String> nomCol = new TableColumn<>("Nom");
        nomCol.setCellValueFactory(new PropertyValueFactory<>("nom"));
        nomCol.setPrefWidth(120);
        
        TableColumn<Producteur, String> prenomCol = new TableColumn<>("Prénom");
        prenomCol.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        prenomCol.setPrefWidth(120);
        
        TableColumn<Producteur, String> telephoneCol = new TableColumn<>("Téléphone");
        telephoneCol.setCellValueFactory(new PropertyValueFactory<>("telephone"));
        telephoneCol.setPrefWidth(120);
        
        TableColumn<Producteur, Double> quantiteCol = new TableColumn<>("Quantité Total");
        quantiteCol.setCellValueFactory(new PropertyValueFactory<>("quantiteTotal"));
        quantiteCol.setPrefWidth(100);
        
        TableColumn<Producteur, String> statutCol = new TableColumn<>("Statut");
        statutCol.setCellValueFactory(new PropertyValueFactory<>("statut"));
        statutCol.setPrefWidth(80);
        
        producteurTable.getColumns().addAll(idCol, nomCol, prenomCol, telephoneCol, quantiteCol, statutCol);
        producteurTable.setItems(producteurData);
        
        // Boutons
        Button refreshBtn = new Button("Actualiser");
        refreshBtn.setOnAction(e -> loadProducteurData());
        
        Button addBtn = new Button("Ajouter Producteur");
        addBtn.setOnAction(e -> showAddProducteurDialog());
        
        Button editBtn = new Button("Modifier");
        editBtn.setOnAction(e -> showEditProducteurDialog());
        
        Button deleteBtn = new Button("Supprimer");
        deleteBtn.setOnAction(e -> deleteProducteur());
        
        HBox buttonBox = new HBox(10, refreshBtn, addBtn, editBtn, deleteBtn);
        buttonBox.setPadding(new Insets(10));
        
        VBox vbox = new VBox(10, buttonBox, producteurTable);
        vbox.setPadding(new Insets(10));
        
        return vbox;
    }
    
    private void showAddProducteurDialog() {
        Dialog<Producteur> dialog = new Dialog<>();
        dialog.setTitle("Ajouter un Producteur");
        dialog.setHeaderText("Nouveau Producteur");
        
        // Créer les champs
        TextField nomField = new TextField();
        nomField.setPromptText("Nom");
        
        TextField prenomField = new TextField();
        prenomField.setPromptText("Prénom");
        
        TextField adresseField = new TextField();
        adresseField.setPromptText("Adresse");
        
        TextField telephoneField = new TextField();
        telephoneField.setPromptText("Téléphone");
        
        TextField quantiteField = new TextField();
        quantiteField.setPromptText("0.0");
        
        // Layout
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        
        grid.add(new Label("Nom:"), 0, 0);
        grid.add(nomField, 1, 0);
        grid.add(new Label("Prénom:"), 0, 1);
        grid.add(prenomField, 1, 1);
        grid.add(new Label("Adresse:"), 0, 2);
        grid.add(adresseField, 1, 2);
        grid.add(new Label("Téléphone:"), 0, 3);
        grid.add(telephoneField, 1, 3);
        grid.add(new Label("Quantité totale:"), 0, 4);
        grid.add(quantiteField, 1, 4);
        
        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        
        // Validation
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == ButtonType.OK) {
                try {
                    String nom = nomField.getText().trim();
                    String prenom = prenomField.getText().trim();
                    String adresse = adresseField.getText().trim();
                    String telephone = telephoneField.getText().trim();
                    double quantite = Double.parseDouble(quantiteField.getText().trim());
                    
                    if (nom.isEmpty() || prenom.isEmpty() || adresse.isEmpty() || telephone.isEmpty()) {
                        showAlert("Erreur", "Tous les champs doivent être remplis");
                        return null;
                    }
                    
                    return new Producteur(0, nom, prenom, adresse, telephone, quantite, null, "actif");
                    
                } catch (NumberFormatException e) {
                    showAlert("Erreur", "Veuillez entrer une quantité valide");
                    return null;
                }
            }
            return null;
        });
        
        Optional<Producteur> result = dialog.showAndWait();
        result.ifPresent(producteur -> {
            try {
                producteurDAO.addProducteur(producteur);
                loadProducteurData();
                showAlert("Succès", "Producteur ajouté avec succès!");
            } catch (SQLException e) {
                showAlert("Erreur", "Erreur lors de l'ajout: " + e.getMessage());
            }
        });
    }
    
    private void showEditProducteurDialog() {
        Producteur selected = producteurTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner un producteur à modifier");
            return;
        }
        
        Dialog<Producteur> dialog = new Dialog<>();
        dialog.setTitle("Modifier le Producteur");
        dialog.setHeaderText("Modification de " + selected.getNom() + " " + selected.getPrenom());
        
        // Créer les champs avec les valeurs actuelles
        TextField nomField = new TextField(selected.getNom());
        TextField prenomField = new TextField(selected.getPrenom());
        TextField adresseField = new TextField(selected.getAdresse());
        TextField telephoneField = new TextField(selected.getTelephone());
        TextField quantiteField = new TextField(String.valueOf(selected.getQuantiteTotal()));
        TextField statutField = new TextField(selected.getStatut());
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        
        grid.add(new Label("Nom:"), 0, 0);
        grid.add(nomField, 1, 0);
        grid.add(new Label("Prénom:"), 0, 1);
        grid.add(prenomField, 1, 1);
        grid.add(new Label("Adresse:"), 0, 2);
        grid.add(adresseField, 1, 2);
        grid.add(new Label("Téléphone:"), 0, 3);
        grid.add(telephoneField, 1, 3);
        grid.add(new Label("Quantité totale:"), 0, 4);
        grid.add(quantiteField, 1, 4);
        grid.add(new Label("Statut:"), 0, 5);
        grid.add(statutField, 1, 5);
        
        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == ButtonType.OK) {
                try {
                    selected.setNom(nomField.getText().trim());
                    selected.setPrenom(prenomField.getText().trim());
                    selected.setAdresse(adresseField.getText().trim());
                    selected.setTelephone(telephoneField.getText().trim());
                    selected.setQuantiteTotal(Double.parseDouble(quantiteField.getText().trim()));
                    selected.setStatut(statutField.getText().trim());
                    return selected;
                } catch (NumberFormatException e) {
                    showAlert("Erreur", "Veuillez entrer une quantité valide");
                    return null;
                }
            }
            return null;
        });
        
        Optional<Producteur> result = dialog.showAndWait();
        result.ifPresent(producteur -> {
            try {
                producteurDAO.updateProducteur(producteur);
                loadProducteurData();
                showAlert("Succès", "Producteur modifié avec succès!");
            } catch (SQLException e) {
                showAlert("Erreur", "Erreur lors de la modification: " + e.getMessage());
            }
        });
    }
    
    private void deleteProducteur() {
        Producteur selected = producteurTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner un producteur à supprimer");
            return;
        }
        
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation de suppression");
        confirmation.setHeaderText("Supprimer le producteur");
        confirmation.setContentText("Êtes-vous sûr de vouloir supprimer " + selected.getNom() + " " + selected.getPrenom() + "?");
        
        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    producteurDAO.deleteProducteur(selected.getIdProducteur());
                    loadProducteurData();
                    showAlert("Succès", "Producteur supprimé avec succès!");
                } catch (SQLException e) {
                    showAlert("Erreur", "Erreur lors de la suppression: " + e.getMessage());
                }
            }
        });
    }
    
    // ==================== ONGLET PRODUITS ====================
    private VBox createProduitTab() {
        // Table des produits
        TableColumn<Produit, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("idProduit"));
        idCol.setPrefWidth(50);
        
        TableColumn<Produit, String> nomCol = new TableColumn<>("Nom Produit");
        nomCol.setCellValueFactory(new PropertyValueFactory<>("nomProduit"));
        nomCol.setPrefWidth(200);
        
        TableColumn<Produit, Double> prixCol = new TableColumn<>("Prix Unitaire");
        prixCol.setCellValueFactory(new PropertyValueFactory<>("prixUnitaire"));
        prixCol.setPrefWidth(100);
        
        TableColumn<Produit, String> categorieCol = new TableColumn<>("Catégorie");
        categorieCol.setCellValueFactory(new PropertyValueFactory<>("categorie"));
        categorieCol.setPrefWidth(120);
        
        TableColumn<Produit, Integer> stockCol = new TableColumn<>("Stock");
        stockCol.setCellValueFactory(new PropertyValueFactory<>("stock"));
        stockCol.setPrefWidth(80);
        
        TableColumn<Produit, String> statutCol = new TableColumn<>("Statut");
        statutCol.setCellValueFactory(new PropertyValueFactory<>("statut"));
        statutCol.setPrefWidth(100);
        
        produitTable.getColumns().addAll(idCol, nomCol, prixCol, categorieCol, stockCol, statutCol);
        produitTable.setItems(produitData);
        
        Button refreshBtn = new Button("Actualiser Produits");
        refreshBtn.setOnAction(e -> loadProduitData());
        
        Button addBtn = new Button("Ajouter Produit");
        addBtn.setOnAction(e -> showAddProduitDialog());
        
        Button editBtn = new Button("Modifier Produit");
        editBtn.setOnAction(e -> showEditProduitDialog());
        
        Button deleteBtn = new Button("Supprimer Produit");
        deleteBtn.setOnAction(e -> deleteProduit());
        
        HBox buttonBox = new HBox(10, refreshBtn, addBtn, editBtn, deleteBtn);
        buttonBox.setPadding(new Insets(10));
        
        VBox vbox = new VBox(10, buttonBox, produitTable);
        vbox.setPadding(new Insets(10));
        
        return vbox;
    }
    
    private void showAddProduitDialog() {
        Dialog<Produit> dialog = new Dialog<>();
        dialog.setTitle("Ajouter un Produit");
        dialog.setHeaderText("Nouveau Produit");
        
        TextField nomField = new TextField();
        TextField prixField = new TextField();
        TextArea descriptionArea = new TextArea();
        descriptionArea.setPrefRowCount(3);
        TextField categorieField = new TextField();
        TextField stockField = new TextField();
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        
        grid.add(new Label("Nom produit:"), 0, 0);
        grid.add(nomField, 1, 0);
        grid.add(new Label("Prix unitaire:"), 0, 1);
        grid.add(prixField, 1, 1);
        grid.add(new Label("Description:"), 0, 2);
        grid.add(descriptionArea, 1, 2);
        grid.add(new Label("Catégorie:"), 0, 3);
        grid.add(categorieField, 1, 3);
        grid.add(new Label("Stock:"), 0, 4);
        grid.add(stockField, 1, 4);
        
        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == ButtonType.OK) {
                try {
                    String nom = nomField.getText().trim();
                    double prix = Double.parseDouble(prixField.getText().trim());
                    String description = descriptionArea.getText().trim();
                    String categorie = categorieField.getText().trim();
                    int stock = Integer.parseInt(stockField.getText().trim());
                    
                    if (nom.isEmpty()) {
                        showAlert("Erreur", "Le nom du produit est obligatoire");
                        return null;
                    }
                    
                    return new Produit(0, nom, prix, description, categorie, stock, "disponible", null);
                    
                } catch (NumberFormatException e) {
                    showAlert("Erreur", "Veuillez entrer des valeurs numériques valides pour le prix et le stock");
                    return null;
                }
            }
            return null;
        });
        
        Optional<Produit> result = dialog.showAndWait();
        result.ifPresent(produit -> {
            try {
                produitDAO.addProduit(produit);
                loadProduitData();
                showAlert("Succès", "Produit ajouté avec succès!");
            } catch (SQLException e) {
                showAlert("Erreur", "Erreur lors de l'ajout: " + e.getMessage());
            }
        });
    }
    
    private void showEditProduitDialog() {
        Produit selected = produitTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner un produit à modifier");
            return;
        }
        
        Dialog<Produit> dialog = new Dialog<>();
        dialog.setTitle("Modifier le Produit");
        dialog.setHeaderText("Modification de " + selected.getNomProduit());
        
        // Créer les champs avec les valeurs actuelles
        TextField nomField = new TextField(selected.getNomProduit());
        TextField prixField = new TextField(String.valueOf(selected.getPrixUnitaire()));
        TextArea descriptionArea = new TextArea(selected.getDescription());
        descriptionArea.setPrefRowCount(3);
        TextField categorieField = new TextField(selected.getCategorie());
        TextField stockField = new TextField(String.valueOf(selected.getStock()));
        
        ComboBox<String> statutCombo = new ComboBox<>();
        statutCombo.getItems().addAll("disponible", "rupture", "archivé");
        statutCombo.setValue(selected.getStatut());
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        
        grid.add(new Label("Nom produit:"), 0, 0);
        grid.add(nomField, 1, 0);
        grid.add(new Label("Prix unitaire:"), 0, 1);
        grid.add(prixField, 1, 1);
        grid.add(new Label("Description:"), 0, 2);
        grid.add(descriptionArea, 1, 2);
        grid.add(new Label("Catégorie:"), 0, 3);
        grid.add(categorieField, 1, 3);
        grid.add(new Label("Stock:"), 0, 4);
        grid.add(stockField, 1, 4);
        grid.add(new Label("Statut:"), 0, 5);
        grid.add(statutCombo, 1, 5);
        
        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == ButtonType.OK) {
                try {
                    String nom = nomField.getText().trim();
                    double prix = Double.parseDouble(prixField.getText().trim());
                    String description = descriptionArea.getText().trim();
                    String categorie = categorieField.getText().trim();
                    int stock = Integer.parseInt(stockField.getText().trim());
                    String statut = statutCombo.getValue();
                    
                    if (nom.isEmpty()) {
                        showAlert("Erreur", "Le nom du produit est obligatoire");
                        return null;
                    }
                    
                    if (stock < 0) {
                        showAlert("Erreur", "Le stock ne peut pas être négatif");
                        return null;
                    }
                    
                    if (prix < 0) {
                        showAlert("Erreur", "Le prix ne peut pas être négatif");
                        return null;
                    }
                    
                    // Mettre à jour le produit sélectionné
                    selected.setNomProduit(nom);
                    selected.setPrixUnitaire(prix);
                    selected.setDescription(description);
                    selected.setCategorie(categorie);
                    selected.setStock(stock);
                    selected.setStatut(statut);
                    
                    return selected;
                    
                } catch (NumberFormatException e) {
                    showAlert("Erreur", "Veuillez entrer des valeurs numériques valides pour le prix et le stock");
                    return null;
                }
            }
            return null;
        });
        
        Optional<Produit> result = dialog.showAndWait();
        result.ifPresent(produit -> {
            try {
                produitDAO.updateProduit(produit);
                loadProduitData();
                showAlert("Succès", "Produit modifié avec succès!");
            } catch (SQLException e) {
                showAlert("Erreur", "Erreur lors de la modification: " + e.getMessage());
            }
        });
    }
    
    private void deleteProduit() {
        Produit selected = produitTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner un produit à supprimer");
            return;
        }
        
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation de suppression");
        confirmation.setHeaderText("Supprimer le produit");
        confirmation.setContentText("Êtes-vous sûr de vouloir supprimer " + selected.getNomProduit() + "?");
        
        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    produitDAO.deleteProduit(selected.getIdProduit());
                    loadProduitData();
                    showAlert("Succès", "Produit supprimé avec succès!");
                } catch (SQLException e) {
                    showAlert("Erreur", "Erreur lors de la suppression: " + e.getMessage());
                }
            }
        });
    }
    
    // ==================== ONGLET COLLECTES ====================
    private VBox createCollecteTab() {
        // Table des collectes
        TableColumn<Collecte, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("idCollecte"));
        idCol.setPrefWidth(50);
        
        TableColumn<Collecte, Integer> producteurCol = new TableColumn<>("ID Producteur");
        producteurCol.setCellValueFactory(new PropertyValueFactory<>("idProducteur"));
        producteurCol.setPrefWidth(100);
        
        TableColumn<Collecte, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("dateCollecte"));
        dateCol.setPrefWidth(100);
        
        TableColumn<Collecte, Double> quantiteCol = new TableColumn<>("Quantité");
        quantiteCol.setCellValueFactory(new PropertyValueFactory<>("quantite"));
        quantiteCol.setPrefWidth(80);
        
        TableColumn<Collecte, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        typeCol.setPrefWidth(120);
        
        TableColumn<Collecte, String> qualiteCol = new TableColumn<>("Qualité");
        qualiteCol.setCellValueFactory(new PropertyValueFactory<>("qualite"));
        qualiteCol.setPrefWidth(100);
        
        TableColumn<Collecte, String> statutCol = new TableColumn<>("Statut");
        statutCol.setCellValueFactory(new PropertyValueFactory<>("statut"));
        statutCol.setPrefWidth(80);
        
        collecteTable.getColumns().addAll(idCol, producteurCol, dateCol, quantiteCol, typeCol, qualiteCol, statutCol);
        collecteTable.setItems(collecteData);
        
        Button refreshBtn = new Button("Actualiser Collectes");
        refreshBtn.setOnAction(e -> loadCollecteData());
        
        Button addBtn = new Button("Ajouter Collecte");
        addBtn.setOnAction(e -> showAddCollecteDialog());
        
        Button editBtn = new Button("Modifier Collecte");
        editBtn.setOnAction(e -> showEditCollecteDialog());
        
        Button deleteBtn = new Button("Supprimer Collecte");
        deleteBtn.setOnAction(e -> deleteCollecte());
        
        HBox buttonBox = new HBox(10, refreshBtn, addBtn, editBtn, deleteBtn);
        buttonBox.setPadding(new Insets(10));
        
        VBox vbox = new VBox(10, buttonBox, collecteTable);
        vbox.setPadding(new Insets(10));
        
        return vbox;
    }
    
    private void showAddCollecteDialog() {
        Dialog<Collecte> dialog = new Dialog<>();
        dialog.setTitle("Ajouter une Collecte");
        dialog.setHeaderText("Nouvelle Collecte");
        
        try {
            // Charger la liste des producteurs
            List<Producteur> producteurs = producteurDAO.getAllProducteurs();
            if (producteurs.isEmpty()) {
                showAlert("Erreur", "Aucun producteur disponible. Ajoutez d'abord un producteur.");
                return;
            }
            
            // ComboBox pour les producteurs
            ComboBox<String> producteurCombo = new ComboBox<>();
            for (Producteur p : producteurs) {
                producteurCombo.getItems().add(p.getIdProducteur() + " - " + p.getNom() + " " + p.getPrenom());
            }
            producteurCombo.setPromptText("Sélectionnez un producteur");
            
            DatePicker datePicker = new DatePicker(LocalDate.now());
            TextField quantiteField = new TextField();
            
            // Type général au Collect
            ComboBox<String> typeCombo = new ComboBox<>();
            typeCombo.getItems().addAll("Argan Frais", "Autre");
            typeCombo.setPromptText("Sélectionnez le type");
            
            ComboBox<String> qualiteCombo = new ComboBox<>();
            qualiteCombo.getItems().addAll("excellente", "bonne", "moyenne", "mauvaise");
            qualiteCombo.setPromptText("Sélectionnez la qualité");
            
            GridPane grid = new GridPane();
            grid.setHgap(10);
            grid.setVgap(10);
            grid.setPadding(new Insets(20, 150, 10, 10));
            
            grid.add(new Label("Producteur:"), 0, 0);
            grid.add(producteurCombo, 1, 0);
            grid.add(new Label("Date:"), 0, 1);
            grid.add(datePicker, 1, 1);
            grid.add(new Label("Quantité (L):"), 0, 2);
            grid.add(quantiteField, 1, 2);
            grid.add(new Label("Type:"), 0, 3);
            grid.add(typeCombo, 1, 3);
            grid.add(new Label("Qualité:"), 0, 4);
            grid.add(qualiteCombo, 1, 4);
            
            dialog.getDialogPane().setContent(grid);
            dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
            
            dialog.setResultConverter(dialogButton -> {
                if (dialogButton == ButtonType.OK) {
                    try {
                        if (producteurCombo.getValue() == null || datePicker.getValue() == null || 
                            quantiteField.getText().isEmpty() || typeCombo.getValue() == null || 
                            qualiteCombo.getValue() == null) {
                            showAlert("Erreur", "Tous les champs doivent être remplis");
                            return null;
                        }
                        
                        int producteurId = Integer.parseInt(producteurCombo.getValue().split(" - ")[0]);
                        double quantite = Double.parseDouble(quantiteField.getText().trim());
                        String type = typeCombo.getValue();
                        String qualite = qualiteCombo.getValue();
                        
                        return new Collecte(0, producteurId, datePicker.getValue(), quantite, 
                                          type, qualite, "validée", null);
                        
                    } catch (NumberFormatException e) {
                        showAlert("Erreur", "Veuillez entrer une quantité valide");
                        return null;
                    }
                }
                return null;
            });
            
            Optional<Collecte> result = dialog.showAndWait();
            result.ifPresent(collecte -> {
                try {
                    collecteDAO.addCollecte(collecte);
                    loadCollecteData();
                    showAlert("Succès", "Collecte ajoutée avec succès!");
                } catch (SQLException e) {
                    showAlert("Erreur", "Erreur lors de l'ajout: " + e.getMessage());
                }
            });
            
        } catch (SQLException e) {
            showAlert("Erreur", "Erreur lors du chargement des producteurs: " + e.getMessage());
        }
    }
    
    private void showEditCollecteDialog() {
        Collecte selected = collecteTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner une collecte à modifier");
            return;
        }
        
        Dialog<Collecte> dialog = new Dialog<>();
        dialog.setTitle("Modifier la Collecte");
        dialog.setHeaderText("Modification de la collecte du " + selected.getDateCollecte());
        
        try {
            // Charger la liste des producteurs
            List<Producteur> producteurs = producteurDAO.getAllProducteurs();
            
            // ComboBox pour les producteurs
            ComboBox<String> producteurCombo = new ComboBox<>();
            for (Producteur p : producteurs) {
                producteurCombo.getItems().add(p.getIdProducteur() + " - " + p.getNom() + " " + p.getPrenom());
            }
            producteurCombo.setValue(selected.getIdProducteur() + " - [Producteur]");
            
            DatePicker datePicker = new DatePicker(selected.getDateCollecte());
            TextField quantiteField = new TextField(String.valueOf(selected.getQuantite()));
            
            ComboBox<String> typeCombo = new ComboBox<>();
            typeCombo.getItems().addAll("Lait Frais", "Lait Fermenté", "Lait de Chèvre", "Lait de Vache", "Autre");
            typeCombo.setValue(selected.getType());
            
            ComboBox<String> qualiteCombo = new ComboBox<>();
            qualiteCombo.getItems().addAll("excellente", "bonne", "moyenne", "mauvaise");
            qualiteCombo.setValue(selected.getQualite());
            
            ComboBox<String> statutCombo = new ComboBox<>();
            statutCombo.getItems().addAll("validée", "en_attente", "annulée");
            statutCombo.setValue(selected.getStatut());
            
            GridPane grid = new GridPane();
            grid.setHgap(10);
            grid.setVgap(10);
            grid.setPadding(new Insets(20, 150, 10, 10));
            
            grid.add(new Label("Producteur:"), 0, 0);
            grid.add(producteurCombo, 1, 0);
            grid.add(new Label("Date:"), 0, 1);
            grid.add(datePicker, 1, 1);
            grid.add(new Label("Quantité (L):"), 0, 2);
            grid.add(quantiteField, 1, 2);
            grid.add(new Label("Type:"), 0, 3);
            grid.add(typeCombo, 1, 3);
            grid.add(new Label("Qualité:"), 0, 4);
            grid.add(qualiteCombo, 1, 4);
            grid.add(new Label("Statut:"), 0, 5);
            grid.add(statutCombo, 1, 5);
            
            dialog.getDialogPane().setContent(grid);
            dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
            
            dialog.setResultConverter(dialogButton -> {
                if (dialogButton == ButtonType.OK) {
                    try {
                        if (producteurCombo.getValue() == null || datePicker.getValue() == null || 
                            quantiteField.getText().isEmpty() || typeCombo.getValue() == null || 
                            qualiteCombo.getValue() == null) {
                            showAlert("Erreur", "Tous les champs doivent être remplis");
                            return null;
                        }
                        
                        int producteurId = Integer.parseInt(producteurCombo.getValue().split(" - ")[0]);
                        double quantite = Double.parseDouble(quantiteField.getText().trim());
                        String type = typeCombo.getValue();
                        String qualite = qualiteCombo.getValue();
                        String statut = statutCombo.getValue();
                        
                        selected.setIdProducteur(producteurId);
                        selected.setDateCollecte(datePicker.getValue());
                        selected.setQuantite(quantite);
                        selected.setType(type);
                        selected.setQualite(qualite);
                        selected.setStatut(statut);
                        
                        return selected;
                        
                    } catch (NumberFormatException e) {
                        showAlert("Erreur", "Veuillez entrer une quantité valide");
                        return null;
                    }
                }
                return null;
            });
            
            Optional<Collecte> result = dialog.showAndWait();
            result.ifPresent(collecte -> {
                try {
                    collecteDAO.updateCollecte(collecte);
                    loadCollecteData();
                    showAlert("Succès", "Collecte modifiée avec succès!");
                } catch (SQLException e) {
                    showAlert("Erreur", "Erreur lors de la modification: " + e.getMessage());
                }
            });
            
        } catch (SQLException e) {
            showAlert("Erreur", "Erreur lors du chargement des producteurs: " + e.getMessage());
        }
    }
    
    private void deleteCollecte() {
        Collecte selected = collecteTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner une collecte à supprimer");
            return;
        }
        
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation de suppression");
        confirmation.setHeaderText("Supprimer la collecte");
        confirmation.setContentText("Êtes-vous sûr de vouloir supprimer la collecte du " + selected.getDateCollecte() + "?");
        
        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    collecteDAO.deleteCollecte(selected.getIdCollecte());
                    loadCollecteData();
                    showAlert("Succès", "Collecte supprimée avec succès!");
                } catch (SQLException e) {
                    showAlert("Erreur", "Erreur lors de la suppression: " + e.getMessage());
                }
            }
        });
    }
    
    // ==================== ONGLET CLIENTS ====================
    private VBox createClientTab() {
        // Table des clients
        TableColumn<Client, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("idClient"));
        idCol.setPrefWidth(50);
        
        TableColumn<Client, String> nomCol = new TableColumn<>("Nom");
        nomCol.setCellValueFactory(new PropertyValueFactory<>("nom"));
        nomCol.setPrefWidth(120);
        
        TableColumn<Client, String> prenomCol = new TableColumn<>("Prénom");
        prenomCol.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        prenomCol.setPrefWidth(120);
        
        TableColumn<Client, String> telephoneCol = new TableColumn<>("Téléphone");
        telephoneCol.setCellValueFactory(new PropertyValueFactory<>("telephone"));
        telephoneCol.setPrefWidth(120);
        
        TableColumn<Client, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        emailCol.setPrefWidth(150);
        
        TableColumn<Client, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("typeClient"));
        typeCol.setPrefWidth(100);
        
        TableColumn<Client, String> dateCol = new TableColumn<>("Date Inscription");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("dateInscription"));
        dateCol.setPrefWidth(120);
        
        clientTable.getColumns().addAll(idCol, nomCol, prenomCol, telephoneCol, emailCol, typeCol, dateCol);
        clientTable.setItems(clientData);
        
        // Boutons
        Button refreshBtn = new Button("Actualiser Clients");
        refreshBtn.setOnAction(e -> loadClientData());
        
        Button addBtn = new Button("Ajouter Client");
        addBtn.setOnAction(e -> showAddClientDialog());
        
        Button editBtn = new Button("Modifier Client");
        editBtn.setOnAction(e -> showEditClientDialog());
        
        Button deleteBtn = new Button("Supprimer Client");
        deleteBtn.setOnAction(e -> deleteClient());
        
        HBox buttonBox = new HBox(10, refreshBtn, addBtn, editBtn, deleteBtn);
        buttonBox.setPadding(new Insets(10));
        
        VBox vbox = new VBox(10, buttonBox, clientTable);
        vbox.setPadding(new Insets(10));
        
        return vbox;
    }
    
    private void showAddClientDialog() {
        Dialog<Client> dialog = new Dialog<>();
        dialog.setTitle("Ajouter un Client");
        dialog.setHeaderText("Nouveau Client");
        
        TextField nomField = new TextField();
        TextField prenomField = new TextField();
        TextField adresseField = new TextField();
        TextField telephoneField = new TextField();
        TextField emailField = new TextField();
        ComboBox<String> typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll("particulier", "entreprise", "revendeur");
        typeCombo.setValue("particulier");
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        
        grid.add(new Label("Nom:"), 0, 0);
        grid.add(nomField, 1, 0);
        grid.add(new Label("Prénom:"), 0, 1);
        grid.add(prenomField, 1, 1);
        grid.add(new Label("Adresse:"), 0, 2);
        grid.add(adresseField, 1, 2);
        grid.add(new Label("Téléphone:"), 0, 3);
        grid.add(telephoneField, 1, 3);
        grid.add(new Label("Email:"), 0, 4);
        grid.add(emailField, 1, 4);
        grid.add(new Label("Type:"), 0, 5);
        grid.add(typeCombo, 1, 5);
        
        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == ButtonType.OK) {
                String nom = nomField.getText().trim();
                String prenom = prenomField.getText().trim();
                String adresse = adresseField.getText().trim();
                String telephone = telephoneField.getText().trim();
                String email = emailField.getText().trim();
                String type = typeCombo.getValue();
                
                if (nom.isEmpty() || prenom.isEmpty() || telephone.isEmpty()) {
                    showAlert("Erreur", "Nom, prénom et téléphone sont obligatoires");
                    return null;
                }
                
                return new Client(0, nom, prenom, adresse, telephone, email, type, java.time.LocalDate.now());
            }
            return null;
        });
        
        Optional<Client> result = dialog.showAndWait();
        result.ifPresent(client -> {
            try {
                clientDAO.addClient(client);
                loadClientData();
                showAlert("Succès", "Client ajouté avec succès!");
            } catch (SQLException e) {
                showAlert("Erreur", "Erreur lors de l'ajout: " + e.getMessage());
            }
        });
    }
    
    private void showEditClientDialog() {
        Client selected = clientTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner un client à modifier");
            return;
        }
        
        // Implémentation similaire à showEditProducteurDialog
        showAlert("Info", "Fonction de modification de client à implémenter");
    }
    
    private void deleteClient() {
        Client selected = clientTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner un client à supprimer");
            return;
        }
        
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation de suppression");
        confirmation.setHeaderText("Supprimer le client");
        confirmation.setContentText("Êtes-vous sûr de vouloir supprimer " + selected.getNom() + " " + selected.getPrenom() + "?");
        
        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    clientDAO.deleteClient(selected.getIdClient());
                    loadClientData();
                    showAlert("Succès", "Client supprimé avec succès!");
                } catch (SQLException e) {
                    showAlert("Erreur", "Erreur lors de la suppression: " + e.getMessage());
                }
            }
        });
    }
    
    // ==================== ONGLET COMMANDES ====================
    private VBox createCommandeTab() {
        // Table des commandes
        TableColumn<Commande, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("idCommande"));
        idCol.setPrefWidth(50);
        
        TableColumn<Commande, Integer> clientCol = new TableColumn<>("ID Client");
        clientCol.setCellValueFactory(new PropertyValueFactory<>("idClient"));
        clientCol.setPrefWidth(80);
        
        TableColumn<Commande, String> dateCol = new TableColumn<>("Date Commande");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("dateCommande"));
        dateCol.setPrefWidth(150);
        
        TableColumn<Commande, Double> totalCol = new TableColumn<>("Total");
        totalCol.setCellValueFactory(new PropertyValueFactory<>("total"));
        totalCol.setPrefWidth(100);
        
        TableColumn<Commande, String> statutCol = new TableColumn<>("Statut");
        statutCol.setCellValueFactory(new PropertyValueFactory<>("statut"));
        statutCol.setPrefWidth(120);
        
        TableColumn<Commande, String> paiementCol = new TableColumn<>("Paiement");
        paiementCol.setCellValueFactory(new PropertyValueFactory<>("modePaiement"));
        paiementCol.setPrefWidth(100);
        
        commandeTable.getColumns().addAll(idCol, clientCol, dateCol, totalCol, statutCol, paiementCol);
        commandeTable.setItems(commandeData);
        
        // Boutons
        Button refreshBtn = new Button("Actualiser Commandes");
        refreshBtn.setOnAction(e -> loadCommandeData());
        
        Button addBtn = new Button("Nouvelle Commande");
        addBtn.setOnAction(e -> showNouvelleCommandeDialog());
        
        Button detailBtn = new Button("Voir Détails");
        detailBtn.setOnAction(e -> showDetailCommande());
        
        Button statutBtn = new Button("Changer Statut");
        statutBtn.setOnAction(e -> changerStatutCommande());
        
        HBox buttonBox = new HBox(10, refreshBtn, addBtn, detailBtn, statutBtn);
        buttonBox.setPadding(new Insets(10));
        
        VBox vbox = new VBox(10, buttonBox, commandeTable);
        vbox.setPadding(new Insets(10));
        
        return vbox;
    }
    
    private void showNouvelleCommandeDialog() {
        // Dialogue complexe pour créer une nouvelle commande
        // Avec sélection client, produits, quantités, etc.
        showAlert("Info", "Fonction de création de commande à implémenter");
    }
    
    private void showDetailCommande() {
        Commande selected = commandeTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner une commande");
            return;
        }
        
        // Afficher les détails de la commande (lignes de commande)
        showAlert("Détails Commande", "Détails de la commande #" + selected.getIdCommande());
    }
    
    private void changerStatutCommande() {
        Commande selected = commandeTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner une commande");
            return;
        }
        
        ChoiceDialog<String> dialog = new ChoiceDialog<>(selected.getStatut(), 
            "en_attente", "confirmée", "en_preparation", "livrée", "annulée");
        dialog.setTitle("Changer Statut");
        dialog.setHeaderText("Changer le statut de la commande #" + selected.getIdCommande());
        dialog.setContentText("Nouveau statut:");
        
        Optional<String> result = dialog.showAndWait();
        result.ifPresent(nouveauStatut -> {
            try {
                commandeDAO.updateStatutCommande(selected.getIdCommande(), nouveauStatut);
                loadCommandeData();
                showAlert("Succès", "Statut de la commande mis à jour!");
            } catch (SQLException e) {
                showAlert("Erreur", "Erreur lors de la mise à jour: " + e.getMessage());
            }
        });
    }
    
    // ==================== MÉTHODES DE CHARGEMENT ====================
    private void loadProducteurData() {
        try {
            producteurData.clear();
            producteurData.addAll(producteurDAO.getAllProducteurs());
        } catch (SQLException e) {
            showAlert("Erreur", "Erreur lors du chargement des producteurs: " + e.getMessage());
        }
    }
    
    private void loadProduitData() {
        try {
            produitData.clear();
            produitData.addAll(produitDAO.getAllProduits());
        } catch (SQLException e) {
            showAlert("Erreur", "Erreur lors du chargement des produits: " + e.getMessage());
        }
    }
    
    private void loadCollecteData() {
        try {
            collecteData.clear();
            collecteData.addAll(collecteDAO.getAllCollectes());
        } catch (SQLException e) {
            showAlert("Erreur", "Erreur lors du chargement des collectes: " + e.getMessage());
        }
    }
    
    private void loadClientData() {
        try {
            clientData.clear();
            clientData.addAll(clientDAO.getAllClients());
        } catch (SQLException e) {
            showAlert("Erreur", "Erreur lors du chargement des clients: " + e.getMessage());
        }
    }
    
    private void loadCommandeData() {
        try {
            commandeData.clear();
            commandeData.addAll(commandeDAO.getAllCommandes());
        } catch (SQLException e) {
            showAlert("Erreur", "Erreur lors du chargement des commandes: " + e.getMessage());
        }
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}