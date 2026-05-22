package application.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;

import application.Main;
import application.dao.PatientDAO;
import application.dao.SettingsDAO;
import application.model.Patient;


import java.time.format.DateTimeFormatter;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;

public class FormActions {

    public static void clearForm(Main app, DateTimeFormatter dtf) {

        app.selectedId = -1;
        int nextId = PatientDAO.getNextId();

        
        app.txtId.setText(
        	    String.valueOf(PatientDAO.getNextId())
        	);

        app.txtDate.setText(dtf.format(LocalDateTime.now()));
        app.txtNom.clear();
        app.txtPrenom.clear();
        app.txtAge.clear();
        app.txtTel.setText("+2126");
        app.boxAdresse.setValue(null);
        app.boxEtablissement.setValue(null);
        app.txtLat.clear();

        app.txtDateRec1.clear();
        app.txtDateTr1.clear();
        app.boxBacillo1.setValue(null);
        app.txtDateR1.clear();

        app.txtDateRec2.clear();
        app.txtDateTr2.clear();
        app.boxBacillo2.setValue(null);
        app.txtDateR2.clear();

        app.txtRemarque.clear();

        app.boxSexe.setValue("--------------");
        app.boxDejaTub.setValue("Inc");
        app.boxHiv.setValue("Inc");
        app.boxDiagnostic.setValue(null);
        app.boxTraitement.setValue("--------------");

        app.boxNature1.setValue("Crachat");
        app.boxQualite1.setValue(null);
        app.boxResultat1.setValue(null);

        app.boxNature2.setValue("Crachat");
        app.boxQualite2.setValue(null);
        app.boxResultat2.setValue(null);

        app.table.getSelectionModel().clearSelection();
        if (app.tabs != null && !app.tabs.getPanes().isEmpty()) {
            app.tabs.setExpandedPane(app.tabs.getPanes().get(0));
        }
    }
    
    public static void loadPatient(Main app, Patient p) {

        if (p == null) return;

        app.selectedId = p.getId();
        
        app.txtId.setText(
        	    String.valueOf(p.getId())
        	);

        app.txtDate.setText(p.getDate());
        app.txtNom.setText(p.getNom());
        app.txtPrenom.setText(p.getPrenom());
        app.txtAge.setText(p.getAge());

        app.boxSexe.setValue(p.getSexe());

        app.txtTel.setText(p.getTelephone());

        app.boxAdresse.setValue(p.getAdresse());
        app.boxEtablissement.setValue(p.getEtablissement());

        app.boxDejaTub.setValue(p.getDejaTuberculeux());
        app.boxHiv.setValue(p.getIrv());

        app.boxDiagnostic.setValue(p.getDiagnostic());

        app.txtLat.setText(p.getNumLat());

        app.boxTraitement.setValue(p.getMoisTraitement());

        app.boxResultat1.setValue(p.getResultat1());
        app.txtDateR1.setText(p.getDate1());

        app.boxResultat2.setValue(p.getResultat2());
        app.txtDateR2.setText(p.getDate2());

        app.txtRemarque.setText(p.getRemarque());

        app.boxQualite1.setValue(p.getQualiteCrachat1());
        app.boxNature1.setValue(p.getNature());

        app.txtDateRec1.setText(p.getDateReception1());
        app.txtDateTr1.setText(p.getDateTransmission1());

        app.boxBacillo1.setValue(p.getNomBacillo1());

        app.boxQualite2.setValue(p.getQualiteCrachat2());
        app.boxNature2.setValue(p.getNature2());

        app.txtDateRec2.setText(p.getDateReception2());
        app.txtDateTr2.setText(p.getDateTransmission2());

        app.boxBacillo2.setValue(p.getNomBacillo2());
    }
    
    public static boolean validate(Main app) {

        if (app.txtDate.getText().trim().isEmpty()) {
            app.showError("Date obligatoire");
            return false;
        }

        if (app.txtNom.getText().trim().isEmpty()) {
            app.showError("Nom obligatoire");
            return false;
        }

        if (app.txtPrenom.getText().trim().isEmpty()) {
            app.showError("Prénom obligatoire");
            return false;
        }

        return true;
    }
    
    public static Patient buildPatient(Main app, int id) {

        return new Patient(
                id,
                app.txtDate.getText(),
                app.txtNom.getText(),
                app.txtPrenom.getText(),
                app.txtAge.getText(),
                app.boxSexe.getValue(),
                app.txtTel.getText(),
                app.boxAdresse.getValue(),
                app.boxEtablissement.getValue(),
                app.boxDejaTub.getValue(),
                app.boxHiv.getValue(),
                app.boxDiagnostic.getValue(),
                app.txtLat.getText(),
                app.boxTraitement.getValue(),
                app.boxResultat1.getValue(),
                app.txtDateR1.getText(),
                app.boxResultat2.getValue(),
                app.txtDateR2.getText(),
                app.txtRemarque.getText(),
                app.boxQualite1.getValue(),
                app.boxNature1.getValue(),
                app.txtDateRec1.getText(),
                app.txtDateTr1.getText(),
                app.boxBacillo1.getValue(),
                app.boxQualite2.getValue(),
                app.boxNature2.getValue(),
                app.txtDateRec2.getText(),
                app.txtDateTr2.getText(),
                app.boxBacillo2.getValue()
        );
    }
    
    public static void deleteSelected(Main app) {

        if (app.selectedId == -1) {
            app.showError("Veuillez sélectionner un patient");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText(null);
        alert.setContentText("Supprimer ce patient ?");

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {

            PatientDAO.deletePatient(app.selectedId);

            app.loadPatients();

            app.selectedId = -1;

            app.showInfo("Patient supprimé avec succès");
        }
    }
    
    public static void addPatient(Main app) {

        if (!validate(app)) return;

        Patient p = new Patient(
                PatientDAO.getNextId(),
                app.txtDate.getText(),
                app.txtNom.getText(),
                app.txtPrenom.getText(),
                app.txtAge.getText(),
                app.boxSexe.getValue(),
                app.txtTel.getText(),
                app.boxAdresse.getValue(),
                app.boxEtablissement.getValue(),
                app.boxDejaTub.getValue(),
                app.boxHiv.getValue(),
                app.boxDiagnostic.getValue(),
                app.txtLat.getText(),
                app.boxTraitement.getValue(),
                app.boxResultat1.getValue(),
                app.txtDateR1.getText(),
                app.boxResultat2.getValue(),
                app.txtDateR2.getText(),
                app.txtRemarque.getText(),
                app.boxQualite1.getValue(),
                app.boxNature1.getValue(),
                app.txtDateRec1.getText(),
                app.txtDateTr1.getText(),
                app.boxBacillo1.getValue(),
                app.boxQualite2.getValue(),
                app.boxNature2.getValue(),
                app.txtDateRec2.getText(),
                app.txtDateTr2.getText(),
                app.boxBacillo2.getValue()
        );

        PatientDAO.insertPatient(p);
        
        int stock = SettingsDAO.getStock();

        if (stock > 0) {
            SettingsDAO.updateStock(stock - 1);
        }
        
        app.refreshStockLabel();

        app.loadPatients();

        app.showInfo("Patient ajouté avec succès");
    }
    
    public static void updatePatient(Main app) {

        if (!validate(app)) return;

        if (app.selectedId == -1) {
            app.showError("Veuillez sélectionner un patient à modifier");
            return;
        }

        Patient p = new Patient(
                app.selectedId,
                app.txtDate.getText(),
                app.txtNom.getText(),
                app.txtPrenom.getText(),
                app.txtAge.getText(),
                app.boxSexe.getValue(),
                app.txtTel.getText(),
                app.boxAdresse.getValue(),
                app.boxEtablissement.getValue(),
                app.boxDejaTub.getValue(),
                app.boxHiv.getValue(),
                app.boxDiagnostic.getValue(),
                app.txtLat.getText(),
                app.boxTraitement.getValue(),
                app.boxResultat1.getValue(),
                app.txtDateR1.getText(),
                app.boxResultat2.getValue(),
                app.txtDateR2.getText(),
                app.txtRemarque.getText(),
                app.boxQualite1.getValue(),
                app.boxNature1.getValue(),
                app.txtDateRec1.getText(),
                app.txtDateTr1.getText(),
                app.boxBacillo1.getValue(),
                app.boxQualite2.getValue(),
                app.boxNature2.getValue(),
                app.txtDateRec2.getText(),
                app.txtDateTr2.getText(),
                app.boxBacillo2.getValue()
        );

        PatientDAO.updatePatient(p);

        app.loadPatients();

        app.showInfo("Patient modifié avec succès");
    }
    
    
}