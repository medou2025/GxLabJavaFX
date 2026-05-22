package application.ui;

import javafx.scene.control.*;
import javafx.scene.layout.*;

public class HeaderView {

    public static VBox create(
            TextField searchField,
            ComboBox<String> boxSearchResult,
            ComboBox<String> boxSearchAdresse,
            ComboBox<String> boxSearchEtab,
            CheckBox chkOnlyRR,
            Label lblFilterStats,
            Label lblCount,
            Button btnNew
    ) {

        Label lblTitle = new Label("Registre GeneXpert - CDTMR Agadir");
        lblTitle.setStyle("-fx-font-size:22px;-fx-font-weight:bold;-fx-text-fill:#1565c0;");

        Label lblSub = new Label("Suivi des analyses GeneXpert et statistiques");
        lblSub.setStyle("-fx-font-size:12px;-fx-text-fill:#666666;");

        VBox header = new VBox(5, lblTitle, lblSub);
        header.setStyle("-fx-padding:10 15 10 15;-fx-background-color:white;");

        HBox filters = new HBox(10,
                searchField,
                boxSearchResult,
                boxSearchAdresse,
                boxSearchEtab,
                chkOnlyRR,
                lblFilterStats,
                btnNew
        );

        VBox topBox = new VBox(10, filters, lblCount);
        topBox.setStyle("-fx-padding:8;");

        return new VBox(header, topBox);
    }
}