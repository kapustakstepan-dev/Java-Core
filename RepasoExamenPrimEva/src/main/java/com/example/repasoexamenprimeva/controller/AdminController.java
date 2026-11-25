package com.example.repasoexamenprimeva.controller;

import com.example.repasoexamenprimeva.TiendaApplication;
import com.example.repasoexamenprimeva.data.DataSet;
import com.example.repasoexamenprimeva.model.User;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class AdminController implements Initializable {

    @FXML
    private Button btnADD;

    @FXML
    private Button btnDATAIL;

    @FXML
    private Button btnLOGOUT;

    @FXML
    private Button btnREMOVE;

    @FXML
    private ListView<User> listView;

    @FXML
    private Text txtAdmins;

    @FXML
    private Text txtName;

    @FXML
    private Text txtUsers;

    private User user;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        listView.setItems(DataSet.getListUser());
        refreshNumbers();
        actions();
    }

    private void actions() {

        //ADD
        btnADD.setOnAction(actionEvent -> {
            FXMLLoader loader = new FXMLLoader(TiendaApplication.class.getResource("register-view.fxml"));
            try {
                Parent root = loader.load();
                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.initModality(Modality.APPLICATION_MODAL); // bloquea la ventada anterior
                stage.show();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        //REMOVE
        btnREMOVE.setOnAction(actionEvent -> {
            User userDel = listView.getSelectionModel().getSelectedItem();
            if (userDel == null){
                mostrarAlerta(Alert.AlertType.WARNING, "Aviso", "Selecciona algun usuario");
                return;
            }
            if (userDel == user){
                mostrarAlerta(Alert.AlertType.WARNING, "Aviso", "No se puede borrar si mismo");
                return;
            }

            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Borrar user");
            confirmation.setContentText("Quieres borrar a " + userDel +"?");
            Optional<ButtonType> response = confirmation.showAndWait();
            if (response.isPresent() && response.get() == ButtonType.OK){
                DataSet.removeUser(userDel);
                refreshNumbers();
            }

        });

        //DETAIL
        btnDATAIL.setOnAction(actionEvent -> {
            User userDel = listView.getSelectionModel().getSelectedItem();
            if (userDel == null){
                mostrarAlerta(Alert.AlertType.WARNING, "Aviso", "Selecciona algun ususario de la lista");
                return;
            }

            FXMLLoader loader = new FXMLLoader(TiendaApplication.class.getResource("detail-view.fxml"));
            try {
                Parent root = loader.load();
                DetailController detailController = loader.getController();
                detailController.setUser(userDel);
                Stage stage = new Stage();
                stage.setTitle("Detalle");
                stage.setScene(new Scene(root));
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.showAndWait();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        //LOG OUT
        btnLOGOUT.setOnAction(actionEvent -> {
            FXMLLoader loader = new FXMLLoader(TiendaApplication.class.getResource("login-view.fxml"));
            try {
                Parent root = loader.load();
                Stage stage = (Stage) btnLOGOUT.getScene().getWindow();
                stage.setScene(new Scene(root));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

    }

    public void mostrarAlerta(Alert.AlertType type, String titulo, String mensaje){
        Alert alert = new Alert(type);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    public void refreshNumbers(){
        txtUsers.setText("Total de usuruarios es: " + DataSet.getListUser().size());
        txtAdmins.setText("Total de usuruarios es: " + DataSet.getAdmins());
    }

    public void setUser(String mail){
        this.user = DataSet.getUser(mail);
        txtName.setText("Bienvenido " + user.getName());
    }
}
