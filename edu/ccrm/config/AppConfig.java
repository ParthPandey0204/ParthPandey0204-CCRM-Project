package edu.ccrm.config;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AppConfig {
    private static AppConfig instance;
    private final int maxCreditsPerSemester;
    private final String applicationName;
    private final String version;
    private final Path dataDirectory;
    private final Path backupDirectory;
    
    private AppConfig() {
        this.applicationName = "Campus Course & Records Manager";
        this.version = "1.0.0";
        this.maxCreditsPerSemester = 21;
        this.dataDirectory = Paths.get("data");
        this.backupDirectory = Paths.get("backups");
    }
    
    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }
    
    public String getApplicationName() {
        return applicationName;
    }
    
    public String getVersion() {
        return version;
    }
    
    public int getMaxCreditsPerSemester() {
        return maxCreditsPerSemester;
    }
    
    public Path getDataDirectory() {
        return dataDirectory;
    }
    
    public Path getBackupDirectory() {
        return backupDirectory;
    }
    
    public String generateBackupFolderName() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        return "backup_" + now.format(formatter);
    }
    
    public void displayPlatformInfo() {
        System.out.println("=== Platform Information ===");
        System.out.println("Java SE (Standard Edition): Desktop and server applications");
        System.out.println("Java ME (Micro Edition): Mobile and embedded devices (deprecated)");
        System.out.println("Java EE (Enterprise Edition): Enterprise web applications (now Jakarta EE)");
        System.out.println();
        System.out.println("Current Application: " + applicationName + " v" + version);
        System.out.println("Running on Java SE");
        System.out.println("Java Version: " + System.getProperty("java.version"));
    }
}