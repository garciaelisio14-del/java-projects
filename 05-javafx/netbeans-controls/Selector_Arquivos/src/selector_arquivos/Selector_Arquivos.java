/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package selector_arquivos;

import java.io.File;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Selector_Arquivos extends Application {
    
    @Override
    public void start(Stage stage) {
       Button btn = new Button("Selecionar Arquivo");
        
        btn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            File arquivo = fileChooser.showOpenDialog(stage);
            
            if (arquivo != null) {
                System.out.println("Arquivo: " + arquivo.getAbsolutePath());
            }
        });
        
        StackPane root = new StackPane(btn);
        Scene scene = new Scene(root, 300, 200);
        stage.setTitle("FileChooser Exemplo");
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
