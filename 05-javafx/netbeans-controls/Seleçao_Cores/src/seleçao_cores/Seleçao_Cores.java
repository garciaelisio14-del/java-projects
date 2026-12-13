/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package seleçao_cores;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Seleçao_Cores extends Application {
    
    @Override
    public void start(Stage stage) {
        /**
        ColorPicker cp1 = new ColorPicker();
        ColorPicker cp2 = new ColorPicker(Color.AZURE);
        ColorPicker cp3 = new ColorPicker(Color.web("#ffcoe6"));
        
        VBox vb = new VBox();
        vb.getChildren().add(cp2);
        
        Scene scene = new Scene(vb, 600, 350);
        
        primaryStage.setTitle("Selecao de Cores!");
        primaryStage.setScene(scene);
        primaryStage.show(); **/
        
        stage.setTitle("ColorPicker");
        Scene scene = new Scene(new HBox(20), 400, 100);
        HBox box = (HBox) scene.getRoot();
        box.setPadding(new Insets(5,5,5,5));
        final ColorPicker cp = new ColorPicker();
        cp.setValue(Color.CORAL);
        
        final Text text = new Text("Try the color picker");
        text.setFont(Font.font("Verdana", 20));
        text.setFill(cp.getValue());
        
        cp.setOnAction((event) -> {
            text.setFill(cp.getValue());
        });
        
        box.getChildren().addAll(cp, text);
        
        stage.setScene(scene);
        stage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
