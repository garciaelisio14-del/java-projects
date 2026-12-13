/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package campo_de_texto;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Campo_de_Texto extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        /**
        Label label = new Label("Nome:");
        TextField textF = new TextField();*/
        
        GridPane gp = new GridPane();
        gp.setPadding(new Insets(10,10,10,10));
        gp.setVgap(5);
        gp.setHgap(5);

        final Label label = new Label();
        GridPane.setConstraints(label, 0, 3);
        GridPane.setColumnSpan(label, 2);
        gp.getChildren().add(label);

        final TextField name = new TextField();
        name.setPromptText("Insira o seu primeiro nome:");
        GridPane.setConstraints(name, 0, 0);
        gp.getChildren().add(name);

        final TextField lastname = new TextField();
        lastname.setPromptText("Insira o seu ultimo nome");
        GridPane.setConstraints(lastname, 0, 1);
        gp.getChildren().add(lastname);

        final TextField comme = new TextField();
        comme.setPromptText("Insira o seu comentario");  // ← CORRIGIDO
        GridPane.setConstraints(comme, 0, 2);
        gp.getChildren().add(comme);

        Button bt = new Button("Enviar");
        GridPane.setConstraints(bt, 1, 0);
        gp.getChildren().add(bt);

        Button bt2 = new Button("Limpar");
        GridPane.setConstraints(bt2, 1, 1);
        gp.getChildren().add(bt2);

        bt.setOnAction((event) -> {
            if(comme.getText() != null && !comme.getText().isEmpty()){
                 label.setText(name.getText() + " " + lastname.getText() + ", thank you for your comment!");                
            } else {
                label.setText("You have not left a comment.");
            }
        });

        bt2.setOnAction((event) -> {
            name.clear();
            lastname.clear();
            comme.clear();
            label.setText(null);
        });

        Scene scene = new Scene(gp, 400, 250);  // ← Usando o GridPane, não VBox

        primaryStage.setTitle("Campo de Texto!");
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

    

