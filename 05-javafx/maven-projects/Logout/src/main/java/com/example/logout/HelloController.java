package com.example.logout;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.jar.JarOutputStream;

public class HelloController {
    @FXML
    private Button logoutButton;

    @FXML
    private AnchorPane scenePane;

    Stage stage;


    public void logout(javafx.event.ActionEvent actionEvent) {

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Logout");
        alert.setHeaderText("You're about to logout!");
        alert.setContentText(" Do you want to save before exiting?: ");

        if (alert.showAndWait().get() == ButtonType.OK){
            stage = (Stage) scenePane.getScene().getWindow();
            JOptionPane.showMessageDialog(null,"Sucesso!");
            stage.close();

        }


    }
}
