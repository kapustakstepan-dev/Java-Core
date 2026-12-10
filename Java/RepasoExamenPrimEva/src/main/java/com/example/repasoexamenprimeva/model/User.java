package com.example.repasoexamenprimeva.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class User {

    private long id;
    private String name, surname, mail, pass;
    private int profile;
    private ObservableList<Product> carrito = FXCollections.observableArrayList();

    public User(String name, String surname, String mail, String pass, int profile) {
        this.name = name;
        this.surname = surname;
        this.mail = mail;
        this.pass = pass;
        this.profile = profile;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public int getProfile() {
        return profile;
    }

    public void setProfile(int profile) {
        this.profile = profile;
    }

    public ObservableList<Product> getCarrito() {
        return carrito;
    }

    public void setCarrito(ObservableList<Product> carrito) {
        this.carrito = carrito;
    }

    @Override
    public String toString() {
        return name + " " + surname;
    }

    public double getTotalCarrito(){
        return carrito.stream().mapToDouble(Product::getPrice).sum();
    }

}
