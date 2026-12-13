/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package grafico_dispersao;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.ScatterChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Grafico_Dispersao extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        final NumberAxis xAxis = new NumberAxis(0, 10, 10);
        final NumberAxis yAxis = new NumberAxis(-100, 500, 100);
        final ScatterChart<Number,Number> sc = new 
                ScatterChart<>(xAxis,yAxis);
        
        xAxis.setLabel("idade(anos)");
        yAxis.setLabel("Returns to Date");
        sc.setTitle("Visao Geral de Investimento");
        
        XYChart.Series series = new XYChart.Series<>();
        series.setName("Açoes");
        series.getData().add(new XYChart.Data(4.2,193.2));
        series.getData().add(new XYChart.Data(2.8, 33.6));
        series.getData().add(new XYChart.Data(6.2, 24.8));
        series.getData().add(new XYChart.Data(1, 14));
        series.getData().add(new XYChart.Data(1.2, 26.4));
        series.getData().add(new XYChart.Data(4.4, 114.4));
        series.getData().add(new XYChart.Data(8.5, 323));
        series.getData().add(new XYChart.Data(6.9, 289.8));
        series.getData().add(new XYChart.Data(9.9, 287.1));
        series.getData().add(new XYChart.Data(0.9, -9));
        series.getData().add(new XYChart.Data(3.2, 150.8));
        series.getData().add(new XYChart.Data(4.8, 20.8));
        series.getData().add(new XYChart.Data(7.3, -42.3));
        series.getData().add(new XYChart.Data(1.8, 81.4));
        series.getData().add(new XYChart.Data(7.3, 110.3));
        series.getData().add(new XYChart.Data(2.7, 41.2));
        
        sc.setPrefSize(500, 400);
        sc.getData().add(series);
        final VBox box = new VBox();
        final HBox hd = new HBox();
        
        final Button add = new Button("Adicionar Series");
        final Button remove  = new Button("Remover Series");
        
        hd.setSpacing(10);
        hd.getChildren().addAll(add, remove);
        
        box.getChildren().addAll(sc,hd);
        hd.setPadding(new Insets(10,10,10,50));
       
        add.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                if (sc.getData() == null) {
                    sc.setData(FXCollections.<XYChart.Series<Number,
                            Number>>observableArrayList());
                }
                ScatterChart.Series<Number, Number> series
                        = new ScatterChart.Series<>();
                series.setName("Option " + (sc.getData().size() + 1));
                for (int i = 0; i < 100; i++) {
                    series.getData().add(
                            new ScatterChart.Data<>(Math.random() * 100,
                                    Math.random() * 500));
                }
                sc.getData().add(series);
            }
        });
        
        remove.setOnAction((ActionEvent e) -> {
            if (!sc.getData().isEmpty())
                sc.getData().remove((int)(
                    Math.random()*(sc.getData().size()-1)));
        });

       
        Scene scene = new Scene(sc);
        
        
        primaryStage.setTitle("Grafico de Dispersao");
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
