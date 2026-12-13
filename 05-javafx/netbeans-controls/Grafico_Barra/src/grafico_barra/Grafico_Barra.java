/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package grafico_barra;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 *
 * @author elisiogarcia
 */
public class Grafico_Barra extends Application {
    
    final static String austria = "Austria";
    final static String brazil = "Brazil";
    final static String angola = "Angola";
    final static String germany = "Germany";
    final static String tuga = "Portugal";
    
    @Override
    public void start(Stage primaryStage) {
        final CategoryAxis xAvis = new CategoryAxis();
        final NumberAxis yAxis = new NumberAxis();
        final BarChart<String,Number> bc = new 
                BarChart<>(xAvis,yAxis);
        bc.setTitle("Country Summary");
        xAvis.setLabel("Country");
        yAxis.setLabel("Value");
        
        bc.setBarGap(3);
        bc.setCategoryGap(20);
        
        XYChart.Series series1 = new XYChart.Series<>();
        series1.setName("2023");
        series1.getData().add(new XYChart.Data(austria,2506.67));
        series1.getData().add(new XYChart.Data(angola,20163.56));
        series1.getData().add(new XYChart.Data(brazil,25898.32));
        series1.getData().add(new XYChart.Data(germany,26090.67));
        series1.getData().add(new XYChart.Data(tuga,29896.67));
        
        XYChart.Series series2 = new XYChart.Series<>();
        series2.setName("2024");
        series2.getData().add(new XYChart.Data(austria,2306.67));
        series2.getData().add(new XYChart.Data(angola,2463.56));
        series2.getData().add(new XYChart.Data(brazil,25798.32));
        series2.getData().add(new XYChart.Data(germany,21290.67));
        series2.getData().add(new XYChart.Data(tuga,2996.67));

        XYChart.Series series3 = new XYChart.Series<>();
        series3.setName("2025");
        series3.getData().add(new XYChart.Data(austria,994.90));
        series3.getData().add(new XYChart.Data(angola,1010.45));
        series3.getData().add(new XYChart.Data(brazil,1110.4));
        series3.getData().add(new XYChart.Data(germany,1232.90));
        series3.getData().add(new XYChart.Data(tuga,1345.78));
        
        Timeline tl = new Timeline(); 
            tl.getKeyFrames().add(new KeyFrame(Duration.millis(500), 
                 (ActionEvent actionEvent) -> { 
                    bc.getData().stream().forEach((series) -> { 
                        series.getData().stream().forEach((data) -> { 
                            data.setXValue(String.valueOf(Math.random() * 1000)); 
                        }); 
                    }); 
                } 
            )); 
        tl.setCycleCount(Animation.INDEFINITE); 
        tl.setAutoReverse(true); 
        tl.play();

        yAxis.setAnimated(false);
        
        Scene scene = new Scene(bc,800,600);
        bc.getData().addAll(series1,series2,series3);
        
        primaryStage.setTitle("Grafico de Barras!");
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
