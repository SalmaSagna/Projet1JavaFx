package com.example.introjavafx;

import com.example.introjavafx.DAO.DbProduct;
import com.example.introjavafx.DAO.DbUser;
import com.example.introjavafx.Model.Produit;
import com.example.introjavafx.Model.Utilisateur;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.stage.Stage;

import java.io.IOException;


public class HelloControllerProduct {
    static DbProduct dbProduct = new DbProduct();
    @FXML
    private Label welcomeText;

    private int idUserConnecte;

    public void setIdUser(int id) {
        this.idUserConnecte = id;
        refreshTable();
    }

    @FXML
    private TextField libelle;

    @FXML
    private TextField prix;

    @FXML
    private TextField quantite;

    @FXML
    private TableColumn<Produit,Integer> colIdP;

    @FXML
    private TableColumn<Produit,String> colLibelle;
    ;

    @FXML
    private TableColumn<Produit,String> colQuantite;
    ;

    @FXML
    private TableColumn<Produit,String> colPrix;

    @FXML
    private TableView<Produit> tableProduct;

    @FXML
    private ObservableList<Produit> products;

    @FXML
    public void initialize() {
        products = FXCollections.observableArrayList();
        //lier les colonnes avec les colonnes de notre tableau
        colIdP.setCellValueFactory(new PropertyValueFactory<>("id"));
        colLibelle.setCellValueFactory(new PropertyValueFactory<>("libelle"));
        colPrix.setCellValueFactory(new PropertyValueFactory<>("prix"));
        colQuantite.setCellValueFactory(new PropertyValueFactory<>("quantite"));
        tableProduct.setItems(products);
    }

    @FXML
    public void addProduct() {
        Produit produit = new Produit();
        produit.setLibelle(libelle.getText());
        produit.setPrix(Double.parseDouble(prix.getText()));
        produit.setQuantite(Integer.parseInt(quantite.getText()));
        produit.setIdUser(idUserConnecte);
        if (libelle.getText().isEmpty()) {
            System.out.println("Erreur : Le libelle est obligatoire !");
            return;
        }

        if (!prix.getText().matches("\\d+([\\.,]\\d+)?")) {
            welcomeText.setText("Erreur : Le prix doit être un nombre valide !");
            return;
        }

        if (!quantite.getText().matches("\\d+")) {
            welcomeText.setText("Erreur : La quantité doit être un nombre entier !");
            return;
        }

        dbProduct.addProduct(produit);
        System.out.println("Utilisateur ajouté avec succé");
        refreshTable();
    }

    @FXML
    public void getSelected() {
        Produit selected = tableProduct.getSelectionModel().getSelectedItem();
        if (selected != null) {
            libelle.setText(selected.getLibelle());
            prix.setText(String.valueOf(selected.getPrix()));
            quantite.setText(String.valueOf(selected.getQuantite()));
        }
    }

    private void refreshTable() { //Pour rafraichir le tableau
        products.clear();//On vide la liste Observable actuelle pour ne pas doubler les lignes
        products.addAll(dbProduct.getAllProductByIdUser(idUserConnecte));//On récupère la liste mise à jour depuis la base de données
        tableProduct.setItems(products);//On rafraîchit l'affichage du tableau

    }

    @FXML
    public void deleteProduct() {
        Produit selected = tableProduct.getSelectionModel().getSelectedItem();
        if (selected != null) {
            dbProduct.deleteProduct(selected.getId(),idUserConnecte);
            refreshTable();
            System.out.println("Utilisateur supprimé !");
        } else {
            System.out.println("Veuillez sélectionner un utilisateur dans le tableau.");
        }
    }

    @FXML
    public void updateProduct() {
        Produit selected = tableProduct.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (libelle.getText().isEmpty()) {
                System.out.println("Erreur : Le libelle est obligatoire !");
                return;
            }

            if (!prix.getText().matches("\\d+([\\.,]\\d+)?")) {
                welcomeText.setText("Erreur : Le prix doit être un nombre valide !");
                return;
            }

            if (!quantite.getText().matches("\\d+")) {
                welcomeText.setText("Erreur : La quantité doit être un nombre entier !");
                return;
            }

            dbProduct.updateProduct(selected.getId(),libelle.getText(),Double.parseDouble(prix.getText()),Integer.parseInt(quantite.getText()),idUserConnecte);
            refreshTable();
            System.out.println("Modification réussie !");
        }
    }

    @FXML
    public void logOut(ActionEvent event) {
        try {
            // 1. Charger le fichier FXML de la page de connexion
            FXMLLoader loader = new FXMLLoader(getClass().getResource("connection.fxml"));
            Parent root = loader.load();

            // 2. Récupérer la fenêtre actuelle (Stage)
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            // 3. Afficher la scène de connexion
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

            System.out.println("Déconnexion réussie !");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Erreur lors de la déconnexion : " + e.getMessage());
        }
    }


    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
