package com.example.introjavafx;

import com.example.introjavafx.DAO.DbUser;
import com.example.introjavafx.Model.Utilisateur;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import javafx.event.ActionEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloConnection {
    @FXML
    private TextField username;

    @FXML
    private PasswordField password;

    @FXML
    private Label errorLabel;

    private DbUser dbUser = new DbUser();

    @FXML
    public void connection(ActionEvent event) throws IOException {
        String usern = username.getText();
        String pass = password.getText();

        Utilisateur u = dbUser.userLogin(usern, pass);

        if (u != null) {
            System.out.println("Bienvenue " + u.getName());

            // redirection
            //if (u.getRole().equals("ADMIN")) {
            //    switchToScene(event, "accueil.fxml");
            //} else {
            //    switchToScene(event, "accueilUser.fxml");
            //}
            String fxmlFile = u.getRole().equals("ADMIN") ? "accueil.fxml" : "accueilUser.fxml";
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/introjavafx/" + fxmlFile));
            Parent root = loader.load();
            if (u.getRole().equals("USER")) {
                HelloControllerProduct controller = loader.getController();
                controller.setIdUser(u.getId());
            }
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } else {
            errorLabel.setText("Identifiants incorrects !");
        }
    }

    @FXML
    private void switchToScene(ActionEvent event, String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/introjavafx/" + fxmlFile));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Erreur de redirection : " + e.getMessage());
        }
    }

}
