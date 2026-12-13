/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package barras_progressos;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Barras_Progressos extends Application {
    
    final Float[] values = new Float[]{-1.0f, 0f, 0.6f, 1.0f};
    final Label[] labels = new Label[values.length];
    final ProgressBar[] pbs = new ProgressBar[values.length];
    final ProgressIndicator[] pis = new ProgressIndicator[values.length];
    final HBox hbs [] = new HBox[values.length];
    
    
    @Override
    public void start(Stage primaryStage) {
        /**
        ProgressBar pb = new ProgressBar(0.6);
        ProgressIndicator pi = new ProgressIndicator(0.6);
        
        VBox root = new VBox();
        root.getChildren().addAll(pb,pi); **/
        
        Group root = new Group();
        Scene scene = new Scene(root, 300, 500);
        
        for (int i = 0; i < values.length; i++) {
            final Label label = labels[i] = new Label();
            label.setText("Progresso:" + values[i]);
            
            final ProgressBar pb = pbs[i] = new ProgressBar();
            pb.setProgress(values[i]);
            
            final ProgressIndicator pns = pis[i] = new ProgressIndicator();
            pns.setProgress(values[i]);
            final HBox hb = hbs[i] = new HBox();
            hb.setSpacing(5);
            hb.setAlignment(Pos.CENTER);
            hb.getChildren().addAll(label,pb,pns);            
            
        }
        
        final VBox vb = new VBox();
        vb.setSpacing(5);
        vb.getChildren().addAll(hbs);
        scene.setRoot(vb);
        
        
        primaryStage.setTitle("Barra de Progresso!");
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
