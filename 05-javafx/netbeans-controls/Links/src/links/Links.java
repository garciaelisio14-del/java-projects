/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package links;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javax.swing.JOptionPane;

/**
 *
 * @author elisiogarcia
 */
public class Links extends Application {
    
    @Override
    public void start(Stage primaryStage) {
       
        Hyperlink hk = new Hyperlink();
       hk.setText("https://kotlinlang.org/docs/get-started-with-kotlin-notebooks.html");
       hk.setOnAction((event) -> {
           JOptionPane.showMessageDialog(null,"Link Criado com Sucesso!");
       });
        StackPane root = new StackPane();
        root.getChildren().add(hk);
        
        Scene scene = new Scene(root, 300, 250);
        
        primaryStage.setTitle("Link!");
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
