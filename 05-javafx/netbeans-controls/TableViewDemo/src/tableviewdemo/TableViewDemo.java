/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package tableviewdemo;

import java.awt.Font;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javax.swing.GroupLayout.Group;

/**
 *
 * @author elisiogarcia
 */
public class TableViewDemo extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        Scene scene = new Scene(new Group());
        
        final Label label = new Label("Lista de Contactos");
        label.setFont(new Font("Arial",14));
        
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
