package com.example.trocarcor;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class HelloController {
    @FXML
    private Pane myPane;

    @FXML
    private ColorPicker myColor;


    public void changeColor(ActionEvent actionEvent) {
        Color myColo = myColor.getValue();
        myPane.setBackground(new Background(new BackgroundFill(myColo,null,null)));
    }
}
