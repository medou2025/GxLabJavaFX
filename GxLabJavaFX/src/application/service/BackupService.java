package application.service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import application.dao.PatientDAO;

public class BackupService {

    public static void createBackup() {

        try {

            String dbPath = PatientDAO.getCurrentDbPath();

            File source = new File(dbPath);

            File backupDir = new File("backup");

            if (!backupDir.exists()) {
                backupDir.mkdirs();
            }

            String fileName =
                    "backup_"
                    + java.time.LocalDateTime.now()
                    .format(
                        java.time.format.DateTimeFormatter
                        .ofPattern("yyyy-MM-dd_HH-mm")
                    )
                    + ".db";

            File dest = new File(backupDir, fileName);

            Files.copy(
                    source.toPath(),
                    dest.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );
            
            File[] files = backupDir.listFiles();

            if (files != null && files.length > 30) {

                java.util.Arrays.sort(files);

                for (int i = 0; i < files.length - 30; i++) {
                    files[i].delete();
                }
            }

            System.out.println(
                    "Backup created: "
                    + dest.getAbsolutePath()
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void restoreBackup(File backupFile) {

        try {

            String dbPath = PatientDAO.getCurrentDbPath();

            Files.copy(
                    backupFile.toPath(),
                    new File(dbPath).toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Backup restored");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}