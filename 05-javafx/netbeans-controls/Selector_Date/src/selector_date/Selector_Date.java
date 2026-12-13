/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package selector_date;

import java.util.Locale;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.HPos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Selector_Date extends Application {
    
    private Stage stage;
    private DatePicker dt;
    
     
    public static void main(String[] args) {
        Locale.setDefault(Locale.ROOT);
        launch(args);
    }
    
    @Override
    public void start(Stage stage) {
       
        this.stage = stage;
        stage.setTitle("Simples selector de data:");
        initUI();
        stage.show();
        
    }
    
    private void initUI(){
        VBox vb = new VBox(20);
        vb.setStyle("-fx-padding: 10;");
        Scene scene = new Scene(vb,400,400);
        stage.setScene(scene);
        
        dt = new DatePicker();
        
        GridPane gp = new GridPane();
        gp.setHgap(10);
        gp.setVgap(10);
        
        Label lb = new Label("Check-In Date:");
        gp.add(lb, 0, 0);
        
        GridPane.setHalignment(lb, HPos.LEFT);
        gp.add(dt, 1, 0);
        vb.getChildren().add(gp);
    }

    /**
     * @param args the command line arguments **/
   
    
}
