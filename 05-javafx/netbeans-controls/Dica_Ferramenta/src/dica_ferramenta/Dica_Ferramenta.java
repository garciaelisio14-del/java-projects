/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package dica_ferramenta;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Dica_Ferramenta extends Application {
    
    final PasswordField pf = new PasswordField();
    final Tooltip tp = new Tooltip();
    
    @Override
    public void start(Stage primaryStage) {
       tp.setText(
               "Sua senha deve ser" +
               "com pelo menos 8 caracteres"
       );
       
       pf.setTooltip(tp);
        
        StackPane root = new StackPane();
        root.getChildren().add(pf);
        
        Scene scene = new Scene(root, 300, 250);
        
        primaryStage.setTitle("Dica de Ferramentas!");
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
