package application.ui;

import application.model.Patient;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class TableConfig {

    public static void createPatientColumns(TableView<Patient> table) {

        table.getColumns().clear();

        TableColumn<Patient, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Patient, String> colDate = new TableColumn<>("Date");
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));

        TableColumn<Patient, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));

        TableColumn<Patient, String> colPrenom = new TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        
        TableColumn<Patient, String> colSexe = new TableColumn<>("Sexe");
        colSexe.setCellValueFactory(new PropertyValueFactory<>("sexe"));

        TableColumn<Patient, String> colAge = new TableColumn<>("Age");
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));

        TableColumn<Patient, String> colAdresse = new TableColumn<>("Adresse");
        colAdresse.setCellValueFactory(new PropertyValueFactory<>("adresse"));

        TableColumn<Patient, String> colEtab = new TableColumn<>("Etablissement");
        colEtab.setCellValueFactory(new PropertyValueFactory<>("etablissement"));

        TableColumn<Patient, String> colLat = new TableColumn<>("Num LAT");
        colLat.setCellValueFactory(new PropertyValueFactory<>("numLat"));

        TableColumn<Patient, String> colResultat1 = new TableColumn<>("Résultat 1");
        colResultat1.setCellValueFactory(new PropertyValueFactory<>("resultat1"));

        TableColumn<Patient, String> colResultat2 = new TableColumn<>("Résultat 2");
        colResultat2.setCellValueFactory(new PropertyValueFactory<>("resultat2"));

        TableColumn<Patient, String> colBacillo1 = new TableColumn<>("Bacillo 1");
        colBacillo1.setCellValueFactory(new PropertyValueFactory<>("nomBacillo1"));

        TableColumn<Patient, String> colDiagnostic = new TableColumn<>("Diagnostic");
        colDiagnostic.setCellValueFactory(new PropertyValueFactory<>("diagnostic"));

        TableColumn<Patient, String> colIrv = new TableColumn<>("IRV");
        colIrv.setCellValueFactory(new PropertyValueFactory<>("irv"));

        TableColumn<Patient, String> colDejaTub = new TableColumn<>("Déjà traité");
        colDejaTub.setCellValueFactory(new PropertyValueFactory<>("dejaTuberculeux"));

        TableColumn<Patient, String> colSource = new TableColumn<>("Source");
        colSource.setCellValueFactory(new PropertyValueFactory<>("sourceDb"));
        
        TableColumn<Patient, String> colRemarque =
                new TableColumn<>("Remarque");

        colRemarque.setCellValueFactory(
                new PropertyValueFactory<>("remarque")
        );

        TableColumn<Patient, ?> groupPatient =
                new TableColumn<>("Patient");

        table.getColumns().addAll(
                colId,
                colDate,
                colNom,
                colPrenom,
                colSexe,
                colAge,
                colIrv,
                colDejaTub,
                colAdresse,
                colEtab,
                colDiagnostic,
                colLat,
                colResultat1,
                colResultat2,
                colBacillo1,                
                colRemarque,               
                colSource
        );
        
        colId.setPrefWidth(55);
        colDate.setPrefWidth(130);

        colNom.setPrefWidth(120);
        colPrenom.setPrefWidth(120);

        colAdresse.setPrefWidth(160);
        colEtab.setPrefWidth(160);

        colResultat1.setPrefWidth(240);
        colResultat2.setPrefWidth(240);

        colRemarque.setPrefWidth(220);
    }
}