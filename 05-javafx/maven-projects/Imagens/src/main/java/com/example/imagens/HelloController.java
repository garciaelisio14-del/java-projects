package com.example.imagens;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Objects;

public class HelloController {
    @FXML
    Button myButton;
    @FXML
    ImageView imageView;

    Image image = new Image(Objects.requireNonNull(getClass().getResourceAsStream("@../../../../../download.jpeg")));

    public void displayImage(){
        imageView.setImage(image);
    }
}
