package com.example.data;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class HelloController {
    @FXML
    private Label myLabel;

    @FXML
    private DatePicker myData;

    public void getData(ActionEvent actionEvent) {
        LocalDate myDate = myData.getValue();
        String myFormatter = myDate.format(DateTimeFormatter.ofPattern("MMM-dd-yyyy"));
        myLabel.setText(myFormatter);
       // myLabel.setText(myDate.toString());

    }
}
