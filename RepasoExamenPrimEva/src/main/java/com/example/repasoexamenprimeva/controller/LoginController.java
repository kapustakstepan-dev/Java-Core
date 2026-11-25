package com.example.repasoexamenprimeva.controller;


import com.example.repasoexamenprimeva.TiendaApplication;
import com.example.repasoexamenprimeva.data.DataSet;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable, EventHandler<ActionEvent> {

    @FXML
    private Button btnLogin, btnRegistrar;

    @FXML
    private CheckBox checkRecordar;

    @FXML
    private TextField editCorreo, editPass;

    @FXML
    private Text textWarning;



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        //this es objeto de EventHandler
        btnLogin.setOnAction(this);
        btnRegistrar.setOnAction(this);
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        if (actionEvent.getSource() == btnLogin){
            Object[] loginData = DataSet.getLogin(editCorreo.getText(), editPass.getText());
            int perfil = (int) loginData[1];
            if (perfil == -1){
                textWarning.setFill(Color.RED);
                textWarning.setText("Login incorrecto");
                return;
            }

            textWarning.setFill(Color.GREEN);
            textWarning.setText("Login correcto");
            String fxml = (perfil ==0) ? "admin-view.fxml" : "user-view.fxml";
            FXMLLoader loader = new FXMLLoader(TiendaApplication.class.getResource(fxml));
            try {
                Parent root = loader.load();
                if (perfil == 0){
                    AdminController adminController = loader.getController();
                    adminController.setUser((String) loginData[0]);
                } else {
                    UserController userController = loader.getController();
                    userController.setUser((String) loginData[0]);
                }
                Stage stage = (Stage) btnLogin.getScene().getWindow();
                stage.setScene(new Scene(root));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else if (actionEvent.getSource() == btnRegistrar){
            FXMLLoader loader = new FXMLLoader(TiendaApplication.class.getResource("register-view.fxml"));
            try {
                Parent root = loader.load();
                Stage stage = (Stage) btnRegistrar.getScene().getWindow();
                stage.setScene(new Scene(root));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
