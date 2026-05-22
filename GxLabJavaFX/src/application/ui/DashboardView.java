package application.ui;

import javafx.scene.control.Button;

import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;


public class DashboardView {

    public static GridPane create(
            Label lblTopEtabPositivite,
            Label lblTopEtabCas,
            Label lblTopAdresse,
            Label lblJour,
            Label lblSemaine,
            Label lblMois,
            Label lblAnnee,
            Label lblTestsJour,
            Label lblPosJour,
            Label lblRrJour,
            Label lblCartouchesJour,
            Label lblCartouchesAnnee,
            Label lblTxJour,
            Label lblTxMois,
            Label lblTxAnnee,
            Label lblTopBacilloTravail,
            Label lblTopBacilloPositif,
            Label lblAlertBacillo,
            Label lblStock,
            Button btnAddStock
           
    ) {

        GridPane statsPane = new GridPane();

        statsPane.setHgap(20);
        statsPane.setVgap(10);

        statsPane.setStyle(
                "-fx-padding:10;"
              + "-fx-background-color:#f4f4f4;"
        );

        statsPane.add(new Label("Top taux positivité :"), 0, 0);
        statsPane.add(lblTopEtabPositivite, 1, 0);

        statsPane.add(new Label("Plus de cas positifs :"), 2, 0);
        statsPane.add(lblTopEtabCas, 3, 0);

        statsPane.add(new Label("Adresse plus touchée :"), 0, 1);
        statsPane.add(lblTopAdresse, 1, 1);

        statsPane.add(new Label("Aujourd'hui :"), 0, 2);
        statsPane.add(lblJour, 1, 2);

        statsPane.add(new Label("Semaine :"), 2, 2);
        statsPane.add(lblSemaine, 3, 2);

        statsPane.add(new Label("Mois :"), 0, 3);
        statsPane.add(lblMois, 1, 3);

        statsPane.add(new Label("Année :"), 2, 3);
        statsPane.add(lblAnnee, 3, 3);
        
        statsPane.add(new Label("Tests aujourd'hui :"), 0, 5);
        statsPane.add(lblTestsJour, 1, 5);

        statsPane.add(new Label("GX positifs aujourd'hui :"), 2, 5);
        statsPane.add(lblPosJour, 3, 5);

        statsPane.add(new Label("RR aujourd'hui :"), 0, 6);
        statsPane.add(lblRrJour, 1, 6);

        statsPane.add(new Label("Cartouches utilisées :"), 2, 6);
        statsPane.add(lblCartouchesJour, 3, 6);

        statsPane.add(new Label("Tx positivité jour :"), 0, 7);
        statsPane.add(lblTxJour, 1, 7);

        statsPane.add(new Label("Tx positivité mois :"), 2, 7);
        statsPane.add(lblTxMois, 3, 7);

        statsPane.add(new Label("Tx positivité année :"), 0, 8);
        statsPane.add(lblTxAnnee, 1, 8);

        statsPane.add(new Label("Top bacillo activité :"), 0, 4);
        statsPane.add(lblTopBacilloTravail, 1, 4);

        statsPane.add(new Label("Top bacillo positifs :"), 2, 4);
        statsPane.add(lblTopBacilloPositif, 3, 4);

        statsPane.add(new Label("Résultats en attente :"), 2, 8);
        statsPane.add(lblAlertBacillo, 3, 8);
        
        statsPane.add(new Label("Cartouches année :"), 0, 9);
        statsPane.add(lblCartouchesAnnee, 1, 9);
        
        statsPane.add(new Label("Stock cartouches :"), 2, 9);
        statsPane.add(lblStock, 3, 9);
        statsPane.add(btnAddStock, 4, 9);

        return statsPane;
    }
}