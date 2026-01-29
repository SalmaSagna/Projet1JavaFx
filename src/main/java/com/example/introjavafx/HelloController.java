package com.example.introjavafx;

import com.example.introjavafx.DAO.DbUser;
import com.example.introjavafx.Model.Utilisateur;
import javafx.beans.Observable;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Scanner;

public class HelloController {
    static DbUser dbUser = new DbUser();
    @FXML
    private Label welcomeText;

    @FXML
    private TextField name;

    @FXML
    private ComboBox<String> role;

    @FXML
    private TextField username;

    @FXML
    private TextField email;

    @FXML
    private TextField password;

    @FXML
    private TableColumn<Utilisateur,Integer> colId;

    @FXML
    private TableColumn<Utilisateur,String> colName;
    ;

    @FXML
    private TableColumn<Utilisateur,String> colRole;
    ;

    @FXML
    private TableColumn<Utilisateur,String> colUsername;
    ;

    @FXML
    private TableColumn<Utilisateur,String> colEmail;;

    @FXML
    private TableView<Utilisateur> tableUser;

    @FXML
    private ObservableList<Utilisateur> users;

    @FXML
    public void initialize() {
        ObservableList<String> listeSexe = FXCollections.observableArrayList(
                "** Selectionner **",
                "ADMIN",
                "USER"
        );
        role.setItems(listeSexe);
        role.getSelectionModel().selectFirst();

        users = FXCollections.observableArrayList(dbUser.getAllUser());
        //lier les colonnes avec les colonnes de notre tableau
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colRole.setCellValueFactory(new PropertyValueFactory<>("role"));
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        tableUser.setItems(users);
    }

    @FXML
    public void addUser() {
        Utilisateur user = new Utilisateur();
        user.setName(name.getText());
        user.setRole(role.getValue());
        user.setUsername(username.getText());
        user.setEmail(email.getText());
        user.setPassword(password.getText());

        if (name.getText().isEmpty()) {
            System.out.println("Erreur : Le nom est obligatoire !");
            return;
        }

        if (role.getValue().equals("** Selectionner **")) {
            System.out.println("Erreur : Veuillez choisir un role valide !");
            return;
        }

        if (username.getText().length() < 4 || dbUser.isUsernameTaken(username.getText())) {
            System.out.println("Erreur : Username invalide ou déjà pris !");
            return;
        }

        if (email.getText().isEmpty() || !(email.getText().matches("^[\\w.-]+@[\\w.-]+\\.[a-z]{2,}$"))) {
            System.out.println("Erreur : L'email doit etre du type exemple@domaine.com et non vide !");
            return;
        }

        if (password.getText().length() < 6) {
            welcomeText.setText("Erreur : Le mot de passe doit faire au moins 6 caractères !");
            return;
        }

        dbUser.addUser(user);
        System.out.println("Utilisateur ajouté avec succé");
    }

    @FXML
    public void getSelected() {
        Utilisateur selected = tableUser.getSelectionModel().getSelectedItem();
        if (selected != null) {
            name.setText(selected.getName());
            role.setValue(selected.getRole());
            username.setText(selected.getUsername());
            email.setText(selected.getEmail());
        }
    }

    private void refreshTable() { //Pour rafraichir le tableau
        users.clear();//On vide la liste Observable actuelle pour ne pas doubler les lignes
        users.addAll(dbUser.getAllUser());//On récupère la liste mise à jour depuis la base de données
        tableUser.setItems(users);//On rafraîchit l'affichage du tableau
    }

    @FXML
    public void deleteUser() {
        Utilisateur selected = tableUser.getSelectionModel().getSelectedItem();
        if (selected != null) {
            dbUser.deleteUser(selected.getId());
            refreshTable();
            System.out.println("Utilisateur supprimé !");
        } else {
            System.out.println("Veuillez sélectionner un utilisateur dans le tableau.");
        }
    }

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}