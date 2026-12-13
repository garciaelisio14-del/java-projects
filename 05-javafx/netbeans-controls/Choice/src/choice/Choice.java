/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package choice;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Choice extends Application {
    
    @Override
    public void start(Stage primaryStage) {
       // ChoiceBox cb = new ChoiceBox(FXCollections.observableArrayList("Primeiro","Segundo","Terceiro"));
        
       /**
       ChoiceBox cb = new ChoiceBox();
        cb.setItems(FXCollections.observableArrayList(
           "Novo Documento", "Abrir",
            new Separator(), "Salvar","salvar como") 
        ); **/
       
       Label label = new Label();
       final String[] greetings = new String[]{"Hello", "Ola","Hallo","Bon jour", "Shalom"};
       final ChoiceBox cb = new ChoiceBox(FXCollections.observableArrayList(
               "English", "Portugues","Espanhol","Frances","hebraico"
        ));
       
        cb.getSelectionModel().selectedIndexProperty().addListener(
          ((observable, oldValue, newValue) -> {
              label.setText(greetings[newValue.intValue()]);
            }
          
         ));
        
        cb.setTooltip(new Tooltip("Selecione o idioma"));
        
        StackPane root = new StackPane();
        root.getChildren().add(cb);
        
        Scene scene = new Scene(root, 300, 250);
        
        primaryStage.setTitle("Caixa De Seleção!");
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
