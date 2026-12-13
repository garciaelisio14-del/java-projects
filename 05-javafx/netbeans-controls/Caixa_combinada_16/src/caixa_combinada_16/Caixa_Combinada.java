/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caixa_combinada_16;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Caixa_Combinada extends Application{
    
    public static void main(String[] args) {
        launch(args);
    }

    final Button btn = new Button("Enviar");
    final Label not = new Label();
    final TextField sub = new TextField("");
    final TextArea text = new TextArea("");
    
    String address = "";
    
    @Override
    public void start(Stage primaryStage)  {
        primaryStage.setTitle("Caixa Combinada");
        Scene scene = new Scene(new Group(), 500,700);
        
        final ComboBox email = new ComboBox();
        email.getItems().addAll(
            "jacob.smith@example.com",
            "isabella.johnson@example.com",
            "ethan.williams@example.com",
            "emma.jones@example.com",
            "michael.brown@example.com"         
        );
        
        final ComboBox pr = new ComboBox();
        pr.getItems().addAll(
            "Highest",
            "High",
            "Normal",
            "Low",
            "Lowest" 
        );
        
        pr.setValue("Normal");
        
        GridPane grid = new GridPane();
        grid.setVgap(4);
        grid.setHgap(10);
        grid.setPadding(new Insets(5,5,5,5));
        grid.add(new Label("To: "),0,0);
        grid.add(email,1,0);
        grid.add(new Label("Priority: "), 2, 0);
        grid.add(pr, 3, 0);
        grid.add(new Label("Subject: "), 0, 1);
        grid.add(sub, 1, 1, 3, 1);            
        grid.add(text, 0, 2, 4, 1);
        grid.add(btn, 0, 3);
        grid.add (not, 1, 3, 3, 1);
        
        Group root = (Group)scene.getRoot();
        root.getChildren().add(grid);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    
    
}
