package edu.ccrm.io;

import edu.ccrm.config.AppConfig;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * BackupService provides comprehensive backup functionality using NIO.2 APIs
 * Implements recursive utilities for directory operations
 * 
 * Key Features:
 * - Creates timestamped backup folders
 * - Recursive directory size calculation
 * - Recursive file listing by depth
 * - Backup archiving and restoration
 * - Comprehensive backup reporting
 */
public class BackupService {
    private final AppConfig config;
    private final Path dataDirectory;
    private final Path backupRootDirectory;
    
    // Statistics tracking for recursive operations
    private static class BackupStats {
        long totalFiles = 0;
        long totalSize = 0;
        long totalDirectories = 0;
        Map<String, Long> fileTypeCount = new HashMap<>();
    }
    
    public BackupService() {
        this.config = AppConfig.getInstance();
        this.dataDirectory = config.getDataDirectory();
        this.backupRootDirectory = config.getBackupDirectory();
        initializeBackupDirectory();
    }
    
    /**
     * Initialize backup directory structure using Files.createDirectories()
     */
    private void initializeBackupDirectory() {
        try {
            Files.createDirectories(backupRootDirectory);
            System.out.println("Backup directory initialized: " + backupRootDirectory);
        } catch (IOException e) {
            System.err.println("Failed to create backup directory: " + e.getMessage());
        }
    }
    
    /**
     * Creates a complete backup of all data files to a timestamped folder
     * Uses Path, Files.walk, Files.copy as required in specifications
     * 
     * @return Path to the created backup directory
     * @throws IOException if backup creation fails
     */
    public Path createBackup() throws IOException {
        return createBackup(null);
    }
    
    /**
     * Creates a backup with custom name suffix
     * 
     * @param suffix Custom suffix for backup folder name
     * @return Path to the created backup directory
     * @throws IOException if backup creation fails
     */
    public Path createBackup(String suffix) throws IOException {
        // Generate timestamped backup folder name
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String backupFolderName = "backup_" + timestamp + (suffix != null ? "_" + suffix : "");
        Path backupPath = backupRootDirectory.resolve(backupFolderName);
        
        System.out.println("\n=== CREATING BACKUP ===");
        System.out.println("Backup Name: " + backupFolderName);
        System.out.println("Source: " + dataDirectory);
        System.out.println("Target: " + backupPath);
        
        // Create backup directory using Files.createDirectories()
        Files.createDirectories(backupPath);
        
        // Check if source directory exists using Files.exists()
        if (!Files.exists(dataDirectory)) {
            System.out.println("Warning: Data directory does not exist, creating empty backup folder");
            createBackupManifest(backupPath, new BackupStats());
            return backupPath;
        }
        
        BackupStats stats = new BackupStats();
        
        // Recursively copy all files from data directory to backup using Files.walk()
        try (Stream<Path> paths = Files.walk(dataDirectory)) {
            paths.filter(Files::isRegularFile)
                 .forEach(source -> {
                     try {
                         copyFileToBackup(source, dataDirectory, backupPath, stats);
                     } catch (IOException e) {
                         System.err.println("Failed to backup file: " + source + " - " + e.getMessage());
                     }
                 });
        }
        
        // Create backup manifest file
        createBackupManifest(backupPath, stats);
        
        System.out.println("\n✓ Backup completed successfully!");
        System.out.printf("Files backed up: %d, Total size: %s, Directories: %d%n", 
                         stats.totalFiles, formatFileSize(stats.totalSize), stats.totalDirectories);
        
        return backupPath;
    }
    
    /**
     * Copies a single file to backup location maintaining directory structure
     * Uses Files.copy() as required
     */
    private void copyFileToBackup(Path source, Path sourceRoot, Path backupRoot, BackupStats stats) throws IOException {
        Path relativePath = sourceRoot.relativize(source);
        Path target = backupRoot.resolve(relativePath);
        
        // Create parent directories if they don't exist
        Path parent = target.getParent();
        if (parent != null && !Files.exists(parent)) {
            Files.createDirectories(parent);
            stats.totalDirectories++;
        }
        
        // Copy file with replace existing option using Files.copy()
        Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.COPY_ATTRIBUTES);
        
        // Update statistics
        stats.totalFiles++;
        stats.totalSize += Files.size(source);
        
        // Track file types
        String extension = getFileExtension(source.getFileName().toString());
        stats.fileTypeCount.merge(extension, 1L, Long::sum);
        
        System.out.println("  ✓ Copied: " + relativePath);
    }
    
    /**
     * Creates a manifest file documenting the backup contents
     */
    private void createBackupManifest(Path backupPath, BackupStats stats) throws IOException {
        Path manifestPath = backupPath.resolve("BACKUP_MANIFEST.txt");
        List<String> manifestLines = new ArrayList<>();
        
        manifestLines.add("=== BACKUP MANIFEST ===");
        manifestLines.add("Created: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        manifestLines.add("Application: " + config.getApplicationName() + " v" + config.getVersion());
        manifestLines.add("Backup Location: " + backupPath);
        manifestLines.add("Source Directory: " + dataDirectory);
        manifestLines.add("");
        manifestLines.add("=== STATISTICS ===");
        manifestLines.add("Total Files: " + stats.totalFiles);
        manifestLines.add("Total Size: " + formatFileSize(stats.totalSize));
        manifestLines.add("Total Directories: " + stats.totalDirectories);
        manifestLines.add("");
        manifestLines.add("=== FILE TYPES ===");
        
        if (stats.fileTypeCount.isEmpty()) {
            manifestLines.add("No files backed up");
        } else {
            stats.fileTypeCount.entrySet().stream()
                    .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                    .forEach(entry -> manifestLines.add(entry.getKey() + ": " + entry.getValue() + " files"));
        }
        
        Files.write(manifestPath, manifestLines, StandardCharsets.UTF_8);
        System.out.println("  ✓ Created manifest: BACKUP_MANIFEST.txt");
    }
    
    /**
     * Recursively calculates total size of a directory
     * Demonstrates recursive file system traversal as required
     * 
     * @param directory Directory to calculate size for
     * @return Total size in bytes
     * @throws IOException if directory access fails
     */
    public long calculateDirectorySizeRecursively(Path directory) throws IOException {
        if (!Files.exists(directory) || !Files.isDirectory(directory)) {
            return 0;
        }
        
        return calculateSizeHelper(directory);
    }
    
    /**
     * Recursive helper method for directory size calculation
     * Pure recursive implementation without using Files.walk()
     */
    private long calculateSizeHelper(Path directory) throws IOException {
        long totalSize = 0;
        
        try (DirectoryStream<Path> entries = Files.newDirectoryStream(directory)) {
            for (Path entry : entries) {
                if (Files.isRegularFile(entry)) {
                    totalSize += Files.size(entry);
                } else if (Files.isDirectory(entry)) {
                    // Recursive call for subdirectories
                    totalSize += calculateSizeHelper(entry);
                }
            }
        }
        
        return totalSize;
    }
    
    /**
     * Recursively lists all files and directories up to specified depth
     * Demonstrates recursive file listing with depth control as required
     * 
     * @param directory Starting directory
     * @param maxDepth Maximum depth to traverse
     * @throws IOException if directory access fails
     */
    public void listFilesByDepthRecursively(Path directory, int maxDepth) throws IOException {
        if (!Files.exists(directory) || !Files.isDirectory(directory)) {
            System.out.println("Directory does not exist: " + directory);
            return;
        }
        
        System.out.println("\n=== RECURSIVE FILE LISTING ===");
        System.out.println("Directory: " + directory.toAbsolutePath());
        System.out.println("Max Depth: " + maxDepth);
        System.out.println("=" + "=".repeat(50));
        
        listFilesHelper(directory, 0, maxDepth);
        System.out.println("=" + "=".repeat(50));
        System.out.println("Listing complete.\n");
    }
    
    /**
     * Recursive helper method for file listing with depth tracking
     */
    private void listFilesHelper(Path directory, int currentDepth, int maxDepth) throws IOException {
        if (currentDepth > maxDepth) {
            return;
        }
        
        String indent = "  ".repeat(currentDepth);
        
        try (DirectoryStream<Path> entries = Files.newDirectoryStream(directory)) {
            // Sort entries for consistent output
            List<Path> sortedEntries = new ArrayList<>();
            entries.forEach(sortedEntries::add);
            sortedEntries.sort(Path::compareTo);
            
            for (Path entry : sortedEntries) {
                String fileName = entry.getFileName().toString();
                
                if (Files.isDirectory(entry)) {
                    long dirSize = 0;
                    try {
                        dirSize = calculateDirectorySizeRecursively(entry);
                    } catch (IOException e) {
                        // Continue if we can't calculate size
                    }
                    
                    System.out.printf("%s[DIR]  %s (%s)%n", 
                                    indent, fileName, formatFileSize(dirSize));
                    
                    // Recursive call for subdirectories
                    listFilesHelper(entry, currentDepth + 1, maxDepth);
                } else {
                    long fileSize = Files.size(entry);
                    String lastModified = Files.getLastModifiedTime(entry).toString().substring(0, 19);
                    System.out.printf("%s[FILE] %s (%s, modified: %s)%n", 
                                    indent, fileName, formatFileSize(fileSize), lastModified);
                }
            }
        }
    }
    
    /**
     * Moves old backups to archive directory based on age
     * Uses Files.move() operation as required
     * 
     * @param daysOld Backups older than this many days will be archived
     * @return Number of backups archived
     * @throws IOException if move operations fail
     */
    public int archiveOldBackups(int daysOld) throws IOException {
        Path archiveDir = backupRootDirectory.resolve("archive");
        Files.createDirectories(archiveDir);
        
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(daysOld);
        int archivedCount = 0;
        
        System.out.println("\n=== ARCHIVING OLD BACKUPS ===");
        System.out.println("Archive directory: " + archiveDir);
        System.out.println("Cutoff date: " + cutoffDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        
        try (Stream<Path> backups = Files.list(backupRootDirectory)) {
            List<Path> backupDirs = backups
                    .filter(Files::isDirectory)
                    .filter(path -> !path.getFileName().toString().equals("archive"))
                    .collect(Collectors.toList());
            
            for (Path backup : backupDirs) {
                String dirName = backup.getFileName().toString();
                if (dirName.startsWith("backup_") && dirName.length() >= 22) {
                    try {
                        // Extract timestamp from directory name
                        String timestamp = dirName.substring(7, 22); // backup_yyyyMMdd_HHmmss
                        LocalDateTime backupDate = LocalDateTime.parse(timestamp, 
                                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
                        
                        if (backupDate.isBefore(cutoffDate)) {
                            Path archiveTarget = archiveDir.resolve(dirName);
                            Files.move(backup, archiveTarget); // Using Files.move() as required
                            System.out.println("  ✓ Archived: " + dirName);
                            archivedCount++;
                        }
                    } catch (Exception e) {
                        System.err.println("  ✗ Failed to parse backup date for: " + dirName);
                    }
                }
            }
        }
        
        System.out.println("Archived " + archivedCount + " old backups.");
        return archivedCount;
    }
    
    /**
     * Lists all available backups with their details
     * Demonstrates advanced use of Files.walk and file attributes
     */
    public void listAvailableBackups() throws IOException {
        if (!Files.exists(backupRootDirectory)) {
            System.out.println("No backup directory found.");
            return;
        }
        
        System.out.println("\n=== AVAILABLE BACKUPS ===");
        
        try (Stream<Path> backups = Files.list(backupRootDirectory)) {
            List<Path> backupDirs = backups
                    .filter(Files::isDirectory)
                    .filter(path -> path.getFileName().toString().startsWith("backup_"))
                    .sorted(Comparator.comparing(Path::getFileName).reversed())
                    .collect(Collectors.toList());
            
            if (backupDirs.isEmpty()) {
                System.out.println("No backups found.");
                return;
            }
            
            for (Path backup : backupDirs) {
                displayBackupInfo(backup);
            }
        }
        
        System.out.println("========================\n");
    }
    
    /**
     * Displays detailed information about a specific backup
     */
    private void displayBackupInfo(Path backupPath) throws IOException {
        String backupName = backupPath.getFileName().toString();
        long size = calculateDirectorySizeRecursively(backupPath);
        
        // Count files and directories using Files.walk()
        BackupStats stats = new BackupStats();
        try (Stream<Path> paths = Files.walk(backupPath)) {
            paths.forEach(path -> {
                if (Files.isRegularFile(path)) {
                    stats.totalFiles++;
                } else if (Files.isDirectory(path) && !path.equals(backupPath)) {
                    stats.totalDirectories++;
                }
            });
        }
        
        // Try to parse creation date from folder name
        String creationDate = "Unknown";
        if (backupName.length() >= 22 && backupName.startsWith("backup_")) {
            try {
                String timestamp = backupName.substring(7, 22);
                LocalDateTime date = LocalDateTime.parse(timestamp, 
                        DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
                creationDate = date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            } catch (Exception e) {
                // Keep "Unknown" if parsing fails
            }
        }
        
        System.out.printf("📁 Backup: %s%n", backupName);
        System.out.printf("   Created: %s%n", creationDate);
        System.out.printf("   Size: %s%n", formatFileSize(size));
        System.out.printf("   Files: %d, Directories: %d%n", stats.totalFiles, stats.totalDirectories);
        System.out.println();
    }
    
    /**
     * Generates a comprehensive backup system report
     * Demonstrates comprehensive use of NIO.2 APIs
     */
    public void generateBackupReport() throws IOException {
        System.out.println("\n=== BACKUP SYSTEM REPORT ===");
        System.out.println("Generated: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        System.out.println("Backup Root: " + backupRootDirectory.toAbsolutePath());
        
        if (!Files.exists(backupRootDirectory)) {
            System.out.println("❌ Backup directory does not exist.");
            return;
        }
        
        long totalBackupSize = calculateDirectorySizeRecursively(backupRootDirectory);
        System.out.println("Total Backup Size: " + formatFileSize(totalBackupSize));
        
        // Count total backups
        try (Stream<Path> backups = Files.list(backupRootDirectory)) {
            long backupCount = backups
                    .filter(Files::isDirectory)
                    .filter(path -> path.getFileName().toString().startsWith("backup_"))
                    .count();
            System.out.println("Total Backups: " + backupCount);
        }
        
        System.out.println("============================\n");
    }
    
    /**
     * Restores data from a specific backup
     * Uses Files.copy() with replace existing option
     * 
     * @param backupName Name of backup directory to restore from
     * @throws IOException if restore operation fails
     */
    public void restoreFromBackup(String backupName) throws IOException {
        Path backupPath = backupRootDirectory.resolve(backupName);
        
        if (!Files.exists(backupPath) || !Files.isDirectory(backupPath)) {
            throw new IOException("Backup not found: " + backupName);
        }
        
        System.out.println("\n=== RESTORING FROM BACKUP ===");
        System.out.println("Source: " + backupPath);
        System.out.println("Target: " + dataDirectory);
        
        // Create data directory if it doesn't exist
        Files.createDirectories(dataDirectory);
        
        int restoredFiles = 0;
        
        // Recursively copy all files from backup to data directory using Files.walk()
        try (Stream<Path> paths = Files.walk(backupPath)) {
            paths.filter(Files::isRegularFile)
                 .filter(path -> !path.getFileName().toString().equals("BACKUP_MANIFEST.txt"))
                 .forEach(source -> {
                     try {
                         Path relativePath = backupPath.relativize(source);
                         Path target = dataDirectory.resolve(relativePath);
                         
                         // Create parent directories if needed
                         if (target.getParent() != null) {
                             Files.createDirectories(target.getParent());
                         }
                         
                         // Copy file using Files.copy()
                         Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
                         System.out.println("  ✓ Restored: " + relativePath);
                     } catch (IOException e) {
                         System.err.println("  ✗ Failed to restore: " + source + " - " + e.getMessage());
                     }
                 });
        }
        
        System.out.println("✓ Restore completed successfully!");
    }
    
    // Utility methods
    
    private String getFileExtension(String fileName) {
        int lastDot = fileName.lastIndexOf('.');
        return lastDot > 0 ? fileName.substring(lastDot) : "no extension";
    }
    
    private String formatFileSize(long size) {
        if (size < 1024) return size + " B";
        else if (size < 1024 * 1024) return String.format("%.2f KB", size / 1024.0);
        else if (size < 1024 * 1024 * 1024) return String.format("%.2f MB", size / (1024.0 * 1024.0));
        else return String.format("%.2f GB", size / (1024.0 * 1024.0 * 1024.0));
    }
    
    // Getters for integration with other services
    public Path getBackupRootDirectory() {
        return backupRootDirectory;
    }
    
    public Path getDataDirectory() {
        return dataDirectory;
    }
}