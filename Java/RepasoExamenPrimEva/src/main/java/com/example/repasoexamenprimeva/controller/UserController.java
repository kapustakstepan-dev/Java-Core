package com.example.repasoexamenprimeva.controller;

import com.example.repasoexamenprimeva.TiendaApplication;
import com.example.repasoexamenprimeva.data.DataSet;
import com.example.repasoexamenprimeva.model.Product;
import com.example.repasoexamenprimeva.model.ResponseProduct;
import com.example.repasoexamenprimeva.model.User;
import com.google.gson.Gson;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.concurrent.Task;
import javafx.concurrent.WorkerStateEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.function.Predicate;


public class UserController implements Initializable {

    @FXML
    private Button btnComprar, btnLOGOUT, btnVaciar, btnVerCarito;

    @FXML
    private TableColumn<?, ?> colID, colNombre, colPrecio;

    @FXML
    private TextField editFiltrar;

    @FXML
    private TableView<Product> tableViewProd;

    @FXML
    private Text txtTotal;

    private User user;
    private Task<List<Product>> listTask;
    private ObservableList<Product> productObservableList;
    private FilteredList<Product> filteredListProducts;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        instances();
        initGUI();
        actions();
    }

    private void instances() {
        listTask = new Task<List<Product>>() {
            @Override
            protected List<Product> call() throws Exception {
                try {
                    HttpClient client = HttpClient.newHttpClient();
                    HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://dummyjson.com/products"))
                            .GET().build();
                    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                    String body = response.body();
                    Gson gson = new Gson();
                    //transforma desde Testo a objetos
                    ResponseProduct responseProduct = gson.fromJson(body, ResponseProduct.class);
                    return responseProduct.getProducts();
                } catch (IOException e){
                    System.out.println(e.getMessage());
                }
                return new ArrayList<Product>();
            }
        };

    }

    private void initGUI() {
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("title"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("price"));

        listTask.setOnSucceeded(new EventHandler<WorkerStateEvent>() {
            @Override
            public void handle(WorkerStateEvent workerStateEvent) {
                productObservableList = FXCollections.observableList(listTask.getValue());
                filteredListProducts = new FilteredList<>(productObservableList);
                tableViewProd.setItems(filteredListProducts);
            }
        });
        Thread thread = new Thread(listTask);
        thread.setDaemon(true);
        thread.start();
    }

    private void actions() {
        editFiltrar.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observableValue, String oldValue, String newValue) {
                filteredListProducts.setPredicate(new Predicate<Product>() {
                    @Override
                    public boolean test(Product product) {
                        return product.getTitle().contains(newValue);
                    }
                });
            }
        });

        btnComprar.setOnAction(actionEvent -> {
            Product productSel = tableViewProd.getSelectionModel().getSelectedItem();
            if (productSel == null){
                mostrarAlert(Alert.AlertType.WARNING,"Aviso","No hay producto seleccionado");
                return;
            }
            user.getCarrito().add(productSel);
            productSel.setStock(productSel.getStock() - 1);
            tableViewProd.refresh();
            if (productSel.getStock() == 0){
                productObservableList.remove(productSel);
                return;
            }
            tableViewProd.getSelectionModel().select(null);
            mostrarFormato();
            mostrarAlert(Alert.AlertType.INFORMATION,"Carrito",
                    productSel.getTitle() +" anidido al carrito");
        });

        btnVaciar.setOnAction(actionEvent -> {
            if (user.getCarrito().isEmpty()){
                mostrarAlert(Alert.AlertType.WARNING,"Aviso", "El carito es vacio");
                return;
            }
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Vaciar carrito");
            confirmation.setContentText("Seguro que quieres vaciar el carrito?");
            Optional<ButtonType> response = confirmation.showAndWait();
            if (response.isPresent() && response.get() == ButtonType.OK){
                user.getCarrito().clear();
                mostrarFormato();
            }
        });

        btnVerCarito.setOnAction(actionEvent -> {
            if (user.getCarrito().isEmpty()){
                mostrarAlert(Alert.AlertType.WARNING, "Aviso","Carrito es vacio");
                return;
            }
            ListView<Product> listView = new ListView<>(user.getCarrito());
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Carrito de " + user.getName());
            alert.setHeaderText(String.format("Productos: %d   Total: %.2f euros",
                    user.getCarrito().size(), user.getTotalCarrito()));
            alert.getDialogPane().setContent(listView);
            alert.showAndWait();
        });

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

    private void mostrarFormato(){
        txtTotal.setText(String.format("Total: %.2f euros (%d)",user.getTotalCarrito(), user.getCarrito().size()));
    }

    private void mostrarAlert(Alert.AlertType type, String titulo, String mensaje){
        Alert alert = new Alert(type);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    public void setUser(String mail){
        this.user = DataSet.getUser(mail);
        mostrarFormato();
    }
}
