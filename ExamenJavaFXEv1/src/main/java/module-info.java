module com.example.examenjavafxev1 {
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
    requires org.json;

    opens com.example.examenjavafxev1 to javafx.fxml;
    exports com.example.examenjavafxev1;

    opens com.example.examenjavafxev1.controller to javafx.fxml;
    exports com.example.examenjavafxev1.controller;

    exports com.example.examenjavafxev1.model;
    opens com.example.examenjavafxev1.model to com.google.gson, javafx.base, javafx.fxml;
}