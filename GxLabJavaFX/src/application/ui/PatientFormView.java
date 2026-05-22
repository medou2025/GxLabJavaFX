package application.ui;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import application.Main;

public class PatientFormView {

	public static Accordion createTabs(
            Main app,
            DateTimeFormatter dtf
    ) {

		Accordion accordion = new Accordion();

       

        VBox tabPatient = new VBox(8);
        HBox adrBox = new HBox(5,
                app.boxAdresse,
                app.btnRemoveAdresseMain
        );

        HBox.setHgrow(app.boxAdresse, Priority.ALWAYS);

        app.boxAdresse.setMaxWidth(Double.MAX_VALUE);
        
        HBox etabBox = new HBox(5,
                app.boxEtablissement,
                app.btnRemoveEtabMain
        );

        HBox.setHgrow(app.boxEtablissement, Priority.ALWAYS);

        app.boxEtablissement.setMaxWidth(Double.MAX_VALUE);


        tabPatient.getChildren().addAll(
        		
        		UiStyle.label("ID Patient"),app.txtId,
        		UiStyle.label("Date"), app.txtDate,
        		UiStyle.label("Nom"), app.txtNom,
        		UiStyle.label("Prénom"), app.txtPrenom,
        		UiStyle.label("Age"), app.txtAge,
        		UiStyle.label("Sexe"), app.boxSexe,
        		UiStyle.label("Téléphone"), app.txtTel,
        		UiStyle.label("Adresse"),
        		adrBox,
                new HBox(5, app.txtNewAdresseMain, app.btnAddAdresseMain),
                
                
                UiStyle.label("Etablissement"),
                
                etabBox,
                new HBox(5, app.txtNewEtabMain, app.btnAddEtabMain),
                
                UiStyle.label("Déjà tuberculeux"), app.boxDejaTub,
                UiStyle.label("IRV / HIV"), app.boxHiv,
                UiStyle.label("Diagnostic"), app.boxDiagnostic,
                UiStyle.label("Mois traitement"), app.boxTraitement,
                UiStyle.label("Num LAT"), app.txtLat
        );

        
        VBox tabPrelev1 = new VBox(8);
        tabPrelev1.getChildren().addAll(
        		UiStyle.label("Nature échantillon 1"), app.boxNature1,
        		UiStyle.label("Qualité crachat 1"), app.boxQualite1,
        		UiStyle.label("Date réception 1"), new HBox(5, app.txtDateRec1, app.dateButton(app.txtDateRec1, dtf)),
        		UiStyle.label("Nom bacillo 1"),app.boxBacillo1,
                new HBox(5, app.txtNewBacillo, app.btnAddBacillo),
                UiStyle.label("Résultat 1"), app.boxResultat1,
                UiStyle.label("Date résultat 1"), new HBox(5, app.txtDateR1, app.dateButton(app.txtDateR1, dtf)),
                UiStyle.label("Date transmission 1"), new HBox(5, app.txtDateTr1, app.dateButton(app.txtDateTr1, dtf))
        );

        VBox tabPrelev2 = new VBox(8);
        tabPrelev2.getChildren().addAll(
        		UiStyle.label("Nature échantillon 2"), app.boxNature2,
        		UiStyle.label("Qualité crachat 2"), app.boxQualite2,
        		UiStyle.label("Date réception 2"), new HBox(5, app.txtDateRec2, app.dateButton(app.txtDateRec2, dtf)),
        		UiStyle.label("Nom bacillo 2"), app.boxBacillo2,
        		UiStyle.label("Résultat 2"), app.boxResultat2,
        		UiStyle.label("Date résultat 2"), new HBox(5, app.txtDateR2, app.dateButton(app.txtDateR2, dtf)),
        		UiStyle.label("Date transmission 2"), new HBox(5, app.txtDateTr2, app.dateButton(app.txtDateTr2, dtf))
        );

        VBox tabRemarque = new VBox(8);
        tabRemarque.getChildren().addAll(
        		UiStyle.label("Remarque"), app.txtRemarque
        );
        
        tabPatient.setStyle(
                "-fx-background-color:white;"
              + "-fx-background-radius:12;"
              + "-fx-padding:15;"
              + "-fx-border-color:#e0e0e0;"
              + "-fx-border-radius:12;"
        );

        tabPrelev1.setStyle(
                "-fx-background-color:white;"
              + "-fx-background-radius:12;"
              + "-fx-padding:15;"
              + "-fx-border-color:#e0e0e0;"
              + "-fx-border-radius:12;"
        );

        tabPrelev2.setStyle(
                "-fx-background-color:white;"
              + "-fx-background-radius:12;"
              + "-fx-padding:15;"
              + "-fx-border-color:#e0e0e0;"
              + "-fx-border-radius:12;"
        );

        tabRemarque.setStyle(
                "-fx-background-color:white;"
              + "-fx-background-radius:12;"
              + "-fx-padding:15;"
              + "-fx-border-color:#e0e0e0;"
              + "-fx-border-radius:12;"
        );

        TitledPane p1 =
                new TitledPane("Patient", tabPatient);

        TitledPane p2 =
                new TitledPane("Prélèvement 1", tabPrelev1);

        TitledPane p3 =
                new TitledPane("Prélèvement 2", tabPrelev2);

        TitledPane p4 =
                new TitledPane("Remarques", tabRemarque);

        accordion.getPanes().addAll(p1, p2, p3, p4);

        accordion.setExpandedPane(p1);
        return accordion;
        
        

        
    }
	
	
}