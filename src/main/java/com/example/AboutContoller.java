package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class AboutContoller {

    @FXML
    void onClickBackButton(ActionEvent event) {
        App.setRoot("mainScene");
    }

}
