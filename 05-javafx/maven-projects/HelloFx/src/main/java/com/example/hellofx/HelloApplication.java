package com.example.hellofx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        //Stage stage1 = new Stage();
        Group root = new Group();
        Scene scene = new Scene(root, Color.BLACK);

        //Image icon = new Image("Imagem colada.png");
        //stage.getIcons().add(icon);
        stage.setWidth(400);
        stage.setHeight(400);
        stage.setResizable(false);
        stage.setTitle("Programando em JAVAFX!!");

       // stage.setX(45);
        //stage.setY(45);
        stage.setFullScreen(true);

        stage.setScene(scene);
        stage.show();
    }
}
