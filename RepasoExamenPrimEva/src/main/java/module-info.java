module com.example.repasoexamenprimeva {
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
    requires java.net.http;
    requires com.google.gson;

    opens com.example.repasoexamenprimeva to javafx.fxml;
    exports com.example.repasoexamenprimeva;
    exports com.example.repasoexamenprimeva.controller;
    opens com.example.repasoexamenprimeva.controller to javafx.fxml;
    exports com.example.repasoexamenprimeva.model;
    opens com.example.repasoexamenprimeva.model to com.google.gson, java.base;
}