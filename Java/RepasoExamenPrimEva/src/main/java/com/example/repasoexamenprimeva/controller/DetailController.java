package com.example.repasoexamenprimeva.controller;

import com.example.repasoexamenprimeva.model.User;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class DetailController implements Initializable {
    @FXML
    private Button btnCerrar;

    @FXML
    private Text txtApellido;

    @FXML
    private Text txtCorreo;

    @FXML
    private Text txtNombre;

    @FXML
    private Text txtPerfil;

    private User user;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        btnCerrar.setOnAction(actionEvent -> {
            Stage stage = (Stage) btnCerrar.getScene().getWindow();
            stage.close();
        });
    }
    public void setUser(User user){
        txtNombre.setText(user.getName());
        txtApellido.setText(user.getSurname());
        txtCorreo.setText(user.getMail());
        txtPerfil.setText(user.getProfile() == 0 ? "Admin" : "User");
    }

}
