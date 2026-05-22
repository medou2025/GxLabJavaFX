package application.service;

import application.Main;

public class GraphHandlers {

    public static void init(Main app) {

        app.btnGraphFilter.setOnAction(e ->
                app.showGraphFilter()
        );

        app.btnGraphEtab.setOnAction(e ->
                app.showEtabGraphByAdresse()
        );

        app.btnGraphEvolution.setOnAction(e ->
                app.showEvolutionTestsGraph()
        );

        app.btnHeatmapAdresse.setOnAction(e ->
                app.showHeatmapAdresse()
        );

        app.btnMapTop7.setOnAction(e ->
                app.showMapTop7PositiveAdresses()
        );
    }
}