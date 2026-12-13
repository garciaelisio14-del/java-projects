/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package grafico_linhas;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Grafico_Linhas extends Application {
    
    @Override
    public void start(Stage stage) {
       stage.setTitle("Grafico de Linhas");
       
       /**
       final NumberAxis xAxis = new NumberAxis();
       final NumberAxis yAxis = new NumberAxis();
       xAxis.setLabel("Numero do Mes");
       xAxis.setSide(Side.TOP);
        
       final LineChart<Number, Number> line = new LineChart<>(xAxis,yAxis);
       line.setTitle("Monitoramento de açoes, 2010");
       XYChart.Series series = new XYChart.Series();
       series.setName("Meu portfolio");
       
       series.getData().add(new XYChart.Data(1,23));
       series.getData().add(new XYChart.Data(2,14));
       series.getData().add(new XYChart.Data(3,15));
       series.getData().add(new XYChart.Data(4,24));
       series.getData().add(new XYChart.Data(5,34));
       series.getData().add(new XYChart.Data(6,36));
       series.getData().add(new XYChart.Data(7,22));
       series.getData().add(new XYChart.Data(8,45));
       series.getData().add(new XYChart.Data(9,43));
       series.getData().add(new XYChart.Data(10,17));
       series.getData().add(new XYChart.Data(11,29));
       series.getData().add(new XYChart.Data(12,25));
       
       line.setCreateSymbols(false);
      
       **/
       
       final CategoryAxis xAxis = new CategoryAxis();
       final NumberAxis yAxis = new NumberAxis();
       xAxis.setLabel("Mes");
       
       final LineChart<String, Number>line = new LineChart<>(xAxis,yAxis);
       
       XYChart.Series series = new XYChart.Series();
       series.setName("Minhas Estatisticas");
       
        series.getData().add(new XYChart.Data("Jan", 23));
        series.getData().add(new XYChart.Data("Feb", 14));
        series.getData().add(new XYChart.Data("Mar", 15));
        series.getData().add(new XYChart.Data("Apr", 24));
        series.getData().add(new XYChart.Data("May", 34));
        series.getData().add(new XYChart.Data("Jun", 36));
        series.getData().add(new XYChart.Data("Jul", 22));
        series.getData().add(new XYChart.Data("Aug", 45));
        series.getData().add(new XYChart.Data("Sep", 43));
        series.getData().add(new XYChart.Data("Oct", 17));
        series.getData().add(new XYChart.Data("Nov", 29));
        series.getData().add(new XYChart.Data("Dec", 25));
       
       Scene scene = new Scene(line, 800, 600);
       line.getData().add(series);
       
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
