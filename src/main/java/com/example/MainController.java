package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class MainController {

    @FXML
    void onClickABoutButton(ActionEvent event) {
        App.setRoot("aboutScene");
    }

    @FXML
    void onClickCarButton(ActionEvent event) {
        App.setRoot("carScene");
    }

     @FXML
    void onClickExitButton(ActionEvent event) {
        System.exit(0);
    }
}
