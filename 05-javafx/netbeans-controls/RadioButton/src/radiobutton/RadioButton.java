/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package radiobutton;

import javafx.application.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class RadioButton extends Application {

 
    
    @Override
    public void start(Stage primaryStage) {
        final ToggleGroup gp = new ToggleGroup();
        
        RadioButton rb1 = new RadioButton();
        rb1.setToggleGroup(gp);
        rb1.setText("Home");
        
        RadioButton rb2 = new RadioButton();
        rb2.setText("Calendario");
        rb2.setToggleGroup(gp);
 
        RadioButton rb3 = new RadioButton();
        rb3.setToggleGroup(gp);
        
        
        //RadioButton rb2 = new RadioButton();
        //rb2.setText("Calendario");
        
        
        StackPane root = new StackPane(rb1,rb2);
        
        
        
        Scene scene = new Scene(root, 300, 250);
        
        primaryStage.setTitle("Opcoes!");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    private void setText(String home) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void setToggleGroup(ToggleGroup gp) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
