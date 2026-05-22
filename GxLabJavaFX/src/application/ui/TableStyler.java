package application.ui;

import application.model.Patient;
import application.service.StatsService;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;

public class TableStyler {

    public static void applyPatientRowColors(
            TableView<Patient> table
    ) {

        table.setRowFactory(tv -> new TableRow<Patient>() {

            @Override
            protected void updateItem(Patient p, boolean empty) {

                super.updateItem(p, empty);

                if (p == null || empty) {
                    setStyle("");
                    return;
                }

                String r1 = p.getResultat1();
                String r2 = p.getResultat2();

                if (StatsService.isRR(r1)
                        || StatsService.isRR(r2)) {

                    setStyle(
                            "-fx-background-color:#ffcdd2;"
                          + "-fx-text-fill:#b71c1c;"
                          + "-fx-font-weight:bold;"
                    );
                }

                else if (StatsService.isPositive(r1)
                        || StatsService.isPositive(r2)) {

                    setStyle("-fx-background-color:#ffebee;");
                }

                else if (StatsService.isNegative(r1)
                        || StatsService.isNegative(r2)) {

                    setStyle("-fx-background-color:#e8f5e9;");
                }

                else if (StatsService.isError(r1)
                        || StatsService.isError(r2)) {

                    setStyle("-fx-background-color:#fff8e1;");
                }

                else if (StatsService.isInvalid(r1)
                        || StatsService.isInvalid(r2)) {

                    setStyle("-fx-background-color:#eeeeee;");
                }

                else {
                    setStyle("");
                }
            }
        });
    }
}