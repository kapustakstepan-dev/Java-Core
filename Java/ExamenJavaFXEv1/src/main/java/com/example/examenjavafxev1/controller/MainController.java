package com.example.examenjavafxev1.controller;

import com.example.examenjavafxev1.JokeApplication;
import com.example.examenjavafxev1.model.Joke;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML
    private Button btnCategory,btnFavorites,btnRandom,btnViewFavorites;

    @FXML
    private ComboBox<String> comboCategory;

    @FXML
    private ImageView imageView;

    @FXML
    private ListView<Joke> listView;

    private ObservableList<Joke> jokeObservableList = FXCollections.observableArrayList();
    private ObservableList<Joke> favoriteJokeObservableList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        imageView.setImage(new Image("https://api.chucknorris.io/img/chucknorris_logo_coloured_small%402x.png"));
        listView.setItems(jokeObservableList);
        loadCategories();

        btnRandom.setOnAction(actionEvent -> {
            try {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create("https://api.chucknorris.io/jokes/random"))
                        .GET().build();
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                JSONObject jsonObject = new JSONObject(response.body());
                String joke = jsonObject.getString("value");
                jokeObservableList.add(new Joke(joke));
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        btnCategory.setOnAction(actionEvent -> {
            String categySel = comboCategory.getValue();
            if (categySel == null){
                mostrarAlert(Alert.AlertType.WARNING,"Aviso","No hay categorias seleccionada");
                return;
            }

            try {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create("https://api.chucknorris.io/jokes/random?category=" + categySel))
                        .GET().build();
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                JSONObject jsonObject = new JSONObject(response.body());
                String jokeCategory = jsonObject.getString("value");
                jokeObservableList.addAll(new Joke(jokeCategory));
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        btnFavorites.setOnAction(actionEvent -> {
            Joke jokeSel = listView.getSelectionModel().getSelectedItem();
            if (jokeSel == null){
                mostrarAlert(Alert.AlertType.WARNING,"Aviso","No hay jokes favoritos");
                return;
            }

            if (!jokeSel.isFavorite()){
                jokeSel.setFavorite(true);
                favoriteJokeObservableList.add(jokeSel);
                mostrarAlert(Alert.AlertType.INFORMATION, "Indormation" ,
                        "Has aniadino el joke ("+ jokeSel+") al lista favoritos");
            } else {
                mostrarAlert(Alert.AlertType.WARNING, "Aviso" ,
                        "El joke ="+ jokeSel+" ya estaba en la lista de favoritos");
            }
        });

        btnViewFavorites.setOnAction(actionEvent -> {
            if (favoriteJokeObservableList.isEmpty()){
                mostrarAlert(Alert.AlertType.WARNING, "aviso" , "La lista de favoritos es vacia");
                return;
            }

            try {
                FXMLLoader loader = new FXMLLoader(JokeApplication.class.getResource("detail-view.fxml"));
                Parent root = loader.load();
                Stage stage = new Stage();
                DetailController detailController = loader.getController();
                detailController.setListView(new ListView<>(favoriteJokeObservableList));
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.setScene(new Scene(root));

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void loadCategories(){
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.chucknorris.io/jokes/categories"))
                    .GET().build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JSONArray jsonArray = new JSONArray(response.body());
            ObservableList<String> category = FXCollections.observableArrayList();
            for (int i = 0; i < jsonArray.length(); i++) {
                category.addAll(jsonArray.getString(i));
            }
            comboCategory.setItems(category);
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        } catch (InterruptedException e) {
            throw new RuntimeException(e.getMessage());
        }
    }



    private void mostrarAlert(Alert.AlertType type, String title, String messaje){
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setTitle(title);
        alert.setContentText(messaje);
        alert.showAndWait();
    }

}
