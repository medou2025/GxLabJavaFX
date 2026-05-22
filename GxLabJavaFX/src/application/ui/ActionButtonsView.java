package application.ui;

import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class ActionButtonsView {

    public static GridPane create(
           
            Button btnAdd,
            Button btnUpdate,
            Button btnDelete,
            Button btnRefresh,
            Button btnChooseDb,
            Button btnBacilloStats,
            Button btnMedecinStats,
            Button btnGraphFilter,
            Button btnGraphEtab,
            Button btnGraphEvolution,
            Button btnHeatmapAdresse,
            Button btnMapTop7,
            Button btnCleanDoctors,
            Button btnStats,
            Button btnClearDates,
            Button btnBackup,
            Button btnOpenBackup,
            Button btnRestoreBackup
            
            
    ) {

        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);

        grid.add(btnAdd, 1, 0);

        grid.add(btnUpdate, 0, 1);
        grid.add(btnDelete, 1, 1);

        grid.add(btnRefresh, 0, 2);
        grid.add(btnChooseDb, 1, 2);

        grid.add(btnBacilloStats, 0, 3);
        grid.add(btnMedecinStats, 1, 3);

        grid.add(btnGraphFilter, 0, 4);
        grid.add(btnGraphEtab, 1, 4);

        grid.add(btnGraphEvolution, 0, 5);
        grid.add(btnHeatmapAdresse, 1, 5);

        grid.add(btnMapTop7, 0, 6);
        grid.add(btnCleanDoctors, 1, 6);
        
        grid.add(btnClearDates, 0, 0);
        grid.add(btnStats, 0, 7);
        grid.add(btnRestoreBackup, 1, 7);

        grid.add(btnBackup, 0, 8);
        grid.add(btnOpenBackup, 1, 8);
        

        return grid;
    }
}