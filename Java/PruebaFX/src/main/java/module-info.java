module com.example.pruebafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires java.desktop;
    requires java.net.http;
    requires com.google.gson;

    opens com.example.pruebafx to javafx.fxml;
    exports com.example.pruebafx;

    opens com.example.pruebafx.controller to javafx.fxml;
    exports com.example.pruebafx.controller;

    opens com.example.pruebafx.model to com.google.gson, javafx.base;
    exports com.example.pruebafx.model;

    exports com.example.pruebafx.database;
}