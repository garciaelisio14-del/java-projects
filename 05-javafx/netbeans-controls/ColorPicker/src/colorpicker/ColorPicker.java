/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package colorpicker;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class ColorPicker extends Application {
    
    @Override
    public void start(Stage primaryStage) {
      ColorPicker cor = new ColorPicker();
      
      VBox box;
        box = new VBox(cor);
      cor.setOnAction(e-> {
          box.setBackground(
                  new Background(
                  new BackgroundFill(cor.getValue(), CornerRadii.EMPTY, insets.EMPTY
                  )
          );
      
      });
      
      Scene scene = new Scene(box,250,100);
      primaryStage.setScene(scene);
      primaryStage.setTitle("Testar Cor");
      primaryStage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
