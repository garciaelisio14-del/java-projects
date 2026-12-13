/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package barras_progressos;

import javafx.application.Application; 
import javafx.beans.value.ObservableValue; 
import javafx.geometry.Pos; 
import javafx.scene.Group; import 
javafx.scene.Scene; 
import javafx.scene.control.ProgressBar; 
import javafx.scene.control.ProgressIndicator; 
import javafx.scene.control.Slider; 
import javafx.scene.layout.HBox; 
import javafx.stage.Stage; 
 
public class ProgressSample extends Application { 
 
    @Override 
    public void start(Stage stage) { 
        Group root = new Group(); 
        Scene scene = new Scene(root); 
        stage.setScene(scene); 
        stage.setTitle("Controles de Progresso"); 
 
        final Slider slider = new Slider(); 
        slider.setMin(0); 
        slider.setMax(50); 
         
        final ProgressBar pb = new ProgressBar(0); 
        final ProgressIndicator pi = new ProgressIndicator(0); 
 
        slider.valueProperty().addListener( 
            (ObservableValue<? extends Number> ov, Number old_val, 
            Number new_val) -> { 
                pb.setProgress(new_val.doubleValue()/50); 
                pi.setProgress(new_val.doubleValue()/50); 
        }); 
 
        final HBox hb = new HBox(); 
        hb.setSpacing(5); 
        hb.setAlignment(Pos.CENTER); 
        hb.getChildren().addAll(slider, pb, pi); 
        scene.setRoot(hb); 
        stage.show(); 
    } 
    public static void main(String[] args) { 
        launch(args); 
    } 
}