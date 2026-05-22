package application;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.scene.control.Alert;
import javafx.scene.layout.HBox;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.application.Platform;
import javafx.scene.control.Accordion;

import application.dao.PatientDAO;
import application.dao.SettingsDAO;
import application.model.Patient;
import application.service.ArchiveService;
import application.service.BackupService;
import application.service.ComboBoxInitializer;
import application.service.DashboardStats;
import application.service.FormActions;
import application.service.FormDefaults;
import application.service.GraphHandlers;
import application.service.PrintService;
import application.service.SearchHandlers;
import application.service.StatsHandlers;
import application.service.StatsService;
import application.ui.ActionButtonsView;
import application.ui.DashboardView;
import application.ui.HeaderView;
import application.ui.PatientFormView;
import application.ui.TableConfig;
import application.ui.TableStyler;
import application.ui.UiStyle;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.CheckMenuItem;
import javafx.beans.property.SimpleStringProperty;

import javafx.stage.FileChooser;
import java.io.File;
import javafx.scene.chart.PieChart;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.chart.LineChart;
import javafx.scene.web.WebView;
import java.util.HashSet;
import java.util.Set;





public class Main extends Application {
	
	public Label lblCount = new Label();
	
	
	
	Label lblTopEtabPositivite = new Label();
	Label lblTopEtabCas = new Label();
	Label lblTopAdresse = new Label();

	Label lblJour = new Label();
	Label lblSemaine = new Label();
	Label lblMois = new Label();
	Label lblAnnee = new Label();

	Label lblTopBacilloTravail = new Label();
	Label lblTopBacilloPositif = new Label();
	
	Label lblTestsJour = new Label();
	Label lblPosJour = new Label();
	Label lblRrJour = new Label();
	Label lblCartouchesJour = new Label();
	
	Label lblTxJour = new Label();
	Label lblTxMois = new Label();
	Label lblTxAnnee = new Label();
	
	Label lblFilterStats = new Label();
	
	Label lblAlertBacillo = new Label();
	
	public TextField txtId = new TextField();
	
	Label lblCartouchesAnnee = new Label("-");
	
	Label lblStock = new Label();
	Button btnAddStock = new Button("Ajouter Stock");
	
	
	
	
	Stage formStage;
	VBox formBox;

    public TableView<Patient> table = new TableView<>();
    
    public ObservableList<Patient> data = FXCollections.observableArrayList();
    
    
    
    public TextField txtDate = new TextField();
    public TextField txtAge = new TextField();
    public TextField txtTel = new TextField();
    public TextField txtNom = new TextField();
    public TextField txtPrenom = new TextField();
    public TextField txtLat = new TextField();
    public ComboBox<String> boxAdresse = new ComboBox<>();
    public ComboBox<String> boxEtablissement = new ComboBox<>();
    
    public Button btnGraphFilter = new Button("Graph filtres");
    public Button btnGraphEtab = new Button("Graph Etablissements");
    public Button btnGraphEvolution = new Button("Evolution tests");
    public Button btnHeatmapAdresse = new Button("Heatmap Adresse");
    public Button btnMapTop7 = new Button("Map DEpistage");
    
    public Button btnAdd = new Button("Ajouter");
    public Button btnUpdate = new Button("Modifier");
    public Button btnDelete = new Button("Supprimer");
    public Button btnNew = new Button("Nouveau");
    public Button btnRefresh = new Button("Actualiser");
    Button btnPrint = new Button("Imprimer résultat");
    public Button btnBacilloStats = new Button("Stats Bacillos");
    public Button btnMedecinStats = new Button("Stats Médecins");
    Button btnChooseDb = new Button("Choisir DB");
    Button btnBackup = new Button("Backup DB");
    Button btnOpenBackup = new Button("Ouvrir backup");
    Button btnRestoreBackup = new Button("Restaurer backup");
    Button btnStats = new Button("Statistiques");
    
    
    Button btnCleanDoctors = new Button("Corriger médecins");

    public TextField txtNewAdresseMain = new TextField();
    public TextField txtNewEtabMain = new TextField();
    
    public TextField searchField = new TextField();

    public Button btnAddAdresseMain = new Button("+");
    public Button btnRemoveAdresseMain = new Button("-");

    public Button btnAddEtabMain = new Button("+");
    public Button btnRemoveEtabMain = new Button("-");
    
    public TextField txtDateR1 = new TextField();
    public TextField txtDateR2 = new TextField();
    public TextField txtDateRec1 = new TextField();
    public TextField txtDateTr1 = new TextField();
    public TextField txtDateRec2 = new TextField();
    public TextField txtDateTr2 = new TextField();
    public TextField txtRemarque = new TextField();

    public ComboBox<String> boxDejaTub = new ComboBox<>();
    public ComboBox<String> boxHiv = new ComboBox<>();
    public ComboBox<String> boxDiagnostic = new ComboBox<>();
    public ComboBox<String> boxTraitement = new ComboBox<>();
    public ComboBox<String> boxResultat2 = new ComboBox<>();
    public ComboBox<String> boxQualite2 = new ComboBox<>();
    public ComboBox<String> boxNature2 = new ComboBox<>();

    public ComboBox<String> boxSexe = new ComboBox<>();
    public ComboBox<String> boxResultat1 = new ComboBox<>();
    public ComboBox<String> boxQualite1 = new ComboBox<>();
    public ComboBox<String> boxNature1 = new ComboBox<>();
    
    public ComboBox<String> boxBacillo1 = new ComboBox<>();
    public ComboBox<String> boxBacillo2 = new ComboBox<>();
    
    public ComboBox<String> boxSearchResult = new ComboBox<>();
    public ComboBox<String> boxSearchAdresse = new ComboBox<>();
    public ComboBox<String> boxSearchEtab = new ComboBox<>();

    public CheckBox chkOnlyRR = new CheckBox("RR ");

    public TextField txtNewBacillo = new TextField();

    public Button btnAddBacillo = new Button("+");
    public Button btnRemoveBacillo = new Button("-");
    
    public Accordion tabs;
    
    
    
    public int selectedId = -1;
    private static class YearStats {
        int tests = 0;
        int positifs = 0;
        int rr = 0;
        int negatifs = 0;
        int erreurs = 0;
        int invalides = 0;
        int nonRecu = 0;
    }
    private static class BacilloStats {

        int tests = 0;
        int positifs = 0;
        int rr = 0;
        int erreurs = 0;
    }
    private static class BacilloRow {
        String bacillo;
        String tests;
        String positifs;
        String rr;
        String erreurs;
        String taux;
        String txErreur;

        BacilloRow(String bacillo, String tests, String positifs, String rr,
                   String erreurs, String taux, String txErreur) {
            this.bacillo = bacillo;
            this.tests = tests;
            this.positifs = positifs;
            this.rr = rr;
            this.erreurs = erreurs;
            this.taux = taux;
            this.txErreur = txErreur;
        }
    }
    
    private static class MedecinStats {
        int demandes = 0;
        int positifs = 0;
        int rr = 0;
    }
    
    public void refreshDashboard() {

        DashboardStats s =
                StatsService.buildDashboard(data);

        lblTopEtabPositivite.setText(s.topEtabPositivite);
        lblTopEtabCas.setText(s.topEtabCas);
        lblTopAdresse.setText(s.topAdresse);

        lblJour.setText(s.jour);
        lblSemaine.setText(s.semaine);
        lblMois.setText(s.mois);
        lblAnnee.setText(s.annee);

        lblTestsJour.setText(s.testsJour);
        lblPosJour.setText(s.posJour);
        lblRrJour.setText(s.rrJour);
        lblCartouchesJour.setText(s.cartouchesJour);
        lblCartouchesAnnee.setText(s.cartouchesAnnee);

        lblTxJour.setText(s.txJour);
        lblTxMois.setText(s.txMois);
        lblTxAnnee.setText(s.txAnnee);

        lblTopBacilloTravail.setText(s.topBacilloTravail);
        lblTopBacilloPositif.setText(s.topBacilloPositif);
        
        
        
    }
    
    private void countMedecin(HashMap<String, MedecinStats> map, String remarque, String r1, String r2) {

        if (remarque == null || remarque.trim().isEmpty()) return;

        String med = normalizeDoctorName(remarque);

        MedecinStats ms = map.getOrDefault(med, new MedecinStats());

        ms.demandes++;

        if (StatsService.isRealPositive(r1) || StatsService.isRealPositive(r2)) {
            ms.positifs++;
        }

        if (StatsService.isRR(r1) || StatsService.isRR(r2)) {
            ms.rr++;
        }

        map.put(med, ms);
    }
    
 
    public void showBacilloStats() {

        HashMap<String, BacilloStats> map = new HashMap<>();

        for (Patient p : data) {
            countBacillo(map, p.getNomBacillo1(), p.getResultat1());
            countBacillo(map, p.getNomBacillo2(), p.getResultat2());
        }

        ObservableList<BacilloRow> rows = FXCollections.observableArrayList();

        map.entrySet().stream()
            .sorted((a, b) -> Integer.compare(b.getValue().tests, a.getValue().tests))
            .forEach(entry -> {

                BacilloStats bs = entry.getValue();

                double tx = 0;
                if (bs.tests > 0) {
                    tx = bs.positifs * 100.0 / bs.tests;
                }

                double txErr = 0;
                if (bs.tests > 0) {
                    txErr = bs.erreurs * 100.0 / bs.tests;
                }

                rows.add(new BacilloRow(
                        entry.getKey(),
                        String.valueOf(bs.tests),
                        String.valueOf(bs.positifs),
                        String.valueOf(bs.rr),
                        String.valueOf(bs.erreurs),
                        String.format("%.1f %%", tx),
                        String.format("%.1f %%", txErr)
                ));
            });

        TableView<BacilloRow> tableBacillo = new TableView<>();

        TableColumn<BacilloRow, String> colBac = new TableColumn<>("Bacillo");
        colBac.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().bacillo));

        TableColumn<BacilloRow, String> colTests = new TableColumn<>("Tests");
        colTests.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().tests));

        TableColumn<BacilloRow, String> colPos = new TableColumn<>("Positifs");
        colPos.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().positifs));

        TableColumn<BacilloRow, String> colRR = new TableColumn<>("RR");
        colRR.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().rr));
        
        TableColumn<BacilloRow, String> colErr = new TableColumn<>("Erreurs");
        colErr.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().erreurs));
        
        TableColumn<BacilloRow, String> colTxErr =
                new TableColumn<>("Tx erreur");

        colTxErr.setCellValueFactory(
                c -> new SimpleStringProperty(c.getValue().txErreur)
        );

        TableColumn<BacilloRow, String> colTx = new TableColumn<>("Taux positivité");
        colTx.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().taux));

        tableBacillo.getColumns().addAll(colBac, colTests, colPos, colRR, colErr, colTx,
                colTxErr);
        tableBacillo.setItems(rows);
        tableBacillo.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        Stage stage = new Stage();
        stage.setTitle("Classement Bacillos");

        Scene scene = new Scene(tableBacillo, 700, 400);
        stage.setScene(scene);
        stage.show();
    }
    
    private static class MedecinRow {

        String nom;
        String demandes;
        String positifs;
        String rr;
        String tx;

        public MedecinRow(
                String nom,
                String demandes,
                String positifs,
                String rr,
                String tx
        ) {

            this.nom = nom;
            this.demandes = demandes;
            this.positifs = positifs;
            this.rr = rr;
            this.tx = tx;
        }
    }
    private void countBacillo(HashMap<String, BacilloStats> map, String bacillo, String result) {

        if (bacillo == null || bacillo.trim().isEmpty()) return;
        if (result == null || result.trim().isEmpty() || result.equals("--------------")) return;

        BacilloStats bs = map.getOrDefault(bacillo, new BacilloStats());

        bs.tests++;

        if (StatsService.isRealPositive(result)) {
            bs.positifs++;
        }

        if (StatsService.isRR(result)) {
            bs.rr++;
        }
        if (StatsService.isError(result) || StatsService.isInvalid(result)) {
            bs.erreurs++;
        }

        map.put(bacillo, bs);
    }

   public Button dateButton( TextField field, DateTimeFormatter dtf) {
        Button btn = new Button("Add");
        UiStyle.styleMiniButton(btn);
        
        btn.setOnAction(e -> field.setText(dtf.format(LocalDateTime.now())));
        return btn;
    }
   
   
    
   

   public void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
   public void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Succès");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void clearDates() {
        txtDateRec1.clear();
        txtDateR1.clear();
        txtDateTr1.clear();

        txtDateRec2.clear();
        txtDateR2.clear();
        txtDateTr2.clear();
    }
    
   
    
    
    
    private String getTopKey(HashMap<String, Integer> map) {

        String best = "-";
        int max = 0;

        for (String key : map.keySet()) {
            int val = map.get(key);

            if (val > max) {
                max = val;
                best = key + " (" + val + ")";
            }
        }

        return best;
    }
    
    
    
    
    
    
    private void showStatsAdvanced() {

        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Statistiques avancées");

        CheckBox chkDate = new CheckBox("Filtrer par date");
        DatePicker dpStart = new DatePicker();
        DatePicker dpEnd = new DatePicker();

        CheckBox chkAdresse = new CheckBox("Filtrer par adresse");
        ComboBox<String> boxAdresseStats = new ComboBox<>();
        
        Button btnAddAdresse = new Button("+");
        Button btnRemoveAdresse = new Button("-");

        TextField txtNewAdresse = new TextField();
        txtNewAdresse.setPromptText("Nouvelle adresse");

        CheckBox chkEtab = new CheckBox("Filtrer par établissement d'envoi");
        ComboBox<String> boxEtabStats = new ComboBox<>();
        
        CheckBox chkDiagnostic = new CheckBox("Filtrer par diagnostic");
        ComboBox<String> boxDiagnosticStats = new ComboBox<>();

        boxDiagnosticStats.setPrefWidth(260);

        boxDiagnosticStats.getItems().addAll(
                "Diagnostic de RR chez un patient atteint de TB confirmée",
                "Diagnostic initial chez un cas présumé TB pulmonaire",
                "Diagnostic initial chez un cas présumé TB Extra-pulmonaire"
        );
        
        Button btnAddEtab = new Button("+");
        Button btnRemoveEtab = new Button("-");

        TextField txtNewEtab = new TextField();
        txtNewEtab.setPromptText("Nouvel établissement");

        CheckBox chkDejaTraite = new CheckBox("Filtrer par déjà traité");
        ComboBox<String> boxDejaTraiteStats = new ComboBox<>();
        boxDejaTraiteStats.getItems().addAll("Inc", "Non", "Oui");

        CheckBox chkVih = new CheckBox("Filtrer par VIH / IRV");
        ComboBox<String> boxVihStats = new ComboBox<>();
        boxVihStats.getItems().addAll(
                "Inc",
                "Non",
                "Oui Ancienne",
                "Oui Nouveau"
        );

        CheckBox chkResultat1 = new CheckBox("Calculer Résultat 1");
        CheckBox chkResultat2 = new CheckBox("Calculer Résultat 2");

        chkResultat1.setSelected(true);
        chkResultat2.setSelected(true);

        boxAdresseStats.setPrefWidth(260);
        boxEtabStats.setPrefWidth(260);

        boxAdresseStats.getItems().addAll(
        		"Agadir Adrar", "Agadir Aghroud", "Agadir Al Qods", "Agadir Amsernate", "Agadir Amsekroud", "Agadir Afoulki", "Agadir Ait Taoukte", "Agadir Aitlmouden", "Agadir Akesri", "Agadir Alma", "Agadir Alwafa", "Agadir Alwifaq1", "Agadir Alwifaq2", "Agadir Anza", "Agadir Aourir", "Agadir Assaka", "Agadir Bensergao", "Agadir Bouargane", "Agadir Dakhla", "Agadir Drarga", "Agadir El Houda", "Agadir El Khyam1 ", "Agadir El Khyam2", "Agadir El Massira", "Agadir Essalam", "Agadir Founty", "Agadir Haut Anza", "Agadir Haut Founty", "Agadir Hay Amzil", "Agadir Hay Charaf", "Agadir Hay El Farah", "Agadir Hay El Wafa", "Agadir Hay Hassani", "Agadir Hay Mohmmadi", "Agadir Hay Waley Laahd", "Agadir Hay Zaytoune", "Agadir IRAK", "Agadir Iligh", "Agadir Ihchache", "Agadir Ighil Ouderdour", "Agadir Imi Ouaddar", "Agadir Imouzzer", "Agadir Imsouane", "Agadir Laazib", "Agadir Les Amicales", "Agadir Najah", "Agadir Quartier Industriel", "Agadir Ryad Salam", "Agadir Sidi youssef", "Agadir Taddart", "Agadir Tagadirt", "Agadir Taghazout", "Agadir Talborjt", "Agadir Tamait izdar", "Agadir Tamait ouflla", "Agadir Tamraght", "Agadir Tamri", "Agadir Tikiouine", "Agadir Tikki", "Agadir Tilila", "Assa", "Boujdour", "Casablanca", "Chichaoua", "Chtouka", "Chtouka Ait baha", "Chtouka Ait Amira", "Chtouka Biougra", "Chtouka Belfaa", "Chtouka Inchaden", "Chtouka Les chalets", "Chtouka Ouad essafa", "Chtouka Sidi bibi", "Chtouka Sidi abdellah", "Chtouka Tin mensour", "Chtouka Imi mqqorn", "Chtouka Ida ougnidif", "Chtouka Massa", "Dakhla", "Elhoceima", "Errachidia", "Essaouira", "Essemara", "Fes", "Guelmim", "Ifni", "Inzegane", "Inzegane Ait melloul", "Inzegane Azerou", "Inzegane Dcheira", "Inzegane Tarrast", "Inzegane Temsia", "Inzegane Jerf", "Inzegane Leqliaa", "Laayoune", "Marrakech", "Ouarzazate", "Prison Ait melloul", "Rabat", "Safi", "Tanger", "Tantan", "Taroudant", "Tarfaya", "Taroudant Oulad taima", "Tata", "Tinghir", "Tiznit", "Zagora"
        );

        boxEtabStats.getItems().addAll(
        		"CDTMR", "CDTMR BIOUGRA", "HH2 Chirurgie", "HH2 Externe", "HH2 P1", "HH2 P2", "HH2 P3 Infecti.", "HH2 P3 Endocrino.", "HH2 P4", "HH2 P6", "HH2 P9", "HH2 P12", "HH2 P13", "HH2 P14", "HH2 ORL", "HH2 Oncologie", "HH2 PEDIATRIE", "HH2 REANIMATION", "HH2 URGENCE", "HH2", "S.P.", "Q.I. C.S", "Hay mohmmadi C.S", "Othman ak. C.S", "Bensergao C.S", "Aghroud C.S", "C.N.S.S.", "Bouargane C.S", "Drarga C.S", "Tikiouine C.S", "Tamraght C.S", "Taghazout C.S", "Imouzzer C.S", "Ikherdidne dr.", "Assaka dr.", "Anza C.S", "Anza Aloulya C.S", "Amsekroud C.S", "Amsernat C.S", "Akesri dr.", "Taddart C.S", "Al qods C.S", "Amskroud C.S", "Talborjt C.S", "Tamri C.S", "Ihachache C.S", "Trik lkhir C.S", "Tamait izdar dr.", "Tamait oufella dr.", "Centre Univ.", "CHP Inzegane", "Hop.Militaire."
        );

        CheckBox chkResultValue = new CheckBox("Filtrer par résultat");
        ComboBox<String> boxResultValueStats = new ComboBox<>();
        
        Button btnAddResult = new Button("+");
        Button btnRemoveResult = new Button("-");

        TextField txtNewResult = new TextField();
        txtNewResult.setPromptText("Nouveau résultat");

        boxResultValueStats.getItems().addAll(
                "MTB détecté Trace",
                "MTB détecté Très Bas",
                "MTB détecté Bas",
                "MTB détecté Moyen",
                "MTB détecté Elevé",
                "RR",
                "MTB non détectées",
                "Erreur",
                "Invalide",
                "Prélèvement Non Reçu"
        );

        Button btnCalc = new Button("Calculer");
        
        

        VBox box = new VBox(10,
                chkDate,
                new Label("Date début"), dpStart,
                new Label("Date fin"), dpEnd,

                chkAdresse,

                new HBox(5,
                        boxAdresseStats,
                        btnRemoveAdresse),

                new HBox(5,
                        txtNewAdresse,
                        btnAddAdresse),
                
                

                chkEtab,
                new HBox(5, boxEtabStats, btnRemoveEtab),
                new HBox(5, txtNewEtab, btnAddEtab),
                
                chkDiagnostic,
                boxDiagnosticStats,

                chkDejaTraite,
                boxDejaTraiteStats,

                chkVih,
                boxVihStats,

                chkResultValue,
                new HBox(5, boxResultValueStats, btnRemoveResult),
                new HBox(5, txtNewResult, btnAddResult),

                chkResultat1,
                chkResultat2,

                btnCalc
        );
        
        
        
        btnAddResult.setOnAction(e -> {
            String val = txtNewResult.getText().trim();

            if (!val.isEmpty() && !boxResultValueStats.getItems().contains(val)) {
                boxResultValueStats.getItems().add(val);
                txtNewResult.clear();
            }
        });

        btnRemoveResult.setOnAction(e -> {
            String val = boxResultValueStats.getValue();

            if (val != null) {
                boxResultValueStats.getItems().remove(val);
            }
        });
        
        btnAddEtab.setOnAction(e -> {
            String val = txtNewEtab.getText().trim();

            if (!val.isEmpty() && !boxEtabStats.getItems().contains(val)) {
                boxEtabStats.getItems().add(val);
                txtNewEtab.clear();
            }
        });

        btnRemoveEtab.setOnAction(e -> {
            String val = boxEtabStats.getValue();

            if (val != null) {
                boxEtabStats.getItems().remove(val);
            }
        });
        
        btnAddAdresse.setOnAction(e -> {

            String val = txtNewAdresse.getText().trim();

            if (!val.isEmpty() &&
                !boxAdresseStats.getItems().contains(val)) {

                boxAdresseStats.getItems().add(val);
                SettingsDAO.saveListValue("adresse", val);

                txtNewAdresse.clear();
            }
        });
        
        btnRemoveAdresse.setOnAction(e -> {

            String val = boxAdresseStats.getValue();

            if (val != null) {

                boxAdresseStats.getItems().remove(val);
                boxSearchAdresse.getItems().remove(val);
                SettingsDAO.deleteListValue("adresse", val);
            }
        });

        dialog.getDialogPane().setContent(box);
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

        btnCalc.setOnAction(e -> {

            int totalPatients = 0;
            int dejaTraiteOui = 0;
            int vihOui = 0;

            int totalTests = 0;
            int positifs = 0;
            int rr = 0;
            int nonDetecte = 0;
            int erreurs = 0;
            int invalides = 0;
            int nonRecu = 0;

            LocalDate start = dpStart.getValue();
            LocalDate end = dpEnd.getValue();
            
            

            for (Patient p : data) {

                if (chkDate.isSelected()) {
                    try {
                        String d = p.getDate();

                        if (d == null || d.length() < 10) continue;

                        LocalDate patientDate = LocalDate.of(
                                Integer.parseInt(d.substring(6, 10)),
                                Integer.parseInt(d.substring(3, 5)),
                                Integer.parseInt(d.substring(0, 2))
                        );

                        if (start != null && patientDate.isBefore(start)) continue;
                        if (end != null && patientDate.isAfter(end)) continue;

                    } catch (Exception ex) {
                        continue;
                    }
                }

                if (chkAdresse.isSelected()) {
                    String adr = boxAdresseStats.getValue();

                    if (adr != null) {
                        String patientAdresse = p.getAdresse();

                        if (patientAdresse == null ||
                            !patientAdresse.toLowerCase().contains(adr.toLowerCase())) {
                            continue;
                        }
                    }
                }

                if (chkEtab.isSelected()) {

                    String et = boxEtabStats.getValue();

                    if (et != null) {

                        String patientEtab = p.getEtablissement();

                        if (patientEtab == null ||
                            !patientEtab.toLowerCase().contains(et.toLowerCase())) {

                            continue;
                        }
                    }
                }
                
                if (chkDejaTraite.isSelected()) {
                    String val = boxDejaTraiteStats.getValue();
                    if (val != null && !val.equals(p.getDejaTuberculeux())) continue;
                }

                if (chkVih.isSelected()) {

                    String val = boxVihStats.getValue();

                    if (val != null &&
                        !val.equals(p.getIrv())) {

                        continue;
                    }
                }

                if (chkResultValue.isSelected()) {
                    String val = boxResultValueStats.getValue();

                    boolean match = false;

                    if (chkResultat1.isSelected() && resultMatches(p.getResultat1(), val)) {
                        match = true;
                    }

                    if (chkResultat2.isSelected() && resultMatches(p.getResultat2(), val)) {
                        match = true;
                    }

                    if (!match) continue;
                }

                
                
                if (chkDiagnostic.isSelected()) {
                    String diag = boxDiagnosticStats.getValue();

                    if (diag != null) {
                        String patientDiag = p.getDiagnostic();

                        if (patientDiag == null ||
                            !patientDiag.toLowerCase().contains(diag.toLowerCase())) {
                            continue;
                        }
                    }
                }
                totalPatients++;

                if (chkDejaTraite.isSelected()) {
                    String dTub = p.getDejaTuberculeux();
                    if (dTub != null && dTub.equalsIgnoreCase("Oui")) {
                        dejaTraiteOui++;
                    }
                }

                if (chkVih.isSelected()) {
                    String vih = p.getIrv();
                    if (vih != null && vih.toLowerCase().contains("oui")) {
                        vihOui++;
                    }
                }

                if (chkResultat1.isSelected()) {
                    int[] r = StatsService.countResult(p.getResultat1());
                    totalTests += r[0];
                    positifs += r[1];
                    rr += r[2];
                    nonDetecte += r[3];
                    erreurs += r[4];
                    invalides += r[5];
                    nonRecu += r[6];
                }

                if (chkResultat2.isSelected()) {
                    int[] r = StatsService.countResult(p.getResultat2());
                    totalTests += r[0];
                    positifs += r[1];
                    rr += r[2];
                    nonDetecte += r[3];
                    erreurs += r[4];
                    invalides += r[5];
                    nonRecu += r[6];
                }
            }

            double positivite = 0;
            if ((positifs + nonDetecte) > 0) {
                positivite = positifs * 100.0 / (positifs + nonDetecte);
            }

            Alert stats = new Alert(Alert.AlertType.INFORMATION);
            stats.setTitle("Statistiques");
            stats.setHeaderText("Résultats statistiques");

            stats.setContentText(
                    "Patients inclus : " + totalPatients + "\n\n" +
                    "Tests calculés : " + totalTests + "\n" +
                    "GX positifs : " + positifs + "\n" +
                    "RR : " + rr + "\n" +
                    "MTB non détectées : " + nonDetecte + "\n" +
                    "Erreurs : " + erreurs + "\n" +
                    "Invalides : " + invalides + "\n" +
                    "Prélèvements non reçus : " + nonRecu + "\n\n" +
                    "Déjà traité Oui : " + dejaTraiteOui + "\n" +
                    "VIH/IRV Oui : " + vihOui + "\n\n" +
                    "Taux positivité : " + String.format("%.2f", positivite) + " %"
            );

            stats.showAndWait();
        });

        dialog.showAndWait();
    }
    
    private boolean resultMatches(String r, String val) {

        if (r == null || val == null) return false;

        if (val.equals("MTB détecté Trace")) return r.contains("Trace");
        if (val.equals("MTB détecté Très Bas")) return r.contains("Tres Bas");
        if (val.equals("MTB détecté Bas")) return r.contains("T(Bas)");
        if (val.equals("MTB détecté Moyen")) return r.contains("Moyen");
        if (val.equals("MTB détecté Elevé")) return r.contains("Eleve");
        if (val.equals("RR")) return r.contains("RR");
        if (val.equals("MTB non détectées")) return r.contains("non détectées");
        if (val.equals("Erreur")) return r.contains("Erreur");
        if (val.equals("Invalide")) return r.contains("invalide");
        if (val.equals("Prélèvement Non Reçu")) return r.contains("Non Reçu");

        return false;
    }
    
    

    @Override
    public void start(Stage primaryStage) {
    	
    	BackupService.createBackup();
    	
    	TableConfig.createPatientColumns(table);
    	UiStyle.styleTable(table);
    	
    	

    	table.setPlaceholder(
    	    new Label("Aucun patient trouvé")
    	);
    		table.widthProperty().addListener((obs, oldVal, newVal) -> {
    		    table.lookupAll(".column-header").forEach(node -> {
    		        node.setStyle(
    		            "-fx-background-color:#1976d2;"
    		          + "-fx-text-fill:white;"
    		          + "-fx-font-weight:bold;"
    		        );
    		    });
    		});
    		
    		
    	
    	enableColumnMenu();
    	SettingsDAO.createSettingsTable();
    	loadPatients();
    	SettingsDAO.createStockTable();
    	refreshStockLabel();
    	
    	txtId.setEditable(false);

    	txtId.setStyle(
    	    "-fx-background-color:#eceff1;"
    	  + "-fx-background-radius:8;"
    	  + "-fx-border-radius:8;"
    	);
    	
        
        

        
        boxSearchResult.getItems().addAll(
                "",
                "Positif",
                "Négatif",
                "RR",
                "Erreur",
                "Invalide",
                "Résultat vide"
        );
        
        Button btnArchive = new Button("Recherche Archive");
        Button btnOldArchive = new Button("Archive 2019-2022");
        Button btnStatsArchive = new Button("Stats Archive");

        boxSearchAdresse.getItems().addAll(boxAdresse.getItems());
        boxSearchEtab.getItems().addAll(boxEtablissement.getItems());
        SettingsDAO.loadListValues(
                boxAdresse,
                boxSearchAdresse,
                boxEtablissement,
                boxSearchEtab,
                boxBacillo1,
                boxBacillo2
        );

        boxSearchResult.setPromptText("Résultat");
        boxSearchAdresse.setPromptText("Adresse");
        boxSearchEtab.setPromptText("Etablissement");
        searchField.setPromptText("Recherche: Nom / Prénom / LAT / ID");

        SearchHandlers.init(this, searchField);

        
        
        TableStyler.applyPatientRowColors(table);

        VBox form = new VBox(8);

        form.setPrefWidth(430);
        form.setMinWidth(420);
        form.setMaxWidth(450);
        form.setSpacing(10);

        form.setStyle("-fx-padding: 10;");

        ScrollPane scroll = new ScrollPane(form);
        scroll.setVisible(false);
        scroll.setManaged(false);
        scroll.setFitToWidth(true);
        scroll.setPrefWidth(450);

        BorderPane root = new BorderPane();

        root.setTop(
                HeaderView.create(
                        searchField,
                        boxSearchResult,
                        boxSearchAdresse,
                        boxSearchEtab,
                        chkOnlyRR,
                        lblFilterStats,
                        lblCount,
                        btnNew
                )
        );

        root.setCenter(table);

        root.setRight(scroll);
        
        
        root.setBottom(
        	    DashboardView.create(
        	        lblTopEtabPositivite,
        	        lblTopEtabCas,
        	        lblTopAdresse,
        	        lblJour,
        	        lblSemaine,
        	        lblMois,
        	        lblAnnee,
        	        lblTestsJour,
        	        lblPosJour,
        	        lblRrJour,
        	        lblCartouchesJour,
        	        lblCartouchesAnnee,
        	        lblTxJour,
        	        lblTxMois,
        	        lblTxAnnee,
        	        lblTopBacilloTravail,
        	        lblTopBacilloPositif,
        	        lblAlertBacillo,
        	        lblStock,
        	        btnAddStock
        	    )
        	);
        txtDate.setPromptText("Date");
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        txtDate.setText(dtf.format(LocalDateTime.now()));
        txtNom.setPromptText("Nom");
        txtPrenom.setPromptText("Prénom");
        txtAge.setPromptText("Age");
        txtTel.setPromptText("Téléphone");
        txtLat.setPromptText("Num LAT");
        
        boxBacillo1.getItems().addAll(
                "Bacillo 1",
                "Bacillo 2",
                "Bacillo 3"
        );

        boxBacillo2.getItems().addAll(
                boxBacillo1.getItems()
        );

        txtNewBacillo.setPromptText("Nouveau bacillo");

        
        
        boxAdresse.getItems().addAll(        		"Agadir Adrar", "Agadir Aghroud", "Agadir Al Qods", "Agadir Amsernate", "Agadir Amsekroud", "Agadir Afoulki", "Agadir Ait Taoukte", "Agadir Aitlmouden", "Agadir Akesri", "Agadir Alma", "Agadir Alwafa", "Agadir Alwifaq1", "Agadir Alwifaq2", "Agadir Anza", "Agadir Aourir", "Agadir Assaka", "Agadir Bensergao", "Agadir Bouargane", "Agadir Dakhla", "Agadir Drarga", "Agadir El Houda", "Agadir El Khyam1 ", "Agadir El Khyam2", "Agadir El Massira", "Agadir Essalam", "Agadir Founty", "Agadir Haut Anza", "Agadir Haut Founty", "Agadir Hay Amzil", "Agadir Hay Charaf", "Agadir Hay El Farah", "Agadir Hay El Wafa", "Agadir Hay Hassani", "Agadir Hay Mohmmadi", "Agadir Hay Waley Laahd", "Agadir Hay Zaytoune", "Agadir IRAK", "Agadir Iligh", "Agadir Ihchache", "Agadir Ighil Ouderdour", "Agadir Imi Ouaddar", "Agadir Imouzzer", "Agadir Imsouane", "Agadir Laazib", "Agadir Les Amicales", "Agadir Najah", "Agadir Quartier Industriel", "Agadir Ryad Salam", "Agadir Sidi youssef", "Agadir Taddart", "Agadir Tagadirt", "Agadir Taghazout", "Agadir Talborjt", "Agadir Tamait izdar", "Agadir Tamait ouflla", "Agadir Tamraght", "Agadir Tamri", "Agadir Tikiouine", "Agadir Tikki", "Agadir Tilila", "Assa", "Boujdour", "Casablanca", "Chichaoua", "Chtouka", "Chtouka Ait baha", "Chtouka Ait Amira", "Chtouka Biougra", "Chtouka Belfaa", "Chtouka Inchaden", "Chtouka Les chalets", "Chtouka Ouad essafa", "Chtouka Sidi bibi", "Chtouka Sidi abdellah", "Chtouka Tin mensour", "Chtouka Imi mqqorn", "Chtouka Ida ougnidif", "Chtouka Massa", "Dakhla", "Elhoceima", "Errachidia", "Essaouira", "Essemara", "Fes", "Guelmim", "Ifni", "Inzegane", "Inzegane Ait melloul", "Inzegane Azerou", "Inzegane Dcheira", "Inzegane Tarrast", "Inzegane Temsia", "Inzegane Jerf", "Inzegane Leqliaa", "Laayoune", "Marrakech", "Ouarzazate", "Prison Ait melloul", "Rabat", "Safi", "Tanger", "Tantan", "Taroudant", "Tarfaya", "Taroudant Oulad taima", "Tata", "Tinghir", "Tiznit", "Zagora"
);
        boxEtablissement.getItems().addAll(        		"CDTMR", "CDTMR BIOUGRA", "HH2 Chirurgie", "HH2 Externe", "HH2 P1", "HH2 P2", "HH2 P3 Infecti.", "HH2 P3 Endocrino.", "HH2 P4", "HH2 P6", "HH2 P9", "HH2 P12", "HH2 P13", "HH2 P14", "HH2 ORL", "HH2 Oncologie", "HH2 PEDIATRIE", "HH2 REANIMATION", "HH2 URGENCE", "HH2", "S.P.", "Q.I. C.S", "Hay mohmmadi C.S", "Othman ak. C.S", "Bensergao C.S", "Aghroud C.S", "C.N.S.S.", "Bouargane C.S", "Drarga C.S", "Tikiouine C.S", "Tamraght C.S", "Taghazout C.S", "Imouzzer C.S", "Ikherdidne dr.", "Assaka dr.", "Anza C.S", "Anza Aloulya C.S", "Amsekroud C.S", "Amsernat C.S", "Akesri dr.", "Taddart C.S", "Al qods C.S", "Amskroud C.S", "Talborjt C.S", "Tamri C.S", "Ihachache C.S", "Trik lkhir C.S", "Tamait izdar dr.", "Tamait oufella dr.", "Centre Univ.", "CHP Inzegane", "Hop.Militaire."
);

        txtNewAdresseMain.setPromptText("Nouvelle adresse");
        txtNewEtabMain.setPromptText("Nouvel établissement");

        ComboBoxInitializer.initResults(boxResultat1, boxResultat2);
        ComboBoxInitializer.initBasicBoxes(
                boxSexe,
                boxDejaTub,
                boxHiv,
                boxDiagnostic,
                boxQualite1,
                boxQualite2,
                boxNature1,
                boxNature2,
                boxTraitement
        );
        
       
    	
  
        FormDefaults.apply(this);
        
        Button btnClearDates = new Button("Vider dates");
        btnClearDates.setOnAction(e -> clearDates());

        tabs = PatientFormView.createTabs(this, dtf);
        
        Platform.runLater(() ->
        UiStyle.styleAccordion(tabs)
        
);
        

     
        
        UiStyle.styleButtons(
                btnAdd,
                btnUpdate,
                btnDelete,
                btnNew,
                btnRefresh,
                btnChooseDb,
                btnGraphEvolution,
                btnMapTop7,
                btnGraphFilter,
                btnGraphEtab,
                btnHeatmapAdresse,
                btnClearDates,
                btnAddStock,
                btnBacilloStats,
                btnMedecinStats,
                btnCleanDoctors,
                btnStats,
                btnBackup,
                btnOpenBackup,
                btnRestoreBackup
            
        );
        
        UiStyle.styleInputs(
                txtDate,
                txtNom,
                txtPrenom,
                txtAge,
                txtTel,
                txtLat,
                txtDateR1,
                txtDateR2,
                txtDateRec1,
                txtDateRec2,
                txtDateTr1,
                txtDateTr2,
                txtRemarque,
                txtNewAdresseMain,
                txtNewEtabMain,
                txtNewBacillo,
                boxAdresse,
                boxEtablissement,
                boxSexe,
                boxDejaTub,
                boxHiv,
                boxDiagnostic,
                boxTraitement,
                boxResultat1,
                boxResultat2,
                boxNature1,
                boxNature2,
                boxQualite1,
                boxQualite2,
                boxBacillo1,
                boxBacillo2,
                searchField,
                boxSearchResult,
                boxSearchAdresse,
                boxSearchEtab,
                chkOnlyRR
        );
        
        UiStyle.styleMiniButton(btnAddAdresseMain);
        UiStyle.styleMiniButton(btnRemoveAdresseMain);

        UiStyle.styleMiniButton(btnAddEtabMain);
        UiStyle.styleMiniButton(btnRemoveEtabMain);

        UiStyle.styleMiniButton(btnAddBacillo);
        UiStyle.styleMiniButton(btnRemoveBacillo);
        
        
        
        
        
        
        
        
        btnArchive.setOnAction(e -> {
        	data = ArchiveService.searchArchive(searchField.getText());
        	table.setItems(data);
        	lblCount.setText("Archives trouvées : " + data.size());
        });
        
        btnOldArchive.setOnAction(e -> {
        	data = ArchiveService.searchOldArchive(searchField.getText());
        	table.setItems(data);
        	lblCount.setText("Anciennes archives trouvées : " + data.size());
        });
        
        btnOpenBackup.setOnAction(e -> {
            try {
                java.awt.Desktop.getDesktop().open(new java.io.File("backup"));
            } catch (Exception ex) {
                ex.printStackTrace();
                showError("Impossible d’ouvrir le dossier backup");
            }
        });
        
        btnBackup.setOnAction(e -> {
            BackupService.createBackup();
            showInfo("Backup créé avec succès");
        });
        
        btnRestoreBackup.setOnAction(e -> {

            FileChooser fc = new FileChooser();

            fc.setInitialDirectory(new File("backup"));

            fc.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter(
                            "SQLite DB",
                            "*.db"
                    )
            );

            File selected =
                    fc.showOpenDialog(primaryStage);

            if (selected == null) return;

            Alert alert = new Alert(
                    Alert.AlertType.CONFIRMATION
            );

            alert.setTitle("Confirmation");
            alert.setHeaderText(null);

            alert.setContentText(
                    "Restaurer cette sauvegarde ?"
            );

            alert.showAndWait().ifPresent(r -> {

            	if (r == ButtonType.OK) {

            	    BackupService.createBackup();

            	    BackupService.restoreBackup(selected);

            	    loadPatients();

            	    showInfo("Backup restauré avec sécurité");
            	}
            });
        });
        
        btnAddStock.setOnAction(e -> {

            TextInputDialog d = new TextInputDialog();

            d.setTitle("Ajouter stock");
            d.setHeaderText(null);
            d.setContentText("Nombre cartouches :");

            d.showAndWait().ifPresent(v -> {

                try {

                    int add = Integer.parseInt(v);

                    int current = SettingsDAO.getStock();

                    SettingsDAO.updateStock(current + add);

                    refreshStockLabel();

                } catch (Exception ex) {

                    showError("Valeur invalide");
                }
            });
        });
       
        btnStatsArchive.setOnAction(e -> {

            HashMap<String, ArchiveService.YearStats> stats =
                    ArchiveService.buildArchiveStats();

            StringBuilder sb = new StringBuilder();

            sb.append("Evolution activité GeneXpert\n\n");

            for (String year : new String[]{
                    "2019","2020","2021","2022","2023","2024","2025"
            }) {

                ArchiveService.YearStats ys = stats.get(year);

                double tx = 0;
                if ((ys.positifs + ys.negatifs) > 0) {
                    tx = ys.positifs * 100.0 / (ys.positifs + ys.negatifs);
                }

                sb.append(year)
                  .append(" : Tests=").append(ys.tests)
                  .append(" | Positifs=").append(ys.positifs)
                  .append(" | RR=").append(ys.rr)
                  .append(" | Négatifs=").append(ys.negatifs)
                  .append(" | Erreurs=").append(ys.erreurs)
                  .append(" | Tx=").append(String.format("%.1f", tx)).append(" %")
                  .append("\n");
            }

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Statistiques Archive");
            alert.setHeaderText("Evolution activité GeneXpert 2019 - 2025");
            alert.setContentText(sb.toString());
            alert.showAndWait();
        });
        
        btnPrint.setOnAction(e -> {

            Patient p = table.getSelectionModel().getSelectedItem();

            if (p == null) {
                showError("Veuillez sélectionner un patient");
                return;
            }

            PrintService.printPatientResult(p);
        });
        
        
        
       
        		GridPane buttonsGrid = ActionButtonsView.create(
        			   
        			    btnAdd,
        			    btnUpdate,
        			    btnDelete,
        			    btnRefresh,
        			    btnChooseDb,
        			    btnBacilloStats,
        			    btnMedecinStats,
        			    btnGraphFilter,
        			    btnGraphEtab,
        			    btnGraphEvolution,
        			    btnHeatmapAdresse,
        			    btnMapTop7,
        			    btnCleanDoctors,
        			    btnStats,
        			    btnClearDates,
        			    btnBackup,
        			    btnOpenBackup,
        			    btnRestoreBackup
        			
        );
        		
        		
        	
        
        btnCleanDoctors.setOnAction(e -> showDoctorNameCleaner());
        
        btnChooseDb.setOnAction(e -> {

            FileChooser fileChooser = new FileChooser();

            fileChooser.setTitle("Choisir base de données SQLite");

            fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("SQLite DB", "*.db")
            );

            File file = fileChooser.showOpenDialog(primaryStage);

            if (file != null) {

                PatientDAO.setDbPath(file.getAbsolutePath());

                SettingsDAO.createSettingsTable();

                loadPatients();

                showInfo("Base de données chargée : " + file.getName());
            }
        });
        
        
        form.getChildren().addAll(
                tabs,
                buttonsGrid,
                lblStock,
                btnAddStock
        );

        scroll.setContent(form);

        scroll.setFitToWidth(true);

        scroll.setStyle(
                "-fx-background:white;"
              + "-fx-background-color:white;"
        );
        
        btnAddAdresseMain.setOnAction(e -> {
            String val = txtNewAdresseMain.getText().trim();
            if (!val.isEmpty() && !boxAdresse.getItems().contains(val)) {
                boxAdresse.getItems().add(val);
                boxSearchAdresse.getItems().add(val);
                boxAdresse.setValue(val);
                SettingsDAO.saveListValue("adresse", val);
                txtNewAdresseMain.clear();
            }
        });
        
        btnRemoveAdresseMain.setOnAction(e -> {

            String val = boxAdresse.getValue();

            if (val != null) {

                boxAdresse.getItems().remove(val);
                boxSearchAdresse.getItems().remove(val);

                SettingsDAO.deleteListValue("adresse", val);
            }
        });

        btnRemoveEtabMain.setOnAction(e -> {

            String val = boxEtablissement.getValue();

            if (val != null) {

                boxEtablissement.getItems().remove(val);
                boxSearchEtab.getItems().remove(val);
                SettingsDAO.deleteListValue("etablissement", val);
            }
        });

        btnAddEtabMain.setOnAction(e -> {
            String val = txtNewEtabMain.getText().trim();
            if (!val.isEmpty() && !boxEtablissement.getItems().contains(val)) {
                boxEtablissement.getItems().add(val);
                boxEtablissement.setValue(val);
                boxSearchEtab.getItems().add(val);
                SettingsDAO.saveListValue("etablissement", val);
                txtNewEtabMain.clear();
            }
        });
        
        

       
        
        btnAddBacillo.setOnAction(e -> {

            String val = txtNewBacillo.getText().trim();

            if (!val.isEmpty()
                    && !boxBacillo1.getItems().contains(val)) {

                boxBacillo1.getItems().add(val);
                boxBacillo2.getItems().add(val);

                boxBacillo1.setValue(val);
                SettingsDAO.saveListValue("bacillo", val);

                txtNewBacillo.clear();
            }
        });
        
        btnRemoveBacillo.setOnAction(e -> {

            String val = boxBacillo1.getValue();

            if (val != null) {

                boxBacillo1.getItems().remove(val);
                boxBacillo2.getItems().remove(val);
                SettingsDAO.deleteListValue("bacillo", val);
                
            }
        });
        
        GraphHandlers.init(this);
        
        
        
        
        
        
        
        StatsHandlers.init(this);
        
        
        btnStats.setOnAction(e -> showStatsAdvanced());
        
        btnNew.setOnAction(e -> {

            FormActions.clearForm(this, dtf);

            showPatientForm(tabs, buttonsGrid);
        });
        
        
        
        
        
        
        
        
        

        table.setOnMouseClicked(event -> {

            Patient p = table.getSelectionModel().getSelectedItem();

            if (p != null) {
                FormActions.loadPatient(this, p);
                showPatientForm(tabs, buttonsGrid);
            }
        });
        
        Scene scene = new Scene(root, 1400, 750);
        
        scene.getStylesheets().add(
                getClass()
                .getResource("app.css")
                .toExternalForm()
        );
        
        scene.getStylesheets().add(
        	    getClass().getResource("tabs.css").toExternalForm()
        	);

        primaryStage.setTitle("Registre GeneXpert - CDTMR Agadir");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private String safe(String s) {
        return s == null ? "" : s;
    }

    public void advancedFilter(String keyword) {

        ObservableList<Patient> filtered = FXCollections.observableArrayList();

        String resultFilter = boxSearchResult.getValue();
        String adrFilter = boxSearchAdresse.getValue();
        String etabFilter = boxSearchEtab.getValue();

        for (Patient p : data) {

            boolean match = true;

            // ===== keyword =====

            if (keyword != null && !keyword.isEmpty()) {

                String k = keyword.toLowerCase();

                match =
                        String.valueOf(p.getId()).contains(k)
                        || p.getNom().toLowerCase().contains(k)
                        || p.getPrenom().toLowerCase().contains(k)
                        || p.getNumLat().toLowerCase().contains(k)
		                || (p.getAdresse() != null &&
		                		 p.getAdresse().toLowerCase().contains(k))

		                || (p.getEtablissement() != null &&
		                    p.getEtablissement().toLowerCase().contains(k))

		                || (p.getTelephone() != null &&
		                    p.getTelephone().toLowerCase().contains(k));

                if (!match) continue;
            }

            // ===== adresse =====

            if (adrFilter != null && !adrFilter.isEmpty()) {

                String adr = p.getAdresse();

                if (adr == null ||
                    !adr.toLowerCase().contains(adrFilter.toLowerCase())) {

                    continue;
                }
            }

            // ===== etablissement =====

            if (etabFilter != null && !etabFilter.isEmpty()) {

                String etab = p.getEtablissement();

                if (etab == null ||
                    !etab.toLowerCase().contains(etabFilter.toLowerCase())) {

                    continue;
                }
            }

            // ===== RR =====

            if (chkOnlyRR.isSelected()) {

                boolean rr =
                		StatsService.isRR(p.getResultat1())
                        || StatsService.isRR(p.getResultat2());

                if (!rr) continue;
            }

            // ===== résultat =====

            if (resultFilter != null && !resultFilter.isEmpty()) {

                boolean ok = false;
                
                if (resultFilter.equals("Résultat vide")) {

                    boolean r1Empty =
                            p.getResultat1() == null
                            || p.getResultat1().trim().isEmpty()
                            || p.getResultat1().equals("--------------")
                            || p.getResultat1().equals("Aucun résultat");

                    boolean r2Empty =
                            p.getResultat2() == null
                            || p.getResultat2().trim().isEmpty()
                            || p.getResultat2().equals("--------------")
                            || p.getResultat2().equals("Aucun résultat");

                    ok = r1Empty && r2Empty;
                }

                if (resultFilter.equals("Positif")) {
                    ok = StatsService.isPositive(p.getResultat1())
                            || StatsService.isPositive(p.getResultat2());
                }

                else if (resultFilter.equals("Négatif")) {

                    boolean r1Neg = StatsService.isNegative(p.getResultat1());

                    boolean r2Empty = p.getResultat2() == null
                            || p.getResultat2().trim().isEmpty()
                            || p.getResultat2().equals("--------------")
                            || p.getResultat2().equals("Aucun résultat");

                    boolean r2Neg = StatsService.isNegative(p.getResultat2());

                    boolean r2PosOrRR =
                            StatsService.isPositive(p.getResultat2())
                            || StatsService.isRR(p.getResultat2());

                    ok = r1Neg && (r2Empty || r2Neg) && !r2PosOrRR;
                }

                else if (resultFilter.equals("RR")) {
                    ok = StatsService.isRR(p.getResultat1())
                            || StatsService.isRR(p.getResultat2());
                }

                else if (resultFilter.equals("Erreur")) {
                	ok = StatsService.isError(p.getResultat1())
                	        || StatsService.isError(p.getResultat2());
                }

                else if (resultFilter.equals("Invalide")) {
                    ok = StatsService.isInvalid(p.getResultat1())
                            || StatsService.isInvalid(p.getResultat2());
                }

                if (!ok) continue;
            }

            filtered.add(p);
        }

        table.setItems(filtered);

        lblCount.setText("Résultats trouvés : " + filtered.size());
    }
    
    private void fillSearchListsFromData() {

        boxSearchAdresse.getItems().clear();
        boxSearchEtab.getItems().clear();

        boxSearchAdresse.getItems().add("");
        boxSearchEtab.getItems().add("");

        for (Patient p : data) {

            if (p.getAdresse() != null && !p.getAdresse().trim().isEmpty()) {
                if (!boxSearchAdresse.getItems().contains(p.getAdresse())) {
                    boxSearchAdresse.getItems().add(p.getAdresse());
                }
            }

            if (p.getEtablissement() != null && !p.getEtablissement().trim().isEmpty()) {
                if (!boxSearchEtab.getItems().contains(p.getEtablissement())) {
                    boxSearchEtab.getItems().add(p.getEtablissement());
                }
            }
        }
    }
    

    
    
    private void filterTable(String keyword) {
        ObservableList<Patient> filtered = FXCollections.observableArrayList();

        for (Patient p : data) {
            if (String.valueOf(p.getId()).contains(keyword) ||
                p.getNom().toLowerCase().contains(keyword.toLowerCase()) ||
                p.getPrenom().toLowerCase().contains(keyword.toLowerCase()) ||
                p.getNumLat().toLowerCase().contains(keyword.toLowerCase())) {

                filtered.add(p);
            }
        }

        table.setItems(filtered);
        lblCount.setText("Résultats trouvés : " + filtered.size());
        
       
    }
    
    
   
    private void countArchiveResult(YearStats ys, String r) {

        if (r == null) return;

        r = r.trim();

        if (r.isEmpty() || r.equals("--------------") || r.equals("Aucun résultat")) {
            return;
        }

        ys.tests++;

        if (StatsService.isRR(r)) {
            ys.rr++;
            ys.positifs++;
        }
        else if (StatsService.isPositive(r)) {
            ys.positifs++;
        }
        else if (StatsService.isNegative(r)) {
            ys.negatifs++;
        }
        else if (StatsService.isInvalid(r)) {
            ys.invalides++;
            ys.erreurs++;
        }
        else if (r.contains("Non Reçu") || r.contains("Non Recu")) {
            ys.nonRecu++;
            ys.erreurs++;
        }
        else if (StatsService.isError(r)) {
            ys.erreurs++;
        }
    }
    
    

    private void createColumns() {
        TableColumn<Patient, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Patient, String> colDate = new TableColumn<>("Date");
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));

        TableColumn<Patient, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));

        TableColumn<Patient, String> colPrenom = new TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));

        TableColumn<Patient, String> colLat = new TableColumn<>("Num LAT");
        colLat.setCellValueFactory(new PropertyValueFactory<>("numLat"));

        TableColumn<Patient, String> colResultat1 = new TableColumn<>("Résultat 1");
        colResultat1.setCellValueFactory(new PropertyValueFactory<>("resultat1"));
        
        TableColumn<Patient, String> colSexe = new TableColumn<>("Sexe");
        colSexe.setCellValueFactory(new PropertyValueFactory<>("sexe"));

        TableColumn<Patient, String> colAge = new TableColumn<>("Age");
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));

        TableColumn<Patient, String> colAdresse = new TableColumn<>("Adresse");
        colAdresse.setCellValueFactory(new PropertyValueFactory<>("adresse"));

        TableColumn<Patient, String> colEtab = new TableColumn<>("Etablissement");
        colEtab.setCellValueFactory(new PropertyValueFactory<>("etablissement"));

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

        table.getColumns().add(colId);
        table.getColumns().add(colDate);
        table.getColumns().add(colNom);
        table.getColumns().add(colPrenom);
        table.getColumns().add(colSexe);
        table.getColumns().add(colAge);
        table.getColumns().add(colAdresse);
        table.getColumns().add(colEtab);
        table.getColumns().add(colLat);
        table.getColumns().add(colResultat1);
        table.getColumns().add(colResultat2);
        table.getColumns().add(colBacillo1);
        table.getColumns().add(colDiagnostic);
        table.getColumns().add(colIrv);
        table.getColumns().add(colDejaTub);
        table.getColumns().add(colSource);
        
    }
    
    
    

    
    
 
    private void processBacillo(
            HashMap<String, BacilloStats> map,
            String bac,
            String result
    ) {

        if (bac == null || bac.trim().isEmpty()) return;

        if (result == null
                || result.trim().isEmpty()
                || result.equals("--------------")) {
            return;
        }

        BacilloStats bs =
                map.getOrDefault(bac, new BacilloStats());

        bs.tests++;

        if (StatsService.isPositive(result))
            bs.positifs++;

        if (StatsService.isRR(result))
            bs.rr++;

        if (StatsService.isError(result) || StatsService.isInvalid(result))
            bs.erreurs++;

        map.put(bac, bs);
    }
    
    
    private String normalizeDoctorName(String s) {

        if (s == null) return "";

        s = s.toLowerCase().trim();

        s = s.replace("dr.", "");
        s = s.replace("dr", "");
        s = s.replace("docteur", "");

        s = s.replace("é", "e");
        s = s.replace("è", "e");
        s = s.replace("ê", "e");
        s = s.replace("à", "a");
        s = s.replace("ç", "c");
        s = s.replace("ï", "i");

        s = s.replaceAll("[^a-zA-Z\\s]", "");
        s = s.replaceAll("\\s+", " ");

        return s.trim();
    }
    
    public void updatePendingResultsAlert() {

        HashMap<String, Integer> pending = new HashMap<>();

        for (Patient p : data) {
        	
        	if (StatsService.isEnAttente(
                p.getDateReception1(),
                p.getResultat1())) {

            String bac = p.getNomBacillo1();

            if (bac != null && !bac.isEmpty()) {

                pending.put(
                        bac,
                        pending.getOrDefault(bac, 0) + 1
                );
            }
        }

        if (StatsService.isEnAttente(
                p.getDateReception2(),
                p.getResultat2())) {

            String bac = p.getNomBacillo2();

            if (bac != null && !bac.isEmpty()) {

                pending.put(
                        bac,
                        pending.getOrDefault(bac, 0) + 1
                );
            }
        }}

        lblAlertBacillo.setText(getTopKey(pending));
    }
    public void updateFilterStats() {

        String adrFilter = boxSearchAdresse.getValue();
        String etabFilter = boxSearchEtab.getValue();

        adrFilter = adrFilter == null ? "" : adrFilter.trim();
        etabFilter = etabFilter == null ? "" : etabFilter.trim();

        if (adrFilter.isEmpty() && etabFilter.isEmpty()) {
            lblFilterStats.setText("");
            return;
        }

        int patients = 0;
        int tests = 0;
        int positifs = 0;

        for (Patient p : data) {

            if (!adrFilter.isEmpty()) {
                String adr = p.getAdresse();

                if (adr == null ||
                    !adr.toLowerCase().contains(adrFilter.toLowerCase())) {
                    continue;
                }
            }

            if (!etabFilter.isEmpty()) {
                String etab = p.getEtablissement();

                if (etab == null ||
                    !etab.toLowerCase().contains(etabFilter.toLowerCase())) {
                    continue;
                }
            }

            patients++;

            if (p.getResultat1() != null &&
                    !p.getResultat1().trim().isEmpty() &&
                    !p.getResultat1().equals("--------------")) {
                tests++;

                if (StatsService.isRealPositive(p.getResultat1())) {
                    positifs++;
                }
            }

            if (p.getResultat2() != null &&
                    !p.getResultat2().trim().isEmpty() &&
                    !p.getResultat2().equals("--------------")) {
                tests++;

                if (StatsService.isRealPositive(p.getResultat2())) {
                    positifs++;
                }
            }
        }

        double tx = tests > 0 ? positifs * 100.0 / tests : 0;

        lblFilterStats.setText(
                "Patients: " + patients +
                " | Tests: " + tests +
                " | Positifs: " + positifs +
                " | Tx+: " + String.format("%.1f %%", tx)
        );
    }
    
    private void enableColumnMenu() {

        ContextMenu menu = new ContextMenu();

        for (TableColumn<Patient, ?> col : table.getColumns()) {

            CheckMenuItem item = new CheckMenuItem(col.getText());
            item.setSelected(true);

            item.selectedProperty().addListener((obs, oldVal, newVal) -> {
                col.setVisible(newVal);
            });

            menu.getItems().add(item);
        }

        table.setContextMenu(menu);
    }
    
    public void showGraphFilter() {

        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle(" Adresse / Etablissement");

        ListView<String> listAdr = new ListView<>();
        ListView<String> listEt = new ListView<>();

        listAdr.getItems().addAll(boxSearchAdresse.getItems());
        listEt.getItems().addAll(boxSearchEtab.getItems());

        listAdr.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        listEt.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        listAdr.setPrefHeight(150);
        listEt.setPrefHeight(150);

        Button btnShow = new Button("Afficher");
        Button btnAgadir = new Button("Agadir all");
        Button btnInezgane = new Button("Inezgane all");
        Button btnChtouka = new Button("Chtouka all");
        Button btnTaroudant = new Button("Taroudant all");

        Button btnChu = new Button("CHU all");
        Button btnCs = new Button("C.S all");
        
        btnAgadir.setOnAction(e ->
        selectItemsContaining(listAdr, "agadir")
);

btnInezgane.setOnAction(e ->
        selectItemsContaining(listAdr, "inezgane", "inzegane", "inégane", "inzgane")
);

btnChtouka.setOnAction(e ->
        selectItemsContaining(listAdr, "chtouka")
);

btnTaroudant.setOnAction(e ->
        selectItemsContaining(listAdr, "taroud")
);

btnChu.setOnAction(e ->
        selectItemsContaining(listEt, "chu", "med6", "med 6", "hassan")
);

btnCs.setOnAction(e ->
        selectItemsContaining(listEt, "c.s", "cs ", "centre", "santé", "sante")
);

        VBox v = new VBox(10,
        		new Label("Adresses"),

        		new HBox(5,
        		        btnAgadir,
        		        btnInezgane,
        		        btnChtouka,
        		        btnTaroudant),

        		listAdr,
                new Label("Etablissements"),

                new HBox(5,
                        btnChu,
                        btnCs),

                listEt,
                btnShow
        );

        dialog.getDialogPane().setContent(v);
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
        
      

        btnShow.setOnAction(e -> {
        	

        	ObservableList<String> adrFilters =
        	        listAdr.getSelectionModel().getSelectedItems();

        	ObservableList<String> etabFilters =
        	        listEt.getSelectionModel().getSelectedItems();
        	
        	if (adrFilters.isEmpty() && etabFilters.isEmpty()) {

        	    Alert a = new Alert(Alert.AlertType.WARNING);

        	    a.setHeaderText(null);
        	    a.setContentText(
        	            "Choisissez au moins une adresse ou un établissement"
        	    );

        	    a.showAndWait();

        	    return;
        	}

            int positifs = 0;
            int negatifs = 0;
            int erreurs = 0;
            int testsValides = 0;

            for (Patient p : data) {

            	if (!adrFilters.isEmpty()) {

            	    String adr = p.getAdresse();

            	    boolean okAdr = false;

            	    for (String f : adrFilters) {

            	        if (adr != null &&
            	            adr.toLowerCase().contains(f.toLowerCase())) {

            	            okAdr = true;
            	            break;
            	        }
            	    }

            	    if (!okAdr) continue;
            	}

            	if (!etabFilters.isEmpty()) {

            	    String et = p.getEtablissement();

            	    boolean okEt = false;

            	    for (String f : etabFilters) {

            	        if (et != null &&
            	            et.toLowerCase().contains(f.toLowerCase())) {

            	            okEt = true;
            	            break;
            	        }
            	    }

            	    if (!okEt) continue;
            	}

                String[] results = {p.getResultat1(), p.getResultat2()};

                for (String r : results) {
                    if (r == null || r.trim().isEmpty() || r.equals("--------------")|| r.equals("Aucun résultat")) continue;

                    if (StatsService.isRealPositive(r)) {
                        positifs++;
                        testsValides++;
                    }
                    else if (StatsService.isNegative(r)) {
                        negatifs++;
                        testsValides++;
                    }
                    else if (StatsService.isError(r) || StatsService.isInvalid(r)) {
                        erreurs++;
                    }
                }
            }

            PieChart chart = new PieChart();

            chart.getData().add(new PieChart.Data("Positifs: " + positifs, positifs));
            chart.getData().add(new PieChart.Data("Négatifs: " + negatifs, negatifs));
            chart.getData().add(new PieChart.Data("Erreurs/Invalides: " + erreurs, erreurs));
            
            double tx = 0;

            if (testsValides > 0) {
                tx = positifs * 100.0 / testsValides;
            }

            String titre = "Résultats GeneXpert";

            if (!adrFilters.isEmpty()) {

                boolean allAgadir = true;

                for (String a : adrFilters) {

                    if (a == null || !a.toLowerCase().contains("agadir")) {
                        allAgadir = false;
                        break;
                    }
                }

                if (allAgadir) {
                    titre += " Agadir";
                }
                else if (adrFilters.size() == 1) {
                    titre += " " + adrFilters.get(0);
                }
                else {
                    titre += " (" + adrFilters.size() + " adresses)";
                }
            }

            if (!etabFilters.isEmpty()) {

                if (etabFilters.size() == 1) {

                    titre += " envoyés par " + etabFilters.get(0);
                }
                else {

                    titre += " envoyés par "
                            + etabFilters.size()
                            + " établissements";
                }
            }

            titre += " | Tx+ : " + String.format("%.1f %%", tx);

            chart.setTitle(titre);

            Stage stage = new Stage();
            stage.setTitle("Graphique statistiques");

            stage.setScene(new Scene(chart, 700, 500));
            stage.show();
        });

        dialog.showAndWait();
    }
    
     public void showMedecinStats() {

        HashMap<String, MedecinStats> map = new HashMap<>();

        for (Patient p : data) {
            countMedecin(
                    map,
                    p.getRemarque(),
                    p.getResultat1(),
                    p.getResultat2()
            );
        }

        TableView<MedecinRow> tableMed = new TableView<>();

        ObservableList<MedecinRow> rows =
                FXCollections.observableArrayList();

        map.entrySet().stream()

            .sorted((a, b) ->
                    Integer.compare(
                            b.getValue().demandes,
                            a.getValue().demandes
                    )
            )

            .forEach(entry -> {

                MedecinStats ms = entry.getValue();

                double tx = 0;

                if (ms.demandes > 0) {
                    tx = ms.positifs * 100.0 / ms.demandes;
                }

                rows.add(new MedecinRow(
                        entry.getKey(),
                        String.valueOf(ms.demandes),
                        String.valueOf(ms.positifs),
                        String.valueOf(ms.rr),
                        String.format("%.1f %%", tx)
                ));
            });

        TableColumn<MedecinRow, String> c1 =
                new TableColumn<>("Médecin");

        c1.setCellValueFactory(
                v -> new SimpleStringProperty(v.getValue().nom)
        );

        TableColumn<MedecinRow, String> c2 =
                new TableColumn<>("Demandes");

        c2.setCellValueFactory(
                v -> new SimpleStringProperty(v.getValue().demandes)
        );

        TableColumn<MedecinRow, String> c3 =
                new TableColumn<>("Positifs");

        c3.setCellValueFactory(
                v -> new SimpleStringProperty(v.getValue().positifs)
        );

        TableColumn<MedecinRow, String> c4 =
                new TableColumn<>("RR");

        c4.setCellValueFactory(
                v -> new SimpleStringProperty(v.getValue().rr)
        );

        TableColumn<MedecinRow, String> c5 =
                new TableColumn<>("Tx positivité");

        c5.setCellValueFactory(
                v -> new SimpleStringProperty(v.getValue().tx)
        );

        tableMed.getColumns().addAll(c1, c2, c3, c4, c5);

        tableMed.setItems(rows);

        tableMed.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        Stage stage = new Stage();

        stage.setTitle("Stats Médecins");

        stage.setScene(
                new Scene(tableMed, 800, 500)
        );

        stage.show();
    }
     
     private static class EtabGraphStats {
    	    int tests = 0;
    	    int positifs = 0;
    	}
     public void showEtabGraphByAdresse() {

    	    Dialog<Void> dialog = new Dialog<>();
    	    dialog.setTitle("Graph Etablissements par adresse");

    	    ListView<String> listAdr = new ListView<>();
    	    ListView<String> listEt = new ListView<>();

    	    listAdr.getItems().addAll(boxSearchAdresse.getItems());
    	    listEt.getItems().addAll(boxSearchEtab.getItems());

    	    listAdr.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    	    listEt.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

    	    listAdr.setPrefHeight(160);
    	    listEt.setPrefHeight(160);

    	    Button btnShow = new Button("Afficher graphique");
    	    Button btnAgadir = new Button("Agadir all");
    	    Button btnInezgane = new Button("Inezgane all");
    	    Button btnChtouka = new Button("Chtouka all");
    	    Button btnTaroudant = new Button("Taroudant all");

    	    Button btnChu = new Button("CHU all");
    	    Button btnCs = new Button("C.S all");

    	    VBox v = new VBox(10,

    	            new Label("Adresses"),

    	            new HBox(5,
    	                    btnAgadir,
    	                    btnInezgane,
    	                    btnChtouka,
    	                    btnTaroudant),

    	            listAdr,

    	            new Label("Etablissements"),

    	            new HBox(5,
    	                    btnChu,
    	                    btnCs),

    	            listEt,

    	            btnShow
    	    );

    	    dialog.getDialogPane().setContent(v);
    	    dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
    	    
    	    Runnable clearAdr = () ->
            listAdr.getSelectionModel().clearSelection();
            
            btnAgadir.setOnAction(e ->
            selectItemsContaining(listAdr, "agadir")
    );

    btnInezgane.setOnAction(e ->
            selectItemsContaining(listAdr,
                    "inezgane",
                    "inzegane",
                    "inzgane")
    );

    btnChtouka.setOnAction(e ->
            selectItemsContaining(listAdr, "chtouka")
    );

    btnTaroudant.setOnAction(e ->
            selectItemsContaining(listAdr, "taroud")
    );

    btnChu.setOnAction(e ->
            selectItemsContaining(listEt,
                    "chu",
                    "med6",
                    "med 6",
                    "hassan")
    );

    btnCs.setOnAction(e ->
            selectItemsContaining(listEt,
                    "c.s",
                    "cs ",
                    "centre",
                    "sante",
                    "santé")
    );
    
    
    	    btnShow.setOnAction(e -> {

    	        ObservableList<String> adrFilters =
    	                listAdr.getSelectionModel().getSelectedItems();

    	        ObservableList<String> etabFilters =
    	                listEt.getSelectionModel().getSelectedItems();

    	        if (adrFilters.isEmpty()) {
    	            showError("Choisissez au moins une adresse");
    	            return;
    	        }

    	        HashMap<String, EtabGraphStats> map = new HashMap<>();

    	        for (Patient p : data) {

    	            String adr = p.getAdresse();
    	            String etab = p.getEtablissement();

    	            boolean okAdr = false;

    	            for (String f : adrFilters) {
    	                if (adr != null &&
    	                        adr.toLowerCase().contains(f.toLowerCase())) {
    	                    okAdr = true;
    	                    break;
    	                }
    	            }

    	            if (!okAdr) continue;

    	            if (!etabFilters.isEmpty()) {

    	                boolean okEt = false;

    	                for (String f : etabFilters) {
    	                    if (etab != null &&
    	                            etab.toLowerCase().contains(f.toLowerCase())) {
    	                        okEt = true;
    	                        break;
    	                    }
    	                }

    	                if (!okEt) continue;
    	            }

    	            if (etab == null || etab.trim().isEmpty()) {
    	                etab = "Non précisé";
    	            }

    	            EtabGraphStats st =
    	                    map.getOrDefault(etab, new EtabGraphStats());

    	            String[] results = {
    	                    p.getResultat1(),
    	                    p.getResultat2()
    	            };

    	            for (String r : results) {

    	                if (r == null ||
    	                        r.trim().isEmpty() ||
    	                        r.equals("--------------") ||
    	                        r.equals("Aucun résultat")) {
    	                    continue;
    	                }

    	                if (StatsService.isRealPositive(r)
    	                        || StatsService.isNegative(r)
    	                        || StatsService.isError(r)
    	                        || StatsService.isInvalid(r)) {

    	                    st.tests++;
    	                }

    	                if (StatsService.isRealPositive(r)) {
    	                    st.positifs++;
    	                }
    	            }

    	            map.put(etab, st);
    	        }

    	        CategoryAxis xAxis = new CategoryAxis();
    	        NumberAxis yAxis = new NumberAxis();

    	        xAxis.setLabel("Etablissement");
    	        yAxis.setLabel("Nombre / Taux");

    	        BarChart<String, Number> chart =
    	                new BarChart<>(xAxis, yAxis);

    	        XYChart.Series<String, Number> totalSeries =
    	                new XYChart.Series<>();
    	        totalSeries.setName("Total tests");

    	        XYChart.Series<String, Number> posSeries =
    	                new XYChart.Series<>();
    	        posSeries.setName("Positifs");

    	        XYChart.Series<String, Number> txSeries =
    	                new XYChart.Series<>();
    	        txSeries.setName("Tx positivité %");

    	        map.entrySet().stream()
    	                .sorted((a, b) ->
    	                        Integer.compare(
    	                                b.getValue().tests,
    	                                a.getValue().tests
    	                        )
    	                )
    	                .forEach(entry -> {

    	                    String etab = entry.getKey();
    	                    EtabGraphStats st = entry.getValue();

    	                    double tx = 0;
    	                    if (st.tests > 0) {
    	                        tx = st.positifs * 100.0 / st.tests;
    	                    }

    	                    totalSeries.getData().add(
    	                            new XYChart.Data<>(etab, st.tests)
    	                    );

    	                    posSeries.getData().add(
    	                            new XYChart.Data<>(etab, st.positifs)
    	                    );

    	                    txSeries.getData().add(
    	                            new XYChart.Data<>(etab, tx)
    	                    );
    	                });

    	        chart.getData().addAll(
    	                totalSeries,
    	                posSeries,
    	                txSeries
    	        );

    	        chart.setTitle(
    	                "Résultats GeneXpert par établissement"
    	        );

    	        Stage stage = new Stage();
    	        stage.setTitle("Graph Etablissements");

    	        stage.setScene(new Scene(chart, 1000, 600));
    	        stage.show();
    	    });

    	    dialog.showAndWait();
    	}
     
     private void selectItemsContaining(ListView<String> list, String... words) {

    	    list.getSelectionModel().clearSelection();

    	    for (int i = 0; i < list.getItems().size(); i++) {

    	        String s = list.getItems().get(i);
    	        if (s == null) continue;

    	        String text = s.toLowerCase();

    	        for (String w : words) {
    	            if (text.contains(w.toLowerCase())) {
    	                list.getSelectionModel().select(i);
    	                break;
    	            }
    	        }
    	    }
    	}
     
     
     
     public void showEvolutionTestsGraph() {

    	    HashMap<String, Integer> map = new HashMap<>();

    	    for (Patient p : data) {

    	        String d = p.getDate();

    	        if (d == null || d.length() < 10) continue;

    	        String jour = d.substring(0, 10); // dd/MM/yyyy

    	        int count = 0;

    	        if (p.getResultat1() != null &&
    	                !p.getResultat1().trim().isEmpty() &&
    	                !p.getResultat1().equals("--------------") &&
    	                !p.getResultat1().equals("Aucun résultat")) {
    	            count++;
    	        }

    	        if (p.getResultat2() != null &&
    	                !p.getResultat2().trim().isEmpty() &&
    	                !p.getResultat2().equals("--------------") &&
    	                !p.getResultat2().equals("Aucun résultat")) {
    	            count++;
    	        }

    	        if (count > 0) {
    	            map.put(jour, map.getOrDefault(jour, 0) + count);
    	        }
    	    }

    	    CategoryAxis xAxis = new CategoryAxis();
    	    NumberAxis yAxis = new NumberAxis();

    	    xAxis.setLabel("Date");
    	    yAxis.setLabel("Nombre de tests");

    	    LineChart<String, Number> chart =
    	            new LineChart<>(xAxis, yAxis);

    	    XYChart.Series<String, Number> serie =
    	            new XYChart.Series<>();

    	    serie.setName("Tests GeneXpert");

    	    map.keySet().stream()
    	            .sorted((a, b) -> {
    	                try {
    	                    LocalDate da = LocalDate.of(
    	                            Integer.parseInt(a.substring(6, 10)),
    	                            Integer.parseInt(a.substring(3, 5)),
    	                            Integer.parseInt(a.substring(0, 2))
    	                    );

    	                    LocalDate db = LocalDate.of(
    	                            Integer.parseInt(b.substring(6, 10)),
    	                            Integer.parseInt(b.substring(3, 5)),
    	                            Integer.parseInt(b.substring(0, 2))
    	                    );

    	                    return da.compareTo(db);

    	                } catch (Exception e) {
    	                    return a.compareTo(b);
    	                }
    	            })
    	            .forEach(date -> {
    	                serie.getData().add(
    	                        new XYChart.Data<>(date, map.get(date))
    	                );
    	            });

    	    chart.getData().add(serie);

    	    chart.setTitle("Evolution du nombre de tests GeneXpert");

    	    Stage stage = new Stage();
    	    stage.setTitle("Evolution des tests");

    	    stage.setScene(new Scene(chart, 1000, 600));
    	    stage.show();
    	}
     
     private static class AdresseStats {
    	    int tests = 0;
    	    int positifs = 0;
    	}
     
     public void showHeatmapAdresse() {

    	    HashMap<String, AdresseStats> map = new HashMap<>();

    	    for (Patient p : data) {

    	        String adr = p.getAdresse();

    	        if (adr == null || adr.trim().isEmpty()) {
    	            adr = "Non précisé";
    	        }

    	        AdresseStats st =
    	                map.getOrDefault(adr, new AdresseStats());

    	        String[] results = {
    	                p.getResultat1(),
    	                p.getResultat2()
    	        };

    	        for (String r : results) {

    	            if (r == null ||
    	                    r.trim().isEmpty() ||
    	                    r.equals("--------------") ||
    	                    r.equals("Aucun résultat")) {
    	                continue;
    	            }

    	            st.tests++;

    	            if (StatsService.isRealPositive(r)) {
    	                st.positifs++;
    	            }
    	        }

    	        map.put(adr, st);
    	    }

    	    CategoryAxis xAxis = new CategoryAxis();
    	    NumberAxis yAxis = new NumberAxis();

    	    xAxis.setLabel("Adresse");
    	    yAxis.setLabel("Nombre");

    	    BarChart<String, Number> chart =
    	            new BarChart<>(xAxis, yAxis);

    	    XYChart.Series<String, Number> testsSeries =
    	            new XYChart.Series<>();
    	    testsSeries.setName("Tests");

    	    XYChart.Series<String, Number> posSeries =
    	            new XYChart.Series<>();
    	    posSeries.setName("Positifs");

    	    map.entrySet().stream()
    	            .sorted((a, b) ->
    	                    Integer.compare(
    	                            b.getValue().tests,
    	                            a.getValue().tests
    	                    )
    	            )
    	            .forEach(entry -> {

    	                testsSeries.getData().add(
    	                        new XYChart.Data<>(
    	                                entry.getKey(),
    	                                entry.getValue().tests
    	                        )
    	                );

    	                posSeries.getData().add(
    	                        new XYChart.Data<>(
    	                                entry.getKey(),
    	                                entry.getValue().positifs
    	                        )
    	                );
    	            });

    	    chart.getData().addAll(testsSeries, posSeries);

    	    chart.setTitle("Heatmap activité GeneXpert par adresse");

    	    Stage stage = new Stage();
    	    stage.setTitle("Heatmap Adresse");
    	    stage.setScene(new Scene(chart, 1100, 600));
    	    stage.show();
    	}
     
     public void showMapTop7PositiveAdresses() {

    	    HashMap<String, Integer> map = new HashMap<>();

    	    for (Patient p : data) {

    	        String adr = p.getAdresse();

    	        if (adr == null || adr.trim().isEmpty()) {
    	            continue;
    	        }

    	        int pos = 0;

    	        if (StatsService.isRealPositive(p.getResultat1())) pos++;
    	        if (StatsService.isRealPositive(p.getResultat2())) pos++;

    	        if (pos > 0) {

    	            map.put(
    	                    adr,
    	                    map.getOrDefault(adr, 0) + pos
    	            );
    	        }
    	    }

    	    HashMap<String, String> coords = getAgadirCoords();
    	    

    	    StringBuilder markers = new StringBuilder();

    	    map.entrySet().stream()
    	            .sorted((a, b) ->
    	                    Integer.compare(
    	                            b.getValue(),
    	                            a.getValue()
    	                    )
    	            )
    	            .forEach(entry -> {

    	                String adr = entry.getKey();
    	                int n = entry.getValue();

    	                String coord = null;

    	                String adrNorm = normalizeAdr(adr);

    	                List<String> keys = new ArrayList<>(coords.keySet());

    	                keys.sort((a,b) -> Integer.compare(b.length(), a.length()));

    	                for (String k : keys) {

    	                    if (adrNorm.contains(k)) {
    	                        coord = coords.get(k);
    	                        break;
    	                    }
    	                }

    	                if (coord == null) {
    	                    coord = "30.4200,-9.6000";
    	                }

    	                String[] c = coord.split(",");

    	               

    	                int tests = 0;

    	                for (Patient p2 : data) {
    	                    String adr2 = p2.getAdresse();

    	                    if (adr2 != null &&
    	                        normalizeAdr(adr2).equals(normalizeAdr(adr))) {

    	                        if (p2.getResultat1() != null &&
    	                            !p2.getResultat1().trim().isEmpty() &&
    	                            !p2.getResultat1().equals("--------------") &&
    	                            !p2.getResultat1().equals("Aucun résultat")) {
    	                            tests++;
    	                        }

    	                        if (p2.getResultat2() != null &&
    	                            !p2.getResultat2().trim().isEmpty() &&
    	                            !p2.getResultat2().equals("--------------") &&
    	                            !p2.getResultat2().equals("Aucun résultat")) {
    	                            tests++;
    	                        }
    	                    }
    	                }

    	                double lat = Double.parseDouble(c[0]);
    	                double lng = Double.parseDouble(c[1]);
    	                
    	                boolean isTop5 = map.entrySet().stream()
    	                        .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue()))
    	                        .limit(5)
    	                        .anyMatch(e -> e.getKey().equals(adr));


    	                int radiusPos = isTop5
    	                        ? 14 + (n * 2)
    	                        : 8 + (n * 2);
    	                String redFill = isTop5 ? "#d50000" : "#e53935";
    	                String redBorder = isTop5 ? "#ffeb3b" : "#b71c1c";
    	                int borderWeight = isTop5 ? 4 : 1;
    	                int radiusTests = 6 + (tests / 2);

    	             // ===== cercle vert : tests =====

    	                markers.append(
    	                    "L.circleMarker(["
    	                    + lat + ","
    	                    + lng
    	                    + "],{"
    	                    + "radius:" + radiusTests + ","
    	                    + "fillColor:'#43a047',"
    	                    + "color:'#1b5e20',"
    	                    + "fillOpacity:0.45"
    	                    + "}).addTo(map)"
    	                    + ".bindPopup('<b>"
    	                    + adr.replace("'", " ")
    	                    + "</b><br>Tests: "
    	                    + tests
    	                    + "');"
    	                );

    	                // ===== cercle rouge : positifs =====

    	                markers.append(
    	                    "L.circleMarker(["
    	                    + lat + ","
    	                    + lng
    	                    + "],{"
    	                    + "fillColor:'" + redFill + "',"
    	                    + "color:'" + redBorder + "',"
    	                    + "weight:" + borderWeight + ","
    	                    + "color:'#b71c1c',"
    	                    + "fillOpacity:0.75"
    	                    + "}).addTo(map)"
    	                    + ".bindPopup('<b>"
    	                    + adr.replace("'", " ")
    	                    + "</b><br>Positifs: "
    	                    + n
    	                    + "<br>Tests: "
    	                    + tests
    	                    + "');"
    	                );
    	                
    	            });

    	    String html =
    	            """
    	            <!DOCTYPE html>
    	            <html>
    	            <head>

    	            <meta charset="utf-8"/>

    	            <link rel="stylesheet"
    	            href="https://unpkg.com/leaflet/dist/leaflet.css"/>

    	            <script
    	            src="https://unpkg.com/leaflet/dist/leaflet.js">
    	            </script>

    	            </head>

    	            <body style="margin:0;">

    	            <div id="map"
    	                 style="width:100%;height:100vh;">
    	            </div>

    	            <script>

    	            var map = L.map('map')
    	                .setView([30.4200,-9.6000], 11);

    	            L.tileLayer(
    	            'https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png',
    	            {
    	                attribution:'OSM'
    	            }).addTo(map);

    	            """
    	            + markers +
    	            """

    	            </script>

    	            </body>
    	            </html>
    	            """;

    	    WebView web = new WebView();

    	    web.getEngine().loadContent(html);

    	    Stage stage = new Stage();

    	    stage.setTitle("Top adresses positives");

    	    stage.setScene(new Scene(web, 1000, 700));

    	    stage.show();
    	}
     
     private String normalizeAdr(String s) {

    	    if (s == null) return "";

    	    s = s.toLowerCase();

    	    s = s.replace("é", "e");
    	    s = s.replace("è", "e");
    	    s = s.replace("ê", "e");
    	    s = s.replace("à", "a");
    	    s = s.replace("â", "a");
    	    s = s.replace("î", "i");
    	    s = s.replace("ï", "i");
    	    s = s.replace("ô", "o");

    	    s = s.replaceAll("\\s+", " ");

    	    return s.trim();
    	}
     
     private HashMap<String, String> getAgadirCoords() {

    	    HashMap<String, String> c = new HashMap<>();

    	    c.put("agadir dakhla", "30.4050,-9.5500");
    	    c.put("hay mohmmadi", "30.4320,-9.5570");
    	    c.put("talborjt", "30.4210,-9.5960");
    	    c.put("anza", "30.4430,-9.6530");
    	    c.put("tikiouine", "30.3730,-9.5000");
    	    c.put("bensergao", "30.3920,-9.5680");
    	    c.put("founty", "30.3960,-9.5960");
    	    c.put("essalam", "30.4130,-9.5340");
    	    c.put("ihchach", "30.3870,-9.5400");
    	    c.put("ait melloul", "30.3340,-9.4970");
    	    c.put("adrar", "30.3885,-9.5150");
    	    c.put("aghroud", "30.3925,-9.5710");
    	    c.put("al qods", "30.4130,-9.5650");
    	    c.put("amsernate", "30.4180,-9.5850");
    	    c.put("amsekroud", "30.5050,-9.3550");
    	    c.put("alwafa", "30.4055,-9.5410");
    	    c.put("alwifaq", "30.3810,-9.5220");
    	    c.put("aourir", "30.5010,-9.6320");
    	    c.put("bouargane", "30.4210,-9.5750");
    	    c.put("drarga", "30.3950,-9.4850");
    	    c.put("el houda", "30.3950,-9.5450");
    	    c.put("el khyam", "30.4020,-9.5780");
    	    c.put("el massira", "30.4110,-9.5820");
    	    c.put("haut anza", "30.4550,-9.6250");
    	    c.put("haut founty", "30.4080,-9.5850");
    	    c.put("hay charaf", "30.4290,-9.5650");
    	    c.put("hay hassani", "30.4090,-9.5710");
    	    c.put("iligh", "30.4320,-9.5880");
    	    c.put("les amicales", "30.4280,-9.5850");
    	    c.put("najah", "30.4070,-9.5620");
    	    c.put("quartier industriel", "30.4150,-9.5780");
    	    c.put("ryad salam", "30.4250,-9.5680");
    	    c.put("sidi youssef", "30.4150,-9.5880");
    	    c.put("taddart", "30.4480,-9.5800");
    	    c.put("taghazout", "30.5450,-9.7080");
    	    c.put("tamraght", "30.5150,-9.6750");
    	    c.put("tilila", "30.3980,-9.5250");
    	    c.put("inezgane", "30.3650,-9.5350");
    	    c.put("dcheira", "30.3720,-9.5380");
    	    c.put("biougra", "30.2140,-9.3710");
    	    c.put("sidi bibi", "30.2180,-9.5550");
    	    c.put("massa", "30.0150,-9.6350");
    	    c.put("tiznit", "29.6970,-9.7320");
    	    c.put("taroudant", "30.4700,-8.8770");
    	    c.put("tamait izdar", "30.3900,-9.3800");
    	    c.put("ait taoukte", "30.4485,-9.5582");
    	    c.put("hay el farah", "30.3979,-9.5619");
    	    c.put("irak", "30.4132,-9.5663");
    	    c.put("laazib", "30.4116,-9.5746");
    	    c.put("ait baha", "30.0712,-9.1578");
    	    c.put("azerou",  "30.3627,-9.4540");
    	    c.put("leqliaa",  "30.3627,-9.4540");
    	    c.put("oulad taima",  "30.3947,-9.2090");
    	    c.put("tantan",  "28.4380,-11.1032");
    	    c.put("ouarzazate",  "30.9335,-6.9370");
    	    c.put("ifni",  "29.3827,-10.1680");
    	    c.put("guelmim",  "28.9870,-10.0574");
    	    c.put("essaouira",  "31.5085,-9.7595");
    	    c.put("chichaoua",  "31.5436,-8.7664");
    	    c.put("azilal",  "31.9610,-6.5683");
    	    c.put("dakhla", "23.6848,-15.9570");
    	    
    	    

    	    return c;
    	}
     private void styleButton(Button b) {

    	    b.setPrefWidth(160);
    	    b.setPrefHeight(34);

    	    b.setStyle(
    	            "-fx-background-color:#1976d2;"
    	          + "-fx-text-fill:white;"
    	          + "-fx-font-weight:bold;"
    	          + "-fx-background-radius:8;"
    	          + "-fx-cursor:hand;"
    	    );

    	    b.setOnMouseEntered(e ->
    	            b.setStyle(
    	                    "-fx-background-color:#1565c0;"
    	                  + "-fx-text-fill:white;"
    	                  + "-fx-font-weight:bold;"
    	                  + "-fx-background-radius:8;"
    	                  + "-fx-cursor:hand;"
    	            )
    	    );

    	    b.setOnMouseExited(e ->
    	            b.setStyle(
    	                    "-fx-background-color:#1976d2;"
    	                  + "-fx-text-fill:white;"
    	                  + "-fx-font-weight:bold;"
    	                  + "-fx-background-radius:8;"
    	                  + "-fx-cursor:hand;"
    	            )
    	    );
    	}
     
     public void showDoctorNameCleaner() {

	    	Stage stage = new Stage();
	    	stage.setTitle("Correction noms médecins");

    	    ListView<String> listAll = new ListView<>();
    	    ListView<String> listSimilar = new ListView<>();
    	    
    	    listAll.setPrefHeight(220);
    	    listSimilar.setPrefHeight(180);

    	    listSimilar.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

    	    Set<String> names = new HashSet<>();

    	    for (Patient p : data) {
    	    	String rem = p.getRemarque();

    	    	if (rem != null) {
    	    	    rem = rem.trim();

    	    	    if (!rem.isEmpty() && !rem.contains("/")) {
    	    	        names.add(rem);
    	    	    }
    	    	}
    	    }

    	    listAll.getItems().addAll(names);
    	    FXCollections.sort(listAll.getItems());
    	    
    	    TextField txtSearchAll = new TextField();
    	    txtSearchAll.setPromptText("Rechercher médecin...");
    	    
    	    txtSearchAll.textProperty().addListener((obs, oldVal, newVal) -> {

    	        String s = newVal.toLowerCase().trim();

    	        listAll.getItems().clear();

    	        for (String n : names) {

    	            if (n.toLowerCase().contains(s)) {
    	                listAll.getItems().add(n);
    	            }
    	        }

    	        FXCollections.sort(listAll.getItems());
    	        if (listAll.getItems().size() == 1) {
    	            listAll.getSelectionModel().select(0);
    	        }
    	    });

    	    TextField txtCorrect = new TextField();
    	    txtCorrect.setPromptText("Nom médecin Uniforme");

    	    Button btnFind = new Button("Trouver similaires");
    	    Button btnCorrect = new Button("Corriger sélection");
    	    
    	    Button btnRemoveSimilar = new Button("Retirer de la liste");

    	   
    	    btnFind.setOnAction(e -> {

    	        String selected = listAll.getSelectionModel().getSelectedItem();

    	        if (selected == null) {
    	            showError("Choisir un nom médecin");
    	            return;
    	        }

    	        txtCorrect.setText(selected);

    	        listSimilar.getItems().clear();
    	      

    	        for (String n : names) {
    	            if (similarDoctorName(selected, n)) {
    	                listSimilar.getItems().add(n);
    	            }
    	        }
    	    });

    	    btnCorrect.setOnAction(e -> {

    	        String newName = txtCorrect.getText().trim();
    	        newName = newName.replaceAll("\\s+", " ").trim();

    	        if (newName.isEmpty()) {
    	            showError("Écrire le nom uniforme");
    	            return;
    	        }

    	        for (String oldName : listSimilar.getSelectionModel().getSelectedItems()) {

    	            if (oldName == null) continue;

    	            if (oldName.trim().equalsIgnoreCase(newName.trim())) {
    	                continue;
    	            }

    	            PatientDAO.updateDoctorNameInRemarque(oldName, newName);
    	        }

    	        loadPatients();
    	        names.clear();

    	        for (Patient p : data) {

    	            if (p.getRemarque() != null &&
    	                !p.getRemarque().trim().isEmpty()) {

    	                names.add(p.getRemarque().trim());
    	            }
    	        }

    	        listAll.getItems().clear();
    	        listAll.getItems().addAll(names);

    	        listSimilar.getItems().clear();

    	        showInfo("Noms médecins corrigés avec succès");

    	        stage.close();
    	    });

    	    Label lblAllCount = new Label();
    	    Label lblSimilarCount = new Label();

    	    
    	    Set<String> uniqueDoctors = new HashSet<>();

    	    for (String n : names) {

    	        boolean exists = false;

    	        for (String u : uniqueDoctors) {

    	            if (similarDoctorName(n, u)) {
    	                exists = true;
    	                break;
    	            }
    	        }

    	        if (!exists) {
    	            uniqueDoctors.add(n);
    	        }
    	    }

    	    lblAllCount.setText(
    	            "Médecins uniques estimés : "
    	            + uniqueDoctors.size()
    	            + " | Variantes trouvées : "
    	            + names.size()
    	    );
    	    
    	    Map<String, Integer> variantsCount = new HashMap<>();

    	    for (String base : uniqueDoctors) {

    	        int count = 0;

    	        for (String n : names) {

    	            if (similarDoctorName(base, n)) {
    	                count++;
    	            }
    	        }

    	        variantsCount.put(base, count);
    	    }
    	    
    	    
    	    
    	    
    	    
    	    ListView<String> listVariants = new ListView<>();
    	    listVariants.getSelectionModel().selectedItemProperty()
            .addListener((obs, oldVal, selected) -> {

        if (selected == null) return;

        String base = selected;

        if (base.contains(" (")) {
            base = base.substring(0, base.indexOf(" (")).trim();
        }

        txtCorrect.setText(base);

        listSimilar.getItems().clear();

        for (String n : names) {
            if (similarDoctorName(base, n)) {
                listSimilar.getItems().add(n);
            }
        }

        lblSimilarCount.setText(
                "Noms similaires : " + listSimilar.getItems().size()
        );
    });
    	    
    	    variantsCount.entrySet().stream()

            .filter(e -> e.getValue() > 1)

            .sorted((a, b) ->
                    Integer.compare(
                            b.getValue(),
                            a.getValue()
                    )
            )

            .forEach(e -> {

                listVariants.getItems().add(
                        e.getKey()
                        + "  ("
                        + e.getValue()
                        + " variantes)"
                );
            });

    	    lblSimilarCount.setText(
    	            "Noms similaires : 0"
    	    );

    	    btnRemoveSimilar.setOnAction(e -> {

    	        String selected =
    	                listSimilar.getSelectionModel().getSelectedItem();

    	        if (selected != null) {
    	            listSimilar.getItems().remove(selected);

    	            lblSimilarCount.setText(
    	                    "Noms similaires : "
    	                    + listSimilar.getItems().size()
    	            );
    	        }
    	    });

    	    VBox box = new VBox(10,
    	            lblAllCount,
    	            txtSearchAll,
    	            new Label("Médecins avec plusieurs variantes"),
    	            listVariants,
    	            listAll,
    	            btnFind,
    	            
    	            listSimilar,
    	            btnRemoveSimilar,

    	            new Label("Nom Unique"),
    	            txtCorrect,
    	            btnCorrect
    	    );

    	    ScrollPane scroll = new ScrollPane(box);
    	    scroll.setFitToWidth(true);

    	    Scene scene = new Scene(scroll, 650, 600);

    	    stage.setScene(scene);
    	    stage.show();
    	}
     
     private String normalizeMedName(String s) {

    	    if (s == null) return "";

    	    s = s.toLowerCase().trim();

    	    s = s.replace("dr.", "");
    	    s = s.replace("dr", "");
    	    s = s.replace("docteur", "");

    	    s = s.replace("é", "e");
    	    s = s.replace("è", "e");
    	    s = s.replace("ê", "e");
    	    s = s.replace("à", "a");
    	    s = s.replace("ç", "c");

    	    s = s.replaceAll("[^a-z\\s]", "");
    	    s = s.replaceAll("\\s+", " ");

    	    return s.trim();
    	}

     private boolean similarDoctorName(String a, String b) {

    	    String x = normalizeMedName(a);
    	    String y = normalizeMedName(b);

    	    if (x.isEmpty() || y.isEmpty()) return false;

    	    if (x.equals(y)) return true;

    	    // إذا واحد داخل فالآخر ولكن بطول معقول
    	    if (x.length() >= 5 && y.length() >= 5) {
    	        if (x.contains(y) || y.contains(x)) return true;
    	    }

    	    String lx = importantLastWord(x);
    	    String ly = importantLastWord(y);

    	    return !lx.isEmpty()
    	            && lx.length() >= 5
    	            && lx.equals(ly);
    	}
     
     private String importantLastWord(String s) {

    	    String[] parts = s.split(" ");

    	    for (int i = parts.length - 1; i >= 0; i--) {

    	        String w = parts[i];

    	        if (w.equals("dr") ||
    	            w.equals("el") ||
    	            w.equals("al") ||
    	            w.equals("ben") ||
    	            w.equals("bni") ||
    	            w.length() < 3) {
    	            continue;
    	        }

    	        return w;
    	    }

    	    return "";
    	}
     
     public void showPatientForm(Accordion tabs, GridPane buttonsGrid) {

    	    if (formStage == null) {

    	        formStage = new Stage();
    	        formStage.setTitle("Formulaire patient");

    	        formBox = new VBox(12);
    	        formBox.setStyle(
    	                "-fx-padding:15;"
    	              + "-fx-background-color:#fafafa;"
    	        );

    	        formBox.getChildren().addAll(tabs, buttonsGrid);

    	        ScrollPane scroll = new ScrollPane(formBox);

    	        scroll.setFitToWidth(true);
    	        scroll.setPannable(true);

    	        Scene scene = new Scene(scroll, 620, 700);

    	        formStage.setScene(scene);
    	    }

    	    formStage.show();
    	    formStage.toFront();
    	}
     public void refreshStockLabel() {

    	    int stock = SettingsDAO.getStock();

    	    lblStock.setText("Stock cartouches : " + stock);

    	    if (stock <= 100) {

    	        lblStock.setStyle(
    	                "-fx-text-fill:red;"
    	              + "-fx-font-weight:bold;"
    	              + "-fx-font-size:15px;"
    	        );

    	    } else {

    	        lblStock.setStyle(
    	                "-fx-text-fill:green;"
    	              + "-fx-font-weight:bold;"
    	              + "-fx-font-size:15px;"
    	        );
    	    }

    	    if (stock <= 50) {

    	        Alert a = new Alert(Alert.AlertType.WARNING);

    	        a.setTitle("Stock faible");
    	        a.setHeaderText(null);

    	        a.setContentText(
    	                "Attention ! Stock cartouches faible : "
    	                + stock
    	        );

    	        a.show();
    	    }
    	}

     public void loadPatients() {

    	    data = PatientDAO.loadPatients();

    	    table.setItems(data);
    	    
    	    fillSearchListsFromData();

    	    lblCount.setText("Nombre patients : " + data.size());

    	    refreshDashboard();
    	    updatePendingResultsAlert();
    	}
     
    public static void main(String[] args) {
        launch(args);
    }
}