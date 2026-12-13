/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package checkbox;

import javafx.application.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class CheckBoxDemo extends Application {
    
    @Override
    public void start(Stage primaryStage) {
       /**
        CheckBox cb = new CheckBox();
        cb.setText("Primeiro");
        cb.setSelected(true);
        
        CheckBox cb2 = new CheckBox("Segundo");
        cb2.setIndeterminate(true); **/
       
        
        HBox root = new HBox(10);
        root.getChildren().addAll(cb,cb2);
        
        Scene scene = new Scene(root, 300, 250);
        
        primaryStage.setTitle("Caixas de Selecçao!");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    private void setText(String primeiro) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
