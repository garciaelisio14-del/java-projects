/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package label001;

import javafx.application.*;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Label001 extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        //Label label1 = new Label("Elisio Garcia");
        //Label label2 = new Label("Pesquisar");
        Label label3 = new Label("Um rótulo que precisa ser quebrado em várias linhas");
        
       // label1.setFont(new Font("Arial",30));
       //label2.setFont(new Font("CAmbria",32));
      // label3.setFont(new Font("Cambria",32));
      //label3.setRotate(270);
      // label3.setTranslateY(50);
       //label3.setWrapText(true);
       
       label3.setOnMouseEntered(((event) -> {
           label3.setScaleX(1.5);
           label3.setScaleY(1.5);
       }));
       
        label3.setOnMouseEntered(((event) -> {
           label3.setScaleX(1);
           label3.setScaleY(1);
       }));
        
        
        StackPane root = new StackPane(label3);
        
        
        
        Scene scene = new Scene(root, 300, 250);
        
        primaryStage.setTitle("Label!");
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
