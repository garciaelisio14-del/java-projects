/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package botoes;

import java.awt.Image;
import java.awt.event.MouseEvent;
import javafx.application.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Botoes extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        Button bt = new Button();
        Button bt2 = new Button("Aceitar ?");
        Label label = new Label();
        //Image imageOk = new Image(getClass().getResource("ok.png"));
       // Button bt3 = new Button("Aceitar", new ImageView(imageok));
       
       
       bt2.setOnAction((ActionEvent event) -> {
           label.setText("Aceitando...");
       }); 
       
        DropShadow sb = new DropShadow();
       // bt2.addEventHandler((MouseEvent e), MouseEvent.MOUSE_ENTERED -> {
            bt2.setEffect(sb); // aplica sombra quando mouse entra
        //});
        
       // bt2.addEventHandler((MouseEvent e),  -> {
             bt2.setEffect(null); // remove sombra quando mouse sai
        //});
        
        StackPane root = new StackPane();
        root.getChildren().addAll(bt2,label);
        
        
        Scene scene = new Scene(root, 300, 250);
        
        primaryStage.setTitle("Botoes!");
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
