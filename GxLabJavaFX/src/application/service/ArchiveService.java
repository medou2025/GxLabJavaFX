package application.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;

import application.model.Patient;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ArchiveService {
	
	public static class YearStats {
	    public int tests = 0;
	    public int positifs = 0;
	    public int rr = 0;
	    public int negatifs = 0;
	    public int erreurs = 0;
	    public int invalides = 0;
	    public int nonRecu = 0;
	}
	
	
	public static ObservableList<Patient> searchArchive(String keyword) {

	    ObservableList<Patient> results = FXCollections.observableArrayList();

	    String[] dbPaths = {
	            "C:\\sqlite\\archives\\db2023Gx.db",
	            "C:\\sqlite\\archives\\db2024Gx.db",
	            "C:\\sqlite\\archives\\db2025Gx.db"
	    };

	    String sql = "SELECT * FROM patients "
	            + "WHERE Nom LIKE ? OR Prenom LIKE ? OR Num_de_LAT LIKE ? OR Adresse LIKE ? OR Telephone LIKE ?";

	    for (String dbPath : dbPaths) {

	        try (
	                Connection conn = DriverManager.getConnection("jdbc:sqlite:" + dbPath);
	                PreparedStatement pst = conn.prepareStatement(sql)
	        ) {

	            String k = "%" + keyword + "%";

	            pst.setString(1, k);
	            pst.setString(2, k);
	            pst.setString(3, k);
	            pst.setString(4, k);
	            pst.setString(5, k);

	            ResultSet rs = pst.executeQuery();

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

	                p.setSourceDb(dbPath.substring(dbPath.lastIndexOf("\\") + 1));

	                results.add(p);
	            }

	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	    }

	    return results;
	}
	
	public static ObservableList<Patient> searchOldArchive(String keyword) {

	    ObservableList<Patient> results =
	            FXCollections.observableArrayList();

	    String[] dbPaths = {
	            "C:\\sqlite\\archives\\db2019db.db",
	            "C:\\sqlite\\archives\\db2020db.db",
	            "C:\\sqlite\\archives\\db2021db.db",
	            "C:\\sqlite\\archives\\db2022db.db"
	    };

	    String sql = "SELECT id, Date, Nom, Prenom, Sexe, Age, Adresse, "
	            + "Etablissement_demandeur, deja_tuberculeux, IRV, Diagnostic, "
	            + "Num_de_LAT, Mois_de_traitement, Nature, Resultat1, Date1, "
	            + "resultat2, Date2, Resultat_xpert, Date_Xpert, "
	            + "Remarques, Telephone, QualiteCrachat "
	            + "FROM patients "
	            + "WHERE Nom LIKE ? OR Prenom LIKE ? OR Num_de_LAT LIKE ? OR Adresse LIKE ? OR Telephone LIKE ?";

	    for (String dbPath : dbPaths) {

	        try (
	                Connection conn = DriverManager.getConnection("jdbc:sqlite:" + dbPath);
	                PreparedStatement pst = conn.prepareStatement(sql)
	        ) {

	            String k = "%" + keyword + "%";

	            pst.setString(1, k);
	            pst.setString(2, k);
	            pst.setString(3, k);
	            pst.setString(4, k);
	            pst.setString(5, k);

	            ResultSet rs = pst.executeQuery();

	            while (rs.next()) {

	                String xpertResult = rs.getString("Resultat_xpert");
	                String xpertDate = rs.getString("Date_Xpert");

	                if (xpertResult == null || xpertResult.trim().isEmpty()) {
	                    xpertResult = rs.getString("Resultat1");
	                }

	                if (xpertDate == null || xpertDate.trim().isEmpty()) {
	                    xpertDate = rs.getString("Date1");
	                }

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
	                        xpertResult,
	                        xpertDate,
	                        rs.getString("resultat2"),
	                        rs.getString("Date2"),
	                        rs.getString("Remarques"),
	                        rs.getString("QualiteCrachat"),
	                        rs.getString("Nature"),
	                        rs.getString("Date"),
	                        "",
	                        "",
	                        "",
	                        "",
	                        "",
	                        "",
	                        ""
	                );

	                p.setSourceDb(dbPath.substring(dbPath.lastIndexOf("\\") + 1));

	                results.add(p);
	            }

	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	    }

	    return results;
	}
	

	
	public static HashMap<String, YearStats> buildArchiveStats() {

	    HashMap<String, YearStats> stats = new HashMap<>();

	    String[][] dbs = {
	            {"2019", "C:\\sqlite\\archives\\db2019db.db", "old"},
	            {"2020", "C:\\sqlite\\archives\\db2020db.db", "old"},
	            {"2021", "C:\\sqlite\\archives\\db2021db.db", "old"},
	            {"2022", "C:\\sqlite\\archives\\db2022db.db", "old"},
	            {"2023", "C:\\sqlite\\archives\\db2023Gx.db", "new"},
	            {"2024", "C:\\sqlite\\archives\\db2024Gx.db", "new"},
	            {"2025", "C:\\sqlite\\archives\\db2025Gx.db", "new"}
	    };

	    for (String[] db : dbs) {

	        String year = db[0];
	        String path = db[1];
	        String type = db[2];

	        YearStats ys = new YearStats();
	        stats.put(year, ys);

	        String sql;

	        if (type.equals("old")) {
	            sql = "SELECT Resultat_xpert FROM patients";
	        } else {
	            sql = "SELECT Resultat1, Resultat2 FROM patients";
	        }

	        try (
	                Connection conn = DriverManager.getConnection("jdbc:sqlite:" + path);
	                PreparedStatement pst = conn.prepareStatement(sql);
	                ResultSet rs = pst.executeQuery()
	        ) {

	            while (rs.next()) {

	                if (type.equals("old")) {
	                    countArchiveResult(ys, rs.getString("Resultat_xpert"));
	                } else {
	                    countArchiveResult(ys, rs.getString("Resultat1"));
	                    countArchiveResult(ys, rs.getString("Resultat2"));
	                }
	            }

	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	    }

	    return stats;
	}
	
	private static void countArchiveResult(YearStats ys, String r) {

	    if (r == null) return;

	    r = r.trim();

	    if (r.isEmpty()
	            || r.equals("--------------")
	            || r.equals("Aucun résultat")) {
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

}