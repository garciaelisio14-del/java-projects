/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package painel_titulo;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Painel_Titulo extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        //TitledPane tp = new TitledPane("Elisio Garcia", new Button("Botao"));
        /**
        TitledPane tp = new TitledPane();
        tp.setText("Elisio Garcia");
        tp.setContent(new Button("Botao"));
        
        
        StackPane root = new StackPane();
        root.getChildren().add(tp); **/
        
        TitledPane tp = new TitledPane();
        GridPane gp = new  GridPane();
        gp.setVgap(4);
        gp.setPadding(new Insets(5,5,5,5));
        gp.add(new Label("FirstName :"), 0, 0);
        gp.add(new TextField(), 1, 0);
        gp.add(new Label("Last Name :"), 0, 1);
        gp.add(new TextField(), 1, 1);
        gp.add(new Label("Email :"), 0, 2);
        gp.add(new TextField(), 1, 2);
        
        tp.setText("Grid");
        tp.setContent(gp);
        Scene scene = new Scene(tp, 300, 250);
        
        primaryStage.setTitle("Painel de Titulos!");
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
