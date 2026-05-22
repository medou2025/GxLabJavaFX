package application.service;

import application.Main;

public class StatsHandlers {

    public static void init(Main app) {

        app.btnBacilloStats.setOnAction(e ->
                app.showBacilloStats()
        );

        app.btnMedecinStats.setOnAction(e ->
                app.showMedecinStats()
        );

        app.btnRefresh.setOnAction(e -> {

        	app.loadPatients();
            app.searchField.clear();
            app.lblCount.setText("Nombre patients : " + app.data.size());
            app.refreshDashboard();
            app.updatePendingResultsAlert();
        });

        app.btnNew.setOnAction(e ->
                FormActions.clearForm(
                        app,
                        java.time.format.DateTimeFormatter
                                .ofPattern("dd/MM/yyyy HH:mm")
                )
        );

        app.btnDelete.setOnAction(e ->
                FormActions.deleteSelected(app)
        );

        app.btnAdd.setOnAction(e ->
                FormActions.addPatient(app)
        );

        app.btnUpdate.setOnAction(e ->
                FormActions.updatePatient(app)
        );
    }
}