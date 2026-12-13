/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package barra_rolagem;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Orientation;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollBar;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 *
 * @author elisiogarcia
 */
public class Barra_Rolagem extends Application {
    
    final ScrollBar sc = new ScrollBar();
    final Image[] images = new Image[5];
    final ImageView[] pics = new ImageView[5];
    final VBox vb = new VBox();
    DropShadow shadow = new DropShadow();
    
    
    @Override
    public void start(Stage primaryStage) {
        /**
        ScrollBar br = new ScrollBar();
        br.setMin(0);
        br.setMax(100);
        br.setValue(45);
        br.setOrientation(Orientation.VERTICAL);
        
        StackPane root = new StackPane();
        root.getChildren().add(br);*/
        
        Group root = new Group();
        Scene scene = new Scene(root,180,180);
        scene.setFill(Color.BLACK);
        primaryStage.setScene(scene);
        primaryStage.setTitle("ScrollBar");
        root.getChildren().addAll(vb,sc);
        
        shadow.setColor(Color.GREY);
        shadow.setOffsetX(2);
        shadow.setOffsetY(2);
        
        vb.setLayoutX(5);
        vb.setSpacing(10);        
        
        sc.setLayoutX(scene.getWidth()-sc.getHeight());
        sc.setMin(0);
        sc.setOrientation(Orientation.VERTICAL);
        sc.setPrefHeight(180);
        sc.setMax(360);
        
        String[] nomesImagens = {
            "download.jpeg",
            "download (1).jpeg", 
            "download (2).jpeg",
            "download (3).jpeg",
            "images.jpeg"
        };
        
        for (int i = 0; i < 5; i++) {
            final Image image;
            image = images[i] =
                    new Image(getClass().getResourceAsStream(nomesImagens[i]));
                    final ImageView pic = pics[i] =
                      new ImageView(images[i]);
                    pic.setEffect(shadow);
                    vb.getChildren().add(pics[i]);
        }
        sc.valueProperty().addListener((observable, oldValue, newValue) -> {
            vb.setLayoutY(-newValue.doubleValue());
        });
        
        primaryStage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
