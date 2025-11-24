package edu.ccrm.io;

import edu.ccrm.domain.*;
import edu.ccrm.config.AppConfig;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FileIOService {
    private final AppConfig config;
    private final Path dataDir;
    private final Path backupDir;
    
    public FileIOService() {
        this.config = AppConfig.getInstance();
        this.dataDir = config.getDataDirectory();
        this.backupDir = config.getBackupDirectory();
        initializeDirectories();
    }
    
    private void initializeDirectories() {
        try {
            Files.createDirectories(dataDir);
            Files.createDirectories(backupDir);
            System.out.println("Data directories initialized");
        } catch (IOException e) {
            System.err.println("Failed to create directories: " + e.getMessage());
        }
    }
    
    public void importStudentsFromCSV(String filename, Map<String, Student> students) throws IOException {
        Path filePath = dataDir.resolve(filename);
        if (!Files.exists(filePath)) {
            throw new IOException("File not found: " + filename);
        }
        
        try (Stream<String> lines = Files.lines(filePath)) {
            lines.skip(1) // Skip header
                 .filter(line -> !line.trim().isEmpty())
                 .forEach(line -> {
                     try {
                         Student student = parseStudentFromCSV(line);
                         students.put(student.getId(), student);
                     } catch (Exception e) {
                         System.err.println("Error parsing student line: " + line + " - " + e.getMessage());
                     }
                 });
            System.out.println("Students imported successfully from " + filename);
        }
    }
    
    public void importCoursesFromCSV(String filename, Map<String, Course> courses) throws IOException {
        Path filePath = dataDir.resolve(filename);
        if (!Files.exists(filePath)) {
            throw new IOException("File not found: " + filename);
        }
        
        try (Stream<String> lines = Files.lines(filePath)) {
            lines.skip(1) // Skip header
                 .filter(line -> !line.trim().isEmpty())
                 .forEach(line -> {
                     try {
                         Course course = parseCourseFromCSV(line);
                         courses.put(course.getCode(), course);
                     } catch (Exception e) {
                         System.err.println("Error parsing course line: " + line + " - " + e.getMessage());
                     }
                 });
            System.out.println("Courses imported successfully from " + filename);
        }
    }
    
    public void exportStudentsToCSV(String filename, Collection<Student> students) throws IOException {
        Path filePath = dataDir.resolve(filename);
        
        List<String> lines = new ArrayList<>();
        lines.add("ID,RegNo,FullName,Email,Status,RegistrationDate,IsActive,EnrolledCourses");
        
        for (Student student : students) {
            String coursesList = String.join(";", student.getEnrolledCourses());
            String line = String.format("%s,%s,%s,%s,%s,%s,%s,\"%s\"",
                student.getId(),
                student.getRegNo(),
                student.getFullName(),
                student.getEmail(),
                student.getStatus(),
                student.getRegistrationDate(),
                student.isActive(),
                coursesList);
            lines.add(line);
        }
        
        Files.write(filePath, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        System.out.println("Students exported to " + filename);
    }
    
    public void exportCoursesToCSV(String filename, Collection<Course> courses) throws IOException {
        Path filePath = dataDir.resolve(filename);
        
        List<String> lines = new ArrayList<>();
        lines.add("Code,Title,Credits,InstructorId,Semester,Department,IsActive,CreatedDate,MaxEnrollment");
        
        for (Course course : courses) {
            String line = String.format("%s,\"%s\",%d,%s,%s,%s,%s,%s,%d",
                course.getCode(),
                course.getTitle(),
                course.getCredits(),
                course.getInstructorId() != null ? course.getInstructorId() : "",
                course.getSemester(),
                course.getDepartment(),
                course.isActive(),
                course.getCreatedDate(),
                course.getMaxEnrollment());
            lines.add(line);
        }
        
        Files.write(filePath, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        System.out.println("Courses exported to " + filename);
    }
    
    public void exportEnrollmentsToCSV(String filename, Collection<Enrollment> enrollments) throws IOException {
        Path filePath = dataDir.resolve(filename);
        
        List<String> lines = new ArrayList<>();
        lines.add("EnrollmentId,StudentId,CourseCode,EnrollmentDate,CompletionDate,Marks,Grade,Status");
        
        for (Enrollment enrollment : enrollments) {
            String line = String.format("%s,%s,%s,%s,%s,%s,%s,%s",
                enrollment.getEnrollmentId(),
                enrollment.getStudentId(),
                enrollment.getCourseCode(),
                enrollment.getEnrollmentDate(),
                enrollment.getCompletionDate() != null ? enrollment.getCompletionDate() : "",
                enrollment.getMarks() != null ? enrollment.getMarks() : "",
                enrollment.getGrade() != null ? enrollment.getGrade().getLetter() : "",
                enrollment.getStatus());
            lines.add(line);
        }
        
        Files.write(filePath, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        System.out.println("Enrollments exported to " + filename);
    }
    
    public Path createBackup() throws IOException {
        String backupFolderName = config.generateBackupFolderName();
        Path backupPath = backupDir.resolve(backupFolderName);
        Files.createDirectories(backupPath);
        
        // Copy all files from data directory to backup
        if (Files.exists(dataDir)) {
            try (Stream<Path> files = Files.walk(dataDir, 1)) {
                files.filter(Files::isRegularFile)
                     .forEach(source -> {
                         try {
                             Path target = backupPath.resolve(source.getFileName());
                             Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
                         } catch (IOException e) {
                             System.err.println("Failed to copy file: " + source + " - " + e.getMessage());
                         }
                     });
            }
        }
        
        System.out.println("Backup created at: " + backupPath);
        return backupPath;
    }
    
    // Recursive method to calculate directory size
    public long calculateDirectorySizeRecursively(Path directory) throws IOException {
        if (!Files.exists(directory) || !Files.isDirectory(directory)) {
            return 0;
        }
        
        try (Stream<Path> files = Files.walk(directory)) {
            return files.filter(Files::isRegularFile)
                       .mapToLong(file -> {
                           try {
                               return Files.size(file);
                           } catch (IOException e) {
                               System.err.println("Error getting size of file: " + file);
                               return 0;
                           }
                       })
                       .sum();
        }
    }
    
    // Recursive method to list files by depth
    public void listFilesByDepthRecursively(Path directory, int maxDepth) throws IOException {
        if (!Files.exists(directory) || !Files.isDirectory(directory)) {
            System.out.println("Directory does not exist: " + directory);
            return;
        }
        
        System.out.println("\n=== Files in " + directory + " (Max Depth: " + maxDepth + ") ===");
        try (Stream<Path> files = Files.walk(directory, maxDepth)) {
            files.forEach(path -> {
                int depth = path.getNameCount() - directory.getNameCount();
                String indent = "  ".repeat(depth);
                String type = Files.isDirectory(path) ? "[DIR]" : "[FILE]";
                System.out.println(indent + type + " " + path.getFileName());
            });
        }
        System.out.println("=== End of file listing ===\n");
    }
    
    public void displayBackupInfo() throws IOException {
        System.out.println("\n=== BACKUP INFORMATION ===");
        System.out.println("Backup Directory: " + backupDir);
        
        if (Files.exists(backupDir)) {
            long totalSize = calculateDirectorySizeRecursively(backupDir);
            System.out.println("Total Backup Size: " + formatFileSize(totalSize));
            
            try (Stream<Path> backups = Files.list(backupDir)) {
                List<Path> backupFolders = backups.filter(Files::isDirectory)
                                                 .sorted()
                                                 .collect(Collectors.toList());
                                                 
                System.out.println("Number of Backups: " + backupFolders.size());
                
                if (!backupFolders.isEmpty()) {
                    System.out.println("\nBackup Folders:");
                    backupFolders.forEach(backup -> {
                        try {
                            long size = calculateDirectorySizeRecursively(backup);
                            System.out.println("  " + backup.getFileName() + " (" + formatFileSize(size) + ")");
                        } catch (IOException e) {
                            System.out.println("  " + backup.getFileName() + " (size unknown)");
                        }
                    });
                }
            }
        } else {
            System.out.println("No backups found");
        }
        System.out.println("========================\n");
    }
    
    private Student parseStudentFromCSV(String line) {
        String[] parts = line.split(",");
        if (parts.length < 6) {
            throw new IllegalArgumentException("Invalid student CSV format");
        }
        
        return new Student.Builder()
                .setId(parts[0].trim())
                .setRegNo(parts[1].trim())
                .setFullName(parts[2].trim())
                .setEmail(parts[3].trim())
                .setStatus(Student.StudentStatus.valueOf(parts[4].trim()))
                .build();
    }
    
    private Course parseCourseFromCSV(String line) {
        String[] parts = line.split(",");
        if (parts.length < 6) {
            throw new IllegalArgumentException("Invalid course CSV format");
        }
        
        return Course.builder()
                .setCode(parts[0].trim())
                .setTitle(parts[1].trim().replace("\"", ""))
                .setCredits(Integer.parseInt(parts[2].trim()))
                .setInstructorId(parts[3].trim().isEmpty() ? null : parts[3].trim())
                .setSemester(Semester.valueOf(parts[4].trim()))
                .setDepartment(parts[5].trim())
                .build();
    }
    
    private String formatFileSize(long size) {
        if (size < 1024) return size + " B";
        else if (size < 1024 * 1024) return String.format("%.2f KB", size / 1024.0);
        else if (size < 1024 * 1024 * 1024) return String.format("%.2f MB", size / (1024.0 * 1024.0));
        else return String.format("%.2f GB", size / (1024.0 * 1024.0 * 1024.0));
    }
    
    public Path getDataDirectory() {
        return dataDir;
    }
    
    public Path getBackupDirectory() {
        return backupDir;
    }
}