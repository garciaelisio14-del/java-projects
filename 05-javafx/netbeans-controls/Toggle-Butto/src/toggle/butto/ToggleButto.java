/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package toggle.butto;

import java.awt.Color;
import java.awt.Rectangle;
import javafx.application.Application;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class ToggleButto extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        final ToggleGroup gp = new ToggleGroup();
        
        ToggleButton tb1 = new ToggleButton("Okay");
        tb1.setToggleGroup(gp);
        tb1.setSelected(true);
        
        ToggleButton tb2 = new ToggleButton("Pressione - me");
        tb2.setToggleGroup(gp);
        
        tb1.setUserData(Color.LIGHT_GRAY);
        tb2.setUserData(Color.BLACK);
        
        Rectangle react = new Rectangle();
        react.setRect(2, 100, 100, 50);
        
       
        VBox root = new VBox(10);
        root.getChildren().addAll(tb1,tb2);
        root.setAlignment(Pos.CENTER);
        
        
        Scene scene = new Scene(root, 300, 250);
        
        primaryStage.setTitle("Botoes de Alternancia!");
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
