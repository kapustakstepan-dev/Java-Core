package com.example.pruebafx.controller;

import com.example.pruebafx.TiendaApplication;
import com.example.pruebafx.database.DataSet;
import com.example.pruebafx.model.User;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable, EventHandler<ActionEvent> {

    @FXML
    private TextField editMail,editPass;

    @FXML
    private Button btnLogin;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        btnLogin.setOnAction(this);
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        if (actionEvent.getSource() == btnLogin){
            String mail = editMail.getText();
            String pass = editPass.getText();

            if (mail.isEmpty() && pass.isEmpty()){
                mostrarAlerta(Alert.AlertType.WARNING,"Aviso","Hay cambos sin datos");
                return;
            }
            User user = DataSet.getLogin(mail,pass);
            if (user == null){
                mostrarAlerta(Alert.AlertType.WARNING,"Aviso","No existe user");
                return;
            }

            FXMLLoader loader = new FXMLLoader(TiendaApplication.class.getResource("products-view.fxml"));
            try {
                Parent root = loader.load();
                ProductsController productsController = new ProductsController();
                productsController.setUser(user);
                Stage stage = (Stage) btnLogin.getScene().getWindow();
                stage.setScene(new Scene(root));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }


        }
    }

    private void mostrarAlerta(Alert.AlertType type, String title, String messenge){
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(messenge);
        alert.showAndWait();
    }
}
