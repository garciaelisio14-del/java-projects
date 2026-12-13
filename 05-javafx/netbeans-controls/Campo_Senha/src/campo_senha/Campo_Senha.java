/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package campo_senha;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Campo_Senha extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        /**
        PasswordField pf = new PasswordField();
        //pf.setText("Inisra a sua senha");
        pf.setPromptText("Sua senha");
        
        StackPane root = new StackPane();
        root.getChildren().add(pf); **/
        
        final Label label = new Label("");
        
        VBox vb = new VBox();
        vb.setPadding(new Insets(10,0,0,10));
        vb.setSpacing(10);
        
        HBox hb = new HBox();
        hb.setSpacing(10);
        hb.setAlignment(Pos.CENTER_LEFT);
        
        Label lb = new Label("Senha");
        final PasswordField pf = new PasswordField();
        
        pf.setOnAction((event) -> {
            if(!pf.getText().equals("T2f$Ay")){
                label.setText("Sua Senha esta incorreta!");
                label.setTextFill(Color.rgb(210,39,30));
            }else{
                label.setText("Sua senha esta correta");
                label.setTextFill(Color.rgb(21, 117, 84));
            }
        });
                
        hb.getChildren().addAll(lb,pf);
        vb.getChildren().addAll(hb,label);
        Scene scene = new Scene(vb, 300, 250);
        
        primaryStage.setTitle("Campo de Senha!");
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
