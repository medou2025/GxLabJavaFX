package application.service;

import javafx.scene.control.ComboBox;

public class ComboBoxInitializer {

    public static void initResults(ComboBox<String> boxResultat1,
                                   ComboBox<String> boxResultat2) {

        boxResultat1.getItems().addAll(
                "",
                "--------------",
                "T(Trace) :MTB Dét. et rés.à la Rif non détectée",
                "T(Tres Bas) :MTB Dét. et rés.à la Rif non détectée",
                "T(Bas) :MTB Dét. et rés.à la Rif non détectée",
                "T(Moyen) :MTB Dét. et rés.à la Rif non détectée",
                "T(Eleve) :MTB Dét. et rés.à la Rif non détectée",
                "RR :MTB Dét. et rés. à la Rif détectée",
                "RR :MTB Dét. trace et rés. à la Rif indéterminée",
                "TI :MTB Dét. et rés. à la Rif indéterminée",
                "N :MTB non détectées",
                "I  :invalide",
                "E : Erreur",
                "Prélévement Non Reçu",
                "Aucun résultat"
        );

        boxResultat2.getItems().addAll(boxResultat1.getItems());
    }
    
    
    public static void initBasicBoxes(
            ComboBox<String> boxSexe,
            ComboBox<String> boxDejaTub,
            ComboBox<String> boxHiv,
            ComboBox<String> boxDiagnostic,
            ComboBox<String> boxQualite1,
            ComboBox<String> boxQualite2,
            ComboBox<String> boxNature1,
            ComboBox<String> boxNature2,
            ComboBox<String> boxTraitement
    ) {

        boxSexe.getItems().addAll(
                "--------------",
                "F",
                "M"
        );

        boxDejaTub.getItems().addAll(
                "Inc",
                "Non",
                "Oui"
        );

        boxHiv.getItems().addAll(
                "Inc",
                "Non",
                "Oui Ancienne",
                "Oui Nouveau"
        );
        
        boxTraitement.getItems().addAll(
                "--------------", "1 mois", "2 mois", "3 mois", "4 mois", "5 mois",
                "6 mois", "7 mois", "8 mois", "9 mois", "10 mois",
                "11 mois", "12 mois", "13 mois", "14 mois", "15 mois",
                "16 mois", "17 mois", "18 mois", "19 mois", "20 mois"
        );

        boxDiagnostic.getItems().addAll(
                "Diagnostic de RR chez un patient atteint de TB confirmée",
                "Diagnostic initial chez un cas présumé TB pulmonaire",
                "Diagnostic initial chez un cas présumé TB Extra-pulmonaire"
        );

        boxQualite1.getItems().addAll(
                "",
                "Salivaire",
                "Purulente",
                "Sanglante"
        );

        boxQualite2.getItems().addAll(
                "",
                "Salivaire",
                "Purulente",
                "Sanglante"
        );

        boxNature1.getItems().addAll(
                "Crachat",
                "Aspiration gastrique",
                "Urine",
                "ADP",
                "LBA",
                "LCR",
                "Pus",
                "Liquide pleurale",
                "Liquide Articulaire",
                "Aspiration bronchique",
                "Liquide d ascite",
                "Autre"
        );

        boxNature2.getItems().addAll(
                "Crachat",
                "Aspiration gastrique",
                "Urine",
                "LCR",
                "Pus",
                "Liquide pleurale",
                "Aspiration bronchique",
                "Liquide d ascite",
                "Autre"
        );
    }
}