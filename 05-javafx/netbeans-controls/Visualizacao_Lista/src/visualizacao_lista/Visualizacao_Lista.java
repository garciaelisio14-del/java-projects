/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package visualizacao_lista;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Visualizacao_Lista extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        ListView<String> list = new ListView<>();
        ObservableList<String> itens = FXCollections.observableArrayList(
                "Elisio", "Augusto", "Garcia","Maura","Princesa"
        );
        list.setItems(itens);
        list.setPrefWidth(100);
        list.setPrefHeight(70);
        list.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        
        StackPane root = new StackPane();
        root.getChildren().add(list);
        
        Scene scene = new Scene(root, 300, 250);
        
        primaryStage.setTitle("Visualização em Lista!");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
