package application.ui;

import javafx.scene.control.Accordion;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.Control;
import javafx.scene.control.TabPane;
import javafx.scene.control.Label;

public class UiStyle {

    public static void styleButton(Button b) {

        b.setPrefWidth(160);
        b.setPrefHeight(34);

        b.setStyle(
                "-fx-background-color:#1976d2;"
              + "-fx-text-fill:white;"
              + "-fx-font-weight:bold;"
              + "-fx-background-radius:8;"
              + "-fx-cursor:hand;"
        );
    }

    public static void styleTable(TableView<?> table) {

        table.setStyle(
                "-fx-font-size:12px;"
              + "-fx-selection-bar:#90caf9;"
              + "-fx-selection-bar-non-focused:#c5cae9;"
        );

        table.setFixedCellSize(28);
    }
    
    public static void styleInput(Control c) {

        c.setPrefHeight(34);

        c.setStyle(
            "-fx-background-radius:8;"
          + "-fx-border-radius:8;"
          + "-fx-border-color:#cfd8dc;"
          + "-fx-background-color:white;"
          + "-fx-padding:4 8 4 8;"
        );
    }
    
    public static void styleButtons(Button... buttons) {

        for (Button b : buttons) {
            styleButton(b);
        }
    }
    
    public static void styleInputs(Control... controls) {

        for (Control c : controls) {
            styleInput(c);
        }
    }
    
    public static void styleMiniButton(Button b) {

        b.setPrefSize(34, 34);

        b.setStyle(
                "-fx-background-color:#1976d2;"
              + "-fx-text-fill:white;"
              + "-fx-font-size:16px;"
              + "-fx-font-weight:bold;"
              + "-fx-background-radius:8;"
              + "-fx-cursor:hand;"
        );
    }
    
    public static void styleTabs(TabPane tabs) {

        tabs.setStyle(

            "-fx-tab-min-height:36;"
          + "-fx-tab-max-height:36;"
          + "-fx-font-size:13px;"
        );

        tabs.lookupAll(".tab").forEach(t -> {

            t.setStyle(
                "-fx-background-color:#e3f2fd;"
              + "-fx-background-radius:10 10 0 0;"
              + "-fx-padding:6 16 6 16;"
            );
        });
    }
    
    public static void styleAccordion(Accordion acc) {

        acc.setStyle(
                "-fx-background-color:transparent;"
        );

        acc.lookupAll(".titled-pane").forEach(node -> {

            node.setStyle(
                    "-fx-text-fill:#0d47a1;"
            );
        });
    }
    
    public static Label label(String text) {

        Label l = new Label(text);

        l.setStyle(
                "-fx-font-size:12px;"
              + "-fx-font-weight:bold;"
              + "-fx-text-fill:#37474f;"
        );

        return l;
    }
}