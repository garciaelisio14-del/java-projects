/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package controle_paginacao;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Pagination;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Controle_Paginacao extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        Pagination pg = new Pagination();
       // Pagination pg1 = new Pagination(5);
       // Pagination pg2 = new Pagination(5,2);
        
        VBox vb = new VBox(20);
        vb.getChildren().add(pg);
        
        Scene scene = new Scene(vb, 300, 250);
        
        primaryStage.setTitle("Simples Paginaçao!");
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
