/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package slider_01;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Slider_01 extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        Slider slid = new Slider();
        slid.setMin(0);
        slid.setMax(100);
        slid.setValue(40);
        slid.setShowTickLabels(true);
        slid.setShowTickMarks(true);
        slid.setMajorTickUnit(50);
        slid.setMinorTickCount(5);
        slid.setBlockIncrement(10);
        
        StackPane root = new StackPane();
        root.getChildren().add(slid);
        
        Scene scene = new Scene(root, 300, 250);
        
        primaryStage.setTitle("Slider!");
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
