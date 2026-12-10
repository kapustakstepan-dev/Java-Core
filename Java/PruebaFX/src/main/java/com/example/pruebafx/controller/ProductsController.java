package com.example.pruebafx.controller;

import com.example.pruebafx.TiendaApplication;
import com.example.pruebafx.database.DataSet;
import com.example.pruebafx.model.Product;
import com.example.pruebafx.model.ResponceProduct;
import com.example.pruebafx.model.User;
import com.google.gson.Gson;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.ResourceBundle;

public class ProductsController implements Initializable {
    private static final String URL_PRODUCTS = "https://dummyjson.com/products?limit=0";

    @FXML
    private TableView<Product> tableView;

    @FXML
    private TableColumn<?,?> colID, colName,colPrice;

    @FXML
    private ComboBox<String> comboCategory;

    @FXML
    private Button btnFiltrar, btnVerDetalle;

    private User user;
    private ObservableList<String> listCategorias;
    private FilteredList<Product> productFilteredList;
    private Task<List<Product>> listTask;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        instances();
        initGUI();
        actions();
    }

    private void instances() {
        listCategorias = FXCollections.observableArrayList("beauty", "fragrances", "furniture", "groceries", "Todo");

        productFilteredList = new FilteredList<>(DataSet.getProductObservableList());

        listTask = new Task<List<Product>>() {
            @Override
            protected List<Product> call() throws Exception {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder().uri(URI.create(URL_PRODUCTS))
                        .GET().build();
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                String body = response.body();
                Gson gson = new Gson();
                ResponceProduct responceProduct = gson.fromJson(body, ResponceProduct.class);
                return responceProduct.getProductList();
            }
        };
    }

    private void initGUI() {
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("title"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));

        comboCategory.setItems(listCategorias);
        comboCategory.getSelectionModel().select("Todo");

        tableView.setItems(productFilteredList);

        if (DataSet.getProductObservableList().isEmpty()){
            listTask.setOnSucceeded(event -> DataSet.addProducts(listTask.getValue()));
            listTask.setOnFailed(event -> listTask.getException().printStackTrace());

            Thread thread = new Thread(listTask);
            thread.setDaemon(true);
            thread.start();

        }

    }

    private void actions() {
        btnFiltrar.setOnAction(actionEvent -> {
            String category = comboCategory.getSelectionModel().getSelectedItem();
            if (category == null){
                mostrarAlerta(Alert.AlertType.WARNING,"Aviso","Categoria sin elegir");
                return;
            }
            if (category.equals("Todo")){
                productFilteredList.setPredicate(null);
            } else {
                productFilteredList.setPredicate(product -> product.getCategory().equals(category));
            }
        });

        btnVerDetalle.setOnAction(actionEvent -> {
            Product productSel = tableView.getSelectionModel().getSelectedItem();
            if (productSel == null){
                mostrarAlerta(Alert.AlertType.WARNING, "Aviso", "Selecciona un producto de la tabla");
                return;
            }
            FXMLLoader loader = new FXMLLoader(TiendaApplication.class.getResource("detail-view.fxml"));

            try {
                Parent root = loader.load();
                DetailController detailController = loader.getController();
                detailController.setProducts(productSel);
                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.showAndWait();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        });

    }

    public void mostrarAlerta(Alert.AlertType type, String title, String messenge){
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(messenge);
        alert.setHeaderText(null);
        alert.showAndWait();
    }

    public void setUser(User user){
        this.user = user;
    }
}
