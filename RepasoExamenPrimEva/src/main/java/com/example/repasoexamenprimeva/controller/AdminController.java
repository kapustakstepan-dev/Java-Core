package com.example.repasoexamenprimeva.controller;

import com.example.repasoexamenprimeva.data.DataSet;
import javafx.fxml.Initializable;

import java.net.URL;
import java.util.ResourceBundle;

public class AdminController implements Initializable {
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }



    public void setUser(String mail){
        this.user = DataSet.getUser(mail);
        txtName.setText("Bienvenido " + user.getName());
    }
}
