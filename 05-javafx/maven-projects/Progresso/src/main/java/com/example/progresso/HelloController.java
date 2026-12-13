package com.example.progresso;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

import java.math.BigDecimal;
import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {
    @FXML
    private ProgressBar myBar;

    @FXML
    private Label myLabel;

    @FXML
    private Button myBotao;

    BigDecimal progress;


    public void increaseProgress() {
        if (progress.doubleValue() < 1) {
            progress = new BigDecimal(String.format("%.2f", progress.doubleValue() + 0.1));
            System.out.println(progress.doubleValue());
            myBar.setProgress(progress.doubleValue());
            myLabel.setText(Double.toString((int)Math.round(progress.doubleValue()* 100)) + "%");

        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        myBar.setStyle(" -fx-accent:red;");

    }
}
