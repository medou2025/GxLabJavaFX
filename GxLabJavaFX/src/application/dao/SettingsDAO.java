package application.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import javafx.scene.control.ComboBox;

public class SettingsDAO {

    public static void createSettingsTable() {
        String sql = "CREATE TABLE IF NOT EXISTS app_lists ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "type TEXT NOT NULL,"
                + "value TEXT NOT NULL,"
                + "UNIQUE(type, value)"
                + ")";

        try (Connection conn = PatientDAO.connect();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void createStockTable() {

        String sql = """
            CREATE TABLE IF NOT EXISTS stock_cartouches (
                id INTEGER PRIMARY KEY,
                stock INTEGER
            )
        """;

        try (Connection conn = PatientDAO.connect();
             Statement st = conn.createStatement()) {

            st.execute(sql);

            ResultSet rs = st.executeQuery(
                    "SELECT COUNT(*) FROM stock_cartouches"
            );

            if (rs.next() && rs.getInt(1) == 0) {

                st.executeUpdate(
                        "INSERT INTO stock_cartouches(id, stock) VALUES(1, 0)"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static int getStock() {

        try (Connection conn = PatientDAO.connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(
                     "SELECT stock FROM stock_cartouches WHERE id=1"
             )) {

            if (rs.next()) {
                return rs.getInt("stock");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
    
    public static void updateStock(int value) {

        try (Connection conn = PatientDAO.connect();
             PreparedStatement ps = conn.prepareStatement(
                     "UPDATE stock_cartouches SET stock=? WHERE id=1"
             )) {

            ps.setInt(1, value);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveListValue(String type, String value) {
        String sql = "INSERT OR IGNORE INTO app_lists (type, value) VALUES (?, ?)";

        try (Connection conn = PatientDAO.connect();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, type);
            pst.setString(2, value);
            pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteListValue(String type, String value) {
        String sql = "DELETE FROM app_lists WHERE type=? AND value=?";

        try (Connection conn = PatientDAO.connect();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, type);
            pst.setString(2, value);
            pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    
    public static void loadListValues(
            ComboBox<String> boxAdresse,
            ComboBox<String> boxSearchAdresse,
            ComboBox<String> boxEtablissement,
            ComboBox<String> boxSearchEtab,
            ComboBox<String> boxBacillo1,
            ComboBox<String> boxBacillo2
    ) {

        String sql = "SELECT type, value FROM app_lists";

        try (Connection conn = PatientDAO.connect();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                String type = rs.getString("type");
                String value = rs.getString("value");

                if (type.equals("adresse")) {

                    if (!boxAdresse.getItems().contains(value))
                        boxAdresse.getItems().add(value);

                    if (!boxSearchAdresse.getItems().contains(value))
                        boxSearchAdresse.getItems().add(value);
                }

                else if (type.equals("etablissement")) {

                    if (!boxEtablissement.getItems().contains(value))
                        boxEtablissement.getItems().add(value);

                    if (!boxSearchEtab.getItems().contains(value))
                        boxSearchEtab.getItems().add(value);
                }

                else if (type.equals("bacillo")) {

                    if (!boxBacillo1.getItems().contains(value))
                        boxBacillo1.getItems().add(value);

                    if (!boxBacillo2.getItems().contains(value))
                        boxBacillo2.getItems().add(value);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}