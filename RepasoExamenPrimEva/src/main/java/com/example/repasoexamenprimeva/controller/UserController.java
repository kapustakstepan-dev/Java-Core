package com.example.repasoexamenprimeva.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;


public class UserController {

    @FXML
    private Button btnComprar, btnLOGOUT, btnVaciar, btnVerCarito;

    @FXML
    private TableColumn<?, ?> colID, colNombre, colPrecio;

    @FXML
    private TextField editFiltrar;

    @FXML
    private TableView<?> tableViewProd;

    @FXML
    private Text txtTotal;

}
