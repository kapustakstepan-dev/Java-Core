package com.example.repasoexamenprimeva.controller;

import com.example.repasoexamenprimeva.TiendaApplication;
import com.example.repasoexamenprimeva.data.DataSet;
import com.example.repasoexamenprimeva.model.User;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;


public class RegisterController implements Initializable {

    @FXML
    private Button btnRegistrar;

    @FXML
    private Button btnVolver;

    @FXML
    private CheckBox checkRecordar;

    @FXML
    private ComboBox<String> comboProfile;

    @FXML
    private TextField editMail;

    @FXML
    private TextField editName;

    @FXML
    private TextField editPass;

    @FXML
    private TextField editRecPass;

    @FXML
    private TextField editSurname;

    @FXML
    private Spinner<Integer> spinnerAge;

    @FXML
    private Text txtWarning;

    private AdminController adminController;
    private ObservableList<String> profileList;
    private SpinnerValueFactory<Integer> spinnerValueFactory;

    public void setAdminController(AdminController adminController){
        this.adminController = adminController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        instances();
        initGUI();
        actions();
    }

    private void instances() {
        //creamos spinnerValueFactory
        spinnerValueFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(18,99,18,1);
        //creamos profileList solamente como lista con 2 valores
        profileList = FXCollections.observableArrayList("Admin", "User");
    }

    private void initGUI() {
        //metemos spinnerValueFactory al nuesto spinner
        spinnerAge.setValueFactory(spinnerValueFactory);
        //anidimos nuestra lista profileList al comboProfile
        comboProfile.setItems(profileList);
    }

    private void actions() {
        btnVolver.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                int seleccionindexCombo = comboProfile.getSelectionModel().getSelectedIndex();
                String name = editName.getText();
                String surname = editSurname.getText();
                String mail = editMail.getText();
                String pass = editPass.getText();
                String pass2 = editRecPass.getText();

                if (name.isEmpty() && surname.isEmpty()&& mail.isEmpty()&&pass.isEmpty()&&pass2.isEmpty()
                        &&seleccionindexCombo>-1){
                    mostrarAlerta(Alert.AlertType.ERROR, "ERROR","Faltan los datos");
                    return;
                }
                if (!pass.equalsIgnoreCase(pass2)){
                    mostrarAlerta(Alert.AlertType.ERROR, "ERROR","No coinciden los pass");
                    return;
                }

                User user = new User(name,surname,mail,pass,seleccionindexCombo);
                if (DataSet.addUser(user)){
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Registrado",
                            "User " + name + " con mail: " + mail+ " esta registrado");
                    Stage stage = (Stage) btnRegistrar.getScene().getWindow();
                    if (adminController!= null){
                        stage.close();
                    } else {
                        FXMLLoader loader = new FXMLLoader(TiendaApplication.class.getResource("login-view.fxml"));
                        try {
                            Parent root = loader.load();
                            stage.setScene(new Scene(root));
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                } else {
                    mostrarAlerta(Alert.AlertType.ERROR, "Error", "Ya existe un usuario con el correo " + mail);
                }

            }
        });
        btnRegistrar.setOnAction(actionEvent -> volver());
    }
    private void volver(){
        Stage stage = (Stage) btnRegistrar.getScene().getWindow();

        if (adminController !=null){
            adminController.refreshNumbers();
            stage.close();
        } else {
            FXMLLoader loader = new FXMLLoader(TiendaApplication.class.getResource("main-view.fxml"));
            try {
                Parent root = loader.load();
                stage.setScene(new Scene(root));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje){
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
