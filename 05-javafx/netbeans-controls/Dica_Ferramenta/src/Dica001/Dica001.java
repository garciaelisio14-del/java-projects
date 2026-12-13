/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dica001;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Dica001 extends Application{
    
   final static String[] rooms = new String[]{
       "Accomadation (BB)",
       "Half Board",
       "Late Check-out",
       "Extra Bed"
   };
    final static Integer[] rates = new Integer[]{
      100, 20, 10, 30     
    };
    
    final CheckBox[] cbs = new CheckBox[rooms.length];
    final Label total = new Label("Total: $0");
    Integer sum = 0;
    
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Scene scene = new Scene(new Group());
        stage.setTitle("Dica de Ferramente");
        stage.setWidth(330);
        stage.setHeight(150);
        
        total.setFont(new Font("Arial",20));
        
        for (int i = 0; i < rooms.length; i++) {
            final CheckBox cb = cbs[i] = new CheckBox(rooms[i]);
            final Integer rate = rates[i];
            final Tooltip tp = new Tooltip("$" + rates[i].toString());
            tp.setFont(new Font("Arial", 16));
            cb.setTooltip(tp);
            
            cb.selectedProperty().addListener((observable, oldValue, newValue) -> {
                if(cb.isSelected()){
                    sum = sum + rate;
                }else{
                    sum = sum - rate;
                }
                total.setText("Total: $" + sum.toString());
            });
        }
        
        
        VBox vbox = new VBox();
        vbox.getChildren().addAll(cbs);
        vbox.setSpacing(5);
        HBox root = new HBox();
        root.getChildren().add(vbox);
        root.getChildren().add(total);
        root.setSpacing(40);
        root.setPadding(new Insets(20, 10, 10, 20));
 
        ((Group) scene.getRoot()).getChildren().add(root);
 
        stage.setScene(scene);
        stage.show();
        
    }
   
    
}
