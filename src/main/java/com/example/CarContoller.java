package com.example;

import java.time.LocalDate;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class CarContoller {

    @FXML
    private TableColumn<Car, String> brandCol;

    @FXML
    private TableView<Car> carTable;

    @FXML
    private TableColumn<Car, Boolean> climateCol;

    @FXML
    private TableColumn<Car, Integer> fuelCol;

    @FXML
    private TableColumn<Car, String> plateCol;

    @FXML
    private TableColumn<Car, Integer> priceCol;

    @FXML
    private TableColumn<Car, LocalDate> validityCol;

    @FXML
    private TableColumn<Car, Integer> yearCol;

    @FXML
    void onClickBackButton(ActionEvent event) {
        App.setRoot("mainScene");
    }

    @FXML
    void initialize() {
        List<Car> carList = Storage.readContent();
        plateCol.setCellValueFactory(new PropertyValueFactory<>("plate"));
        brandCol.setCellValueFactory(new PropertyValueFactory<>("brand"));
        yearCol.setCellValueFactory(new PropertyValueFactory<>("year"));
        fuelCol.setCellValueFactory(new PropertyValueFactory<>("fuel"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        climateCol.setCellValueFactory(new PropertyValueFactory<>("climate"));
        validityCol.setCellValueFactory(new PropertyValueFactory<>("validityDate"));
        carTable.getItems().addAll(carList);
    }

}
