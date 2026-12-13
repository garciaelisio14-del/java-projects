/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package grafico_pizza;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.event.EventType;
import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.chart.*;
import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/**
 *
 * @author elisiogarcia
 */
public class Grafico_Pizza extends Application {
    
    @Override
    public void start(Stage stage) {
        ObservableList<PieChart.Data> pc =
                FXCollections.observableArrayList(
                   new PieChart.Data("Maça",13),
                   new PieChart.Data("Roma",26),
                   new PieChart.Data("Uvas",12),
                   new PieChart.Data("Maça",10),
                   new PieChart.Data("Laranja",22),
                   new PieChart.Data("Pera",30)
                );
        final Label lb = new Label("");
        lb.setTextFill(Color.DARKORANGE);
        lb.setStyle("-fx-font: 24 arial;");
        
        
        final PieChart chart = new PieChart(pc);
        chart.setTitle("Frutas Importadas");
       // chart.setLabelLineLength(10);
       // chart.setLegendSide(Side.RIGHT);
        //chart.setClockwise(false);
        //chart.setStartAngle(180);
        
        for (PieChart.Data data : chart.getData()) {
             data.getNode().addEventHandler(MouseEvent.MOUSE_PRESSED, (MouseEvent e) -> {
                 lb.setTranslateX(e.getSceneX());
                 lb.setTranslateY(e.getSceneY());
                 lb.setText(String.valueOf(data.getPieValue()) + "%");
             });
        }
        
        
         
        Group gp = new Group();
        gp.getChildren().add(chart);
        
        Scene scene = new Scene(gp, 500,500);
        
        
        stage.setTitle("Frutas Importadas!");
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
