/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package caixa_combinada_16;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Caixa_combinada_16 extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        ObservableList<String> opc = FXCollections.observableArrayList(
                "Opcao 1", "Opcao 2", "Opcao 2"
        );
        
        ComboBox<String> cb = new ComboBox<>(opc);
        StackPane root = new StackPane();
        root.getChildren().add(cb);
        
        Scene scene = new Scene(root, 300, 250);
        
        primaryStage.setTitle("Caixa Combinada de 16 unidades!");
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
