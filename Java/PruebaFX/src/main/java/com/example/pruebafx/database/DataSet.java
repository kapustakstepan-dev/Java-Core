package com.example.pruebafx.database;

import com.example.pruebafx.model.Product;
import com.example.pruebafx.model.User;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

public class DataSet {

    private static ObservableList<User> userObservableList = FXCollections.observableArrayList();
    private static ObservableList<Product> productObservableList = FXCollections.observableArrayList();

    public static void initUserList(){
        if (!userObservableList.isEmpty()) return;
        userObservableList.add(new User(1,"admin", "admin", "1234"));
        userObservableList.add(new User(2,"user","user","1234"));
    }

    public static User getLogin(String mail, String pass){
        for (User user : userObservableList){
            if (user.getCorreo().equalsIgnoreCase(mail) && user.getPass().equals(pass)){
                return user;
            }
        }
        return null;
    }



    public static boolean addProducts(List<Product> products){
        if (!productObservableList.isEmpty()){
            return false;
        }
        productObservableList.addAll(products);
        return true;
    }




    public static ObservableList<User> getUserObservableList() {
        return userObservableList;
    }

    public static void setUserObservableList(ObservableList<User> userObservableList) {
        DataSet.userObservableList = userObservableList;
    }

    public static ObservableList<Product> getProductObservableList() {
        return productObservableList;
    }

    public static void setProductObservableList(ObservableList<Product> productObservableList) {
        DataSet.productObservableList = productObservableList;
    }



}
