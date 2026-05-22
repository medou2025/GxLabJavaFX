package application.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import application.model.Patient;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class PatientDAO {

    private static String dbPath =
            "C:\\sqlite\\2026\\dbGx.db";

    public static void setDbPath(String path) {
        dbPath = path;
    }

    public static String getDbPath() {
        return dbPath;
    }

    public static Connection connect() throws Exception {

        Class.forName("org.sqlite.JDBC");
        System.out.println("DB USED = " + dbPath);

        return DriverManager.getConnection(
                "jdbc:sqlite:" + dbPath
        );
    }
    
    public static ObservableList<Patient> loadPatients() {

        ObservableList<Patient> list =
                FXCollections.observableArrayList();

        String sql = "SELECT * FROM patients";

        try (
            Connection conn = connect();
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery()
        ) {

            while (rs.next()) {

                Patient p = new Patient(
                        rs.getInt("id"),
                        rs.getString("Date"),
                        rs.getString("Nom"),
                        rs.getString("Prenom"),
                        rs.getString("Age"),
                        rs.getString("Sexe"),
                        rs.getString("Telephone"),
                        rs.getString("Adresse"),
                        rs.getString("Etablissement_demandeur"),
                        rs.getString("deja_tuberculeux"),
                        rs.getString("IRV"),
                        rs.getString("Diagnostic"),
                        rs.getString("Num_de_LAT"),
                        rs.getString("Mois_de_traitement"),
                        rs.getString("Resultat1"),
                        rs.getString("Date1"),
                        rs.getString("Resultat2"),
                        rs.getString("Date2"),
                        rs.getString("Remarque"),
                        rs.getString("QualiteCrachat1"),
                        rs.getString("Nature"),
                        rs.getString("Date_de_reception1"),
                        rs.getString("Date_de_transmission1"),
                        rs.getString("Nom_bacillo1"),
                        rs.getString("QualiteCrachat2"),
                        rs.getString("Nature2"),
                        rs.getString("Date_de_reception2"),
                        rs.getString("Date_de_transmission2"),
                        rs.getString("Nom_bacillo2")
                );

                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public static int getNextId() {

        String sql = "SELECT MAX(id) FROM patients";

        try (
            Connection conn = connect();
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery()
        ) {

            if (rs.next()) {
                return rs.getInt(1) + 1;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 1;
    }
    
    public static void insertPatient(Patient p) {

        String sql = "INSERT INTO patients "
                + "(id, Date, Nom, Prenom, Age, Sexe, Telephone, Adresse, "
                + "Etablissement_demandeur, deja_tuberculeux, IRV, Diagnostic, "
                + "Num_de_LAT, Mois_de_traitement, Resultat1, Date1, Resultat2, Date2, Remarque, "
                + "QualiteCrachat1, Nature, Date_de_reception1, Date_de_transmission1, Nom_bacillo1, "
                + "QualiteCrachat2, Nature2, Date_de_reception2, Date_de_transmission2, Nom_bacillo2) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, p.getId());
            pst.setString(2, p.getDate());
            pst.setString(3, p.getNom());
            pst.setString(4, p.getPrenom());
            pst.setString(5, p.getAge());
            pst.setString(6, p.getSexe());
            pst.setString(7, p.getTelephone());
            pst.setString(8, p.getAdresse());
            pst.setString(9, p.getEtablissement());
            pst.setString(10, p.getDejaTuberculeux());
            pst.setString(11, p.getIrv());
            pst.setString(12, p.getDiagnostic());
            pst.setString(13, p.getNumLat());
            pst.setString(14, p.getMoisTraitement());
            pst.setString(15, p.getResultat1());
            pst.setString(16, p.getDate1());
            pst.setString(17, p.getResultat2());
            pst.setString(18, p.getDate2());
            pst.setString(19, p.getRemarque());
            pst.setString(20, p.getQualiteCrachat1());
            pst.setString(21, p.getNature());
            pst.setString(22, p.getDateReception1());
            pst.setString(23, p.getDateTransmission1());
            pst.setString(24, p.getNomBacillo1());
            pst.setString(25, p.getQualiteCrachat2());
            pst.setString(26, p.getNature2());
            pst.setString(27, p.getDateReception2());
            pst.setString(28, p.getDateTransmission2());
            pst.setString(29, p.getNomBacillo2());

            pst.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void updatePatient(Patient p) {

        String sql = "UPDATE patients SET "
                + "Date=?, Nom=?, Prenom=?, Age=?, Sexe=?, Telephone=?, Adresse=?, "
                + "Etablissement_demandeur=?, deja_tuberculeux=?, IRV=?, Diagnostic=?, "
                + "Num_de_LAT=?, Mois_de_traitement=?, Resultat1=?, Date1=?, Resultat2=?, Date2=?, Remarque=?, "
                + "QualiteCrachat1=?, Nature=?, Date_de_reception1=?, Date_de_transmission1=?, Nom_bacillo1=?, "
                + "QualiteCrachat2=?, Nature2=?, Date_de_reception2=?, Date_de_transmission2=?, Nom_bacillo2=? "
                + "WHERE id=?";

        try (Connection conn = connect();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, p.getDate());
            pst.setString(2, p.getNom());
            pst.setString(3, p.getPrenom());
            pst.setString(4, p.getAge());
            pst.setString(5, p.getSexe());
            pst.setString(6, p.getTelephone());
            pst.setString(7, p.getAdresse());
            pst.setString(8, p.getEtablissement());
            pst.setString(9, p.getDejaTuberculeux());
            pst.setString(10, p.getIrv());
            pst.setString(11, p.getDiagnostic());
            pst.setString(12, p.getNumLat());
            pst.setString(13, p.getMoisTraitement());
            pst.setString(14, p.getResultat1());
            pst.setString(15, p.getDate1());
            pst.setString(16, p.getResultat2());
            pst.setString(17, p.getDate2());
            pst.setString(18, p.getRemarque());
            pst.setString(19, p.getQualiteCrachat1());
            pst.setString(20, p.getNature());
            pst.setString(21, p.getDateReception1());
            pst.setString(22, p.getDateTransmission1());
            pst.setString(23, p.getNomBacillo1());
            pst.setString(24, p.getQualiteCrachat2());
            pst.setString(25, p.getNature2());
            pst.setString(26, p.getDateReception2());
            pst.setString(27, p.getDateTransmission2());
            pst.setString(28, p.getNomBacillo2());
            pst.setInt(29, p.getId());

            pst.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void deletePatient(int id) {

        String sql = "DELETE FROM patients WHERE id=?";

        try (Connection conn = connect();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);
            pst.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static String getCurrentDbPath() {
        return dbPath;
    }
    
    public static void updateDoctorNameInRemarque(String oldName, String newName) {

        String sql =
                "UPDATE patients SET Remarque = ? WHERE TRIM(Remarque) = TRIM(?)";

        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, newName.trim());
            ps.setString(2, oldName.trim());

            int rows = ps.executeUpdate();

            System.out.println("OLD = [" + oldName + "]");
            System.out.println("NEW = [" + newName + "]");
            System.out.println("Rows updated = " + rows);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}