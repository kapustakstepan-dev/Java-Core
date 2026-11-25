package com.example.pruebafx.controller;

import com.example.pruebafx.model.Product;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class DetailController implements Initializable {
    @FXML
    private Text txtName, txtPrice, txtCategory, txtDescription;

    @FXML
    private Button btnVolver;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        btnVolver.setOnAction(actionEvent -> {
            Stage stage = (Stage) btnVolver.getScene().getWindow();
            stage.close();
        });
    }

    public void setProducts(Product product){
        txtName.setText(product.getTitle());
        txtPrice.setText(product.getPrice() + "euros");
        txtCategory.setText(product.getCategory());
        txtDescription.setText(product.getDescription());
    }
}
