/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package vista_em_arvore;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Vista_Em_Arvore extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        TreeItem<String> rootItem = new TreeItem<>("Caixa de Entrada");
        rootItem.setExpanded(true);
        
        for (int i = 1; i < 6; i++) {
            TreeItem<String> item = new TreeItem<>("Mensagem" + i);
            rootItem.getChildren().add(item);
        }
        
        TreeView<String> tree = new TreeView<>(rootItem);
                
        StackPane root = new StackPane();
        root.getChildren().add(tree);
        
        Scene scene = new Scene(root, 300, 250);
        
        primaryStage.setTitle("Visualização em Arvore!");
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
