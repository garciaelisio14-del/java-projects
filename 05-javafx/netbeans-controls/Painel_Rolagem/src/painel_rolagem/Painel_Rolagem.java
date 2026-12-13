/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package painel_rolagem;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Painel_Rolagem extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        Image rs = new Image(getClass().getResourceAsStream("rosas.jpeg"));
        ScrollPane sp = new ScrollPane();
        sp.setContent(new ImageView(rs));
        
        StackPane root = new StackPane();
        root.getChildren().add(sp);
        
        Scene scene = new Scene(root, 300, 250);
        
        primaryStage.setTitle("Painel de Rolagem!");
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
