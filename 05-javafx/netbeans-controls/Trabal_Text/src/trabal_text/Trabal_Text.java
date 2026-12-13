/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package trabal_text;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontSmoothingType;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Trabal_Text extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        /**
        Text t = new Text();
        t.setText("Elisio Augusto Garcia");**/
        
        /**
        Text t = new Text(10, 20, "Elisio Garcia");
        t.setFont(Font.font("Verdana",20));
        t.setFill(Color.RED); **/
        
        /**
        Text t = new Text("Contorno e Preenchimento");
        t.setId("texto");
        
        t.setFont(Font.font("Verdana", FontWeight.BOLD, 70));
        t.setFont(Font.font("Verdana", FontPosture.ITALIC, 20));
        t.setFontSmoothingType(FontSmoothingType.LCD);**/
        
        String family = "Helvetica";
        double size = 50;
        
        TextFlow text = new TextFlow();
        text.setLayoutX(40);
        text.setLayoutY(40);
        
        Text t1 = new Text("Ola");
        t1.setFont(Font.font(family,size));
        t1.setFill(Color.RED);
        
        Text t2 = new Text("Negrito");
        t1.setFont(Font.font(family,FontWeight.BOLD,size));
        t1.setFill(Color.ORANGE);
        
        Text t3 = new Text("Mundo");
        t3.setFont(Font.font(family,FontPosture.ITALIC,size));
        t3.setFill(Color.RED);
        
        text.getChildren().addAll(t1,t2,t3);
                
        Group gp = new Group(text);
        
        Scene scene = new Scene(gp, 500, 150,Color.WHEAT);        
      //  scene.getStylesheets().add(getClass().getResource("texto.css").toExternalForm());
        
        primaryStage.setTitle("Aplicacao de Texto!");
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
