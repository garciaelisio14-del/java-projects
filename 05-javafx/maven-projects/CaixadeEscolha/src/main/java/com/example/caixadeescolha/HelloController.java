package com.example.caixadeescolha;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController  implements Initializable {
    @FXML
    private Label myLabel;

    @FXML
    private ChoiceBox<String> myChoice;

    private String[] food = {"pizza", "sushi", "ramen"};


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        myChoice.getItems().addAll(food);
        myChoice.setOnAction(this::getFood);
    }

    public void getFood(ActionEvent event){
        String myFood = myChoice.getValue();
        myLabel.setText(myFood);
    }
}
