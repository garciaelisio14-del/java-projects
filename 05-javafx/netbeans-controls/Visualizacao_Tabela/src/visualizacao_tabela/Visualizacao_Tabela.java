/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package visualizacao_tabela;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Visualizacao_Tabela extends Application {
    
    private final TableView tb = new TableView();
    
    
    @Override
    public void start(Stage primaryStage) {
        final Label lb = new Label("Address Book");
        lb.setFont(new Font("Arial",20));
        
        TableColumn fNameCol = new TableColumn("First Name");
        TableColumn lNameCol = new TableColumn("Last Name");
        TableColumn emailCol = new TableColumn("Email");
        
        TableColumn fEmail = new TableColumn("Primário");
        TableColumn sEmail = new TableColumn("Secundário");
        
        emailCol.getColumns().addAll(fEmail,sEmail);
        
        tb.getColumns().addAll(fNameCol,lNameCol,emailCol);
        
        final VBox root = new VBox();
        root.setSpacing(5);
        root.setPadding(new Insets(10,0,0,10));
        root.getChildren().addAll(lb,tb);
        Scene scene = new Scene(root, 300, 250);
        
        primaryStage.setTitle("Visualização em Tabela!");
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
