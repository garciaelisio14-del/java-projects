/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package grafico_area;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.StackedAreaChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Grafico_Area extends Application {
    
    @Override
    public void start(Stage primaryStage) {
      final NumberAxis xAxis = new NumberAxis(1,72,1);
      final NumberAxis yAxis = new NumberAxis();
      final StackedAreaChart<Number,Number> ac = new StackedAreaChart<>(xAxis,yAxis);
      
     // final AreaChart<Number,Number> ac = 
     //         new AreaChart<>(xAxis,yAxis);
      ac.setTitle("Monitoramento de Temperatura (em Graus ºC)");
      
        XYChart.Series seriesA = new XYChart.Series();
        seriesA.setName("Abril");
        seriesA.getData().add(new XYChart.Data(1,4));
        seriesA.getData().add(new XYChart.Data(3,10));
        seriesA.getData().add(new XYChart.Data(6,15));
        seriesA.getData().add(new XYChart.Data(9,8));
        seriesA.getData().add(new XYChart.Data(12,5));
        seriesA.getData().add(new XYChart.Data(15,18));
        seriesA.getData().add(new XYChart.Data(18,15));
        seriesA.getData().add(new XYChart.Data(21,13));
        seriesA.getData().add(new XYChart.Data(27,21));
        seriesA.getData().add(new XYChart.Data(45,8));
        seriesA.getData().add(new XYChart.Data(67,9));
        
        XYChart.Series<Number,Number> seriesM = new XYChart.Series();
        seriesM.setName("Maio");
        seriesM.getData().add(new XYChart.Data(1,20));
        seriesM.getData().add(new XYChart.Data(3,26));
        seriesM.getData().add(new XYChart.Data(5,27));
        seriesM.getData().add(new XYChart.Data(7,29));
        seriesM.getData().add(new XYChart.Data(11,30));
         seriesM.getData().add(new XYChart.Data(45,30));
          seriesM.getData().add(new XYChart.Data(1,60));
          
        
      
        Scene scene = new Scene(ac, 800, 650);
        ac.getData().addAll(seriesA,seriesM);
        
        
        primaryStage.setTitle("Graficos de Area!");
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
