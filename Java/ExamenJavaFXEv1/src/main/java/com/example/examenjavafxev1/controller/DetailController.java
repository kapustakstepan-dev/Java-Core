package com.example.examenjavafxev1.controller;

import com.example.examenjavafxev1.model.Joke;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;

import java.net.URL;
import java.util.ResourceBundle;

public class DetailController implements Initializable {
    @FXML
    private ListView<Joke> listView;

    private ObservableList<Joke> observableList;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        observableList = FXCollections.observableArrayList();

    }

    public ListView<Joke> getListView() {
        return listView;
    }

    public void setListView(ListView<Joke> listView) {
        this.listView = listView;
    }
}
