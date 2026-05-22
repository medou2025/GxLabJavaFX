module GxLabJavaFX {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires java.sql;
	requires java.desktop;
	requires javafx.graphics;
	requires javafx.base;
	
	opens application to javafx.graphics, javafx.fxml;

    opens application.model to javafx.base;

    exports application;
    exports application.model;
}