package application.service;

import java.time.LocalDate;

import application.model.Patient;
import javafx.print.PrinterJob;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

public class PrintService {

    private static String safe(String s) {
        return s == null ? "" : s;
    }

    public static void printPatientResult(Patient p) {

        	
        	String numeroFormulaire = "GX-" + p.getId() + "-" + safe(p.getDate()).replace("/", "").replace(":", "").replace(" ", "");

            String result = safe(p.getResultat1());

            String td = "";
            String rr = "";
            String ri = "";
            String tri = "";
            String n = "";
            String err = "";

            if (result.contains("RR")) rr = "X";
            else if (result.contains("Trace")) tri = "X";
            else if (result.contains("Bas") || result.contains("Moyen") || result.contains("Eleve")) td = "X";
            else if (result.contains("non détectées")) n = "X";
            else if (result.contains("Erreur") || result.contains("invalide")) err = "X";

            String html =
            	
            		"<html>" +
            				"<head>" +
            				"<style>" +
            				"@page { size: A4; margin: 15mm; }" +
            				"body { font-family: Arial; font-size: 12px; }" +
            				"table { border-collapse: collapse; }" +
            				"th, td { padding: 6px; }" +
            				"</style>" +
            				"</head>" +
            				"<body>" +

    "<table width='100%' style='margin-bottom:10px;'>" +

    "<tr>" +

    "<td width='35%' valign='top'>" +
    "<b>ROYAUME DU MAROC</b><br>" +
    "Ministère de la Santé et de la Protection Sociale<br>" +
    "Programme National de Lutte Antituberculeuse" +
    "</td>" +

    "<td align='center' valign='middle'>" +

    "<div style='border:2px solid black; padding:10px;'>" +

    "<div style='font-size:18px; font-weight:bold;'>" +
    "CDTMR AGADIR" +
    "</div>" +

    "<div style='margin-top:8px; font-size:14px;'>" +
    "FORMULAIRE DES RÉSULTATS DES EXAMENS<br>" +
    "BACTÉRIOLOGIQUES POUR LA TUBERCULOSE" +
    "</div>" +

    "</div>" +

    "</td>" +

    "</tr>" +

    "</table>"+
                "<div align='center'><b>N° : " + numeroFormulaire + "</b></div><br>"+

                "<br><h3 align='center'>CDTMR AGADIR</h3>" +

                "<table width='100%' border='1' cellspacing='0' cellpadding='6'>" +
                "<tr><td><b>Etablissement demandeur</b></td><td>" + safe(p.getEtablissement()) + "</td>" +
                "<td><b>Province/préfecture</b></td><td>AGADIR</td></tr>" +

                "<tr><td><b>Nom et prénom du patient</b></td><td>" + safe(p.getNom()) + " " + safe(p.getPrenom()) + "</td>" +
                "<td><b>N° LAT</b></td><td>" + safe(p.getNumLat()) + "</td></tr>" +

                "<tr><td><b>Adresse du patient</b></td><td colspan='3'>" + safe(p.getAdresse()) + "</td></tr>" +

                "<tr><td><b>Date de réception</b></td><td colspan='3'>" + safe(p.getDateReception1()) + "</td></tr>" +
                "</table>" +

                "<br><div align='center'><b>Test Xpert MTB/RIF Ultra</b></div>" +

                "<table width='100%' border='1' cellspacing='0' cellpadding='5'>" +
                "<tr align='center'>" +
                "<th>Date recueil</th>" +
                "<th>Nature échantillon</th>" +
                "<th>N° ordre laboratoire</th>" +
                "<th>Résultat GeneXpert</th>" +
                "</tr>" +

    			"<tr align='center'>" +
    			"<td>" + safe(p.getDateReception1()) + "</td>" +
    			"<td>" + safe(p.getNature()) + "</td>" +
    			"<td>" + p.getId() + "</td>" +
    			"<td style='font-weight:bold;'>" + safe(p.getResultat1()) + "</td>" +
    			"</tr>" +
    			
    			(
    			    p.getResultat2() != null &&
    			    !p.getResultat2().trim().isEmpty() &&
    			    !p.getResultat2().equals("--------------")
    			    ?
    			    "<tr align='center'>" +
    			    "<td>" + safe(p.getDateReception2()) + "</td>" +
    			    "<td>" + safe(p.getNature2()) + "</td>" +
    			    "<td>" + p.getId() + "</td>" +
    			    "<td style='font-weight:bold;'>" + safe(p.getResultat2()) + "</td>" +
    			    "</tr>"
    			    :
    			    ""
    			) +
                "</tr></table>" +

                "<br><br>" +
                "<table width='100%'><tr>" +
                "<td>Examen réalisé par : " + safe(p.getNomBacillo1()) + "</td>" +
                "<td align='right'>Date d’envoi du résultat : " + safe(p.getDateTransmission1()) + "</td>" +
                "</tr></table>" +
                "<br>" +
                "<table width='100%' border='1' cellspacing='0' cellpadding='6'>" +
                "<tr>" +
                "<td><b>Observation / Remarque</b></td>" +
                "</tr>" +
                "<tr>" +
                "<td style='height:50px;'>" + safe(p.getRemarque()) + "</td>" +
                "</tr>" +
                "</table>" +

                "<br><br><br><div align='right'>Signature / Cachet</div>" +
                "<br><br>" +

                "<hr>" +

                "<table width='100%' style='font-size:10px;'>" +

                "<tr>" +

                "<td>" +
                "CDTMR AGADIR" +
                "</td>" +

                "<td align='center'>" +
                "Imprimé le : " + LocalDate.now() +
                "</td>" +

                "<td align='right'>" +
                "Technicien : " + safe(p.getNomBacillo1()) +
                "</td>" +

                "</tr>" +

                "</table>"+
                "</body></html>";

            WebView webView = new WebView();
            webView.getEngine().loadContent(html);

            Button btnDoPrint = new Button("Imprimer");

            btnDoPrint.setOnAction(ev -> {

                PrinterJob job = PrinterJob.createPrinterJob();

                if (job != null && job.showPrintDialog(null)) {

                    boolean success = job.printPage(webView);

                    if (success) {
                        job.endJob();
                    }
                }
            });

            BorderPane root = new BorderPane();

            root.setCenter(webView);
            root.setTop(btnDoPrint);

            Scene scene = new Scene(root, 1000, 700);

            Stage stage = new Stage();

            stage.setTitle("Aperçu avant impression");
            stage.setScene(scene);
            stage.show();
        }
        
 
    }
