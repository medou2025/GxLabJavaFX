package application.service;

import application.Main;

public class SearchHandlers {

    public static void init(Main app,
                            javafx.scene.control.TextField searchField) {

        searchField.textProperty().addListener((obs, oldVal, newVal) -> {

            app.advancedFilter(newVal);
        });

        app.boxSearchResult.setOnAction(e -> {

            app.advancedFilter(searchField.getText());

            app.updateFilterStats();
        });

        app.boxSearchAdresse.setOnAction(e -> {

            app.advancedFilter(searchField.getText());

            app.updateFilterStats();
        });

        app.boxSearchEtab.setOnAction(e -> {

            app.advancedFilter(searchField.getText());

            app.updateFilterStats();
        });

        app.chkOnlyRR.setOnAction(e ->
                app.advancedFilter(searchField.getText())
        );
    }
}