/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package separator_;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.HPos;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Separator;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Separator_ extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        Separator sp1 = new Separator();
        Separator sp2 = new Separator();
        sp2.setOrientation(Orientation.VERTICAL);
        
        final String[] names = new String[]{" Março", "Abril", "Maio",
             "Junho", "Julho", "Agosto"   
        };
        final CheckBox[] cb = new CheckBox[names.length];
        final Separator sep = new Separator();
        final VBox vb = new VBox();
        
        for (int i = 0; i < names.length; i++) {
            cb[i] = new CheckBox(names[i]);
        }
        
        sep.setMaxWidth(40);
        sep.setHalignment(HPos.LEFT);
        vb.getChildren().addAll(cb);
        vb.setSpacing(5);
        vb.getChildren().add(3,sep);
        
        Scene scene = new Scene(vb, 300, 250);
        
        primaryStage.setTitle("Separator");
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
