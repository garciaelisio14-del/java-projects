/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package grafico_bolhas;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.chart.BubbleChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Grafico_Bolhas extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        final NumberAxis xAxis = new NumberAxis(1, 53, 4);
        final NumberAxis yAxis = new NumberAxis(0, 80, 10);
        final BubbleChart<Number,Number> blc = new
                BubbleChart<>(xAxis,yAxis);
        xAxis.setLabel("Semana");
        yAxis.setLabel("Orcamentodo Produto");
        blc.setTitle("Monitoramneto de Orçamneto");
        
        yAxis.setTickLabelFormatter(new NumberAxis.DefaultFormatter(yAxis, "$ ",null));
        xAxis.setTickLabelFill(Color.CHOCOLATE);
        yAxis.setTickLabelGap(10);
        
        XYChart.Series series = new XYChart.Series();
        series.setName("Abril");
        series.getData().add(new XYChart.Data(3,35,2));
        series.getData().add(new XYChart.Data(15,25,1.8));
        series.getData().add(new XYChart.Data(22,35,1));
        series.getData().add(new XYChart.Data(28,45,7));
        series.getData().add(new XYChart.Data(36,23,2.5));
        series.getData().add(new XYChart.Data(7,50,5.5));
        series.getData().add(new XYChart.Data(56,17,9));
        series.getData().add(new XYChart.Data(1,36,12));
        series.getData().add(new XYChart.Data(3,47,1.8));
        series.getData().add(new XYChart.Data(13,29,4.5));
        
        Scene scene = new Scene(blc);
        blc.getData().add(series);
        
        primaryStage.setTitle("Grafico de Bolhas !");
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
