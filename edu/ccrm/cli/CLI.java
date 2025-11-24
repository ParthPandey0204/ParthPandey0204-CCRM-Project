package edu.ccrm.cli;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.*;
import edu.ccrm.service.*;
import edu.ccrm.io.FileIOService;
import edu.ccrm.util.*;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class CLI {
    private final Scanner scanner;
    private final AppConfig config;
    private final StudentService studentService;
    private final CourseService courseService;
    private final FileIOService fileIOService;
    private boolean isRunning;
    
    public CLI() {
        this.scanner = new Scanner(System.in);
        this.config = AppConfig.getInstance();
        this.studentService = new StudentService();
        this.courseService = new CourseService();
        this.fileIOService = new FileIOService();
        this.isRunning = true;
        
        initializeSampleData();
    }
    
    public void start() {
        System.out.println("=".repeat(60));
        System.out.println("    WELCOME TO " + config.getApplicationName().toUpperCase());
        System.out.println("    Version: " + config.getVersion());
        System.out.println("=".repeat(60));
        
        config.displayPlatformInfo();
        
        // Main application loop with labeled break example
        mainLoop: while (isRunning) {
            try {
                displayMainMenu();
                int choice = getIntInput("Enter your choice: ");
                
                // Enhanced switch expression (Java 14+) or traditional switch
                switch (choice) {
                    case 1:
                        handleStudentManagement();
                        break;
                    case 2:
                        handleCourseManagement();
                        break;
                    case 3:
                        handleEnrollmentManagement();
                        break;
                    case 4:
                        handleGradeManagement();
                        break;
                    case 5:
                        handleFileOperations();
                        break;
                    case 6:
                        handleReports();
                        break;
                    case 7:
                        handleBackupOperations();
                        break;
                    case 8:
                        demonstrateArrayOperations();
                        break;
                    case 9:
                        demonstrateLoopControls();
                        break;
                    case 0:
                        System.out.println("Thank you for using " + config.getApplicationName() + "!");
                        isRunning = false;
                        break mainLoop; // Labeled break example
                    default:
                        System.out.println("Invalid choice! Please try again.");
                        continue mainLoop; // Labeled continue example
                }
                
                if (isRunning) {
                    System.out.println("\nPress Enter to continue...");
                    scanner.nextLine();
                }
                
            } catch (Exception e) {
                System.err.println("An error occurred: " + e.getMessage());
                scanner.nextLine(); // Clear the buffer
            }
        }
        
        scanner.close();
    }
    
    private void displayMainMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("               MAIN MENU");
        System.out.println("=".repeat(50));
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Grade Management");
        System.out.println("5. File Operations (Import/Export)");
        System.out.println("6. Reports & Analytics");
        System.out.println("7. Backup Operations");
        System.out.println("8. Demonstrate Array Operations");
        System.out.println("9. Demonstrate Loop Controls");
        System.out.println("0. Exit");
        System.out.println("=".repeat(50));
    }
    
    private void handleStudentManagement() {
        boolean backToMain = false;
        
        while (!backToMain) {
            System.out.println("\n=== STUDENT MANAGEMENT ===");
            System.out.println("1. Add Student");
            System.out.println("2. List All Students");
            System.out.println("3. Search Students");
            System.out.println("4. Update Student");
            System.out.println("5. Deactivate Student");
            System.out.println("6. Display Student Profile");
            System.out.println("7. Print Student Transcript");
            System.out.println("0. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> listAllStudents();
                case 3 -> searchStudents();
                case 4 -> updateStudent();
                case 5 -> deactivateStudent();
                case 6 -> displayStudentProfile();
                case 7 -> printStudentTranscript();
                case 0 -> backToMain = true;
                default -> System.out.println("Invalid choice!");
            }
        }
    }
    
    // Additional methods continue here (due to file size limits)
    // ... (remaining methods would be included in the complete file)
    
    private void addStudent() {
        try {
            System.out.println("\n=== ADD NEW STUDENT ===");
            String id = getStringInput("Enter Student ID (format: STU1234): ");
            ValidationUtil.validateStudentId(id);
            
            if (studentService.exists(id)) {
                System.out.println("Student ID already exists!");
                return;
            }
            
            String regNo = getStringInput("Enter Registration Number: ");
            String fullName = getStringInput("Enter Full Name: ");
            String email = getStringInput("Enter Email: ");
            ValidationUtil.validateEmail(email);
            
            Student student = new Student.Builder()
                    .setId(id)
                    .setRegNo(regNo)
                    .setFullName(fullName)
                    .setEmail(email)
                    .build();
            
            studentService.save(student);
            System.out.println("Student added successfully!");
            
        } catch (Exception e) {
            System.err.println("Error adding student: " + e.getMessage());
        }
    }
    
    private void initializeSampleData() {
        try {
            // Add sample students
            Student student1 = new Student.Builder()
                    .setId("STU001")
                    .setRegNo("2024001")
                    .setFullName("Alice Johnson")
                    .setEmail("alice@university.edu")
                    .build();
            
            Student student2 = new Student.Builder()
                    .setId("STU002")
                    .setRegNo("2024002")
                    .setFullName("Bob Smith")
                    .setEmail("bob@university.edu")
                    .build();
            
            studentService.save(student1);
            studentService.save(student2);
            
            // Add sample courses
            Course course1 = Course.builder()
                    .setCode("CS101")
                    .setTitle("Introduction to Computer Science")
                    .setCredits(3)
                    .setDepartment("Computer Science")
                    .setSemester(Semester.FALL)
                    .build();
            
            courseService.save(course1);
            
            // Sample enrollments
            studentService.enrollStudentInCourse("STU001", "CS101");
            studentService.recordStudentMarks("STU001", "CS101", 95);
            
            System.out.println("Sample data initialized successfully.");
            
        } catch (Exception e) {
            System.err.println("Error initializing sample data: " + e.getMessage());
        }
    }
    
    // Input helper methods
    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }
    
    // Placeholder methods for other functionality
    private void listAllStudents() { System.out.println("List all students functionality"); }
    private void searchStudents() { System.out.println("Search students functionality"); }
    private void updateStudent() { System.out.println("Update student functionality"); }
    private void deactivateStudent() { System.out.println("Deactivate student functionality"); }
    private void displayStudentProfile() { System.out.println("Display student profile functionality"); }
    private void printStudentTranscript() { System.out.println("Print student transcript functionality"); }
    private void handleCourseManagement() { System.out.println("Course management functionality"); }
    private void handleEnrollmentManagement() { System.out.println("Enrollment management functionality"); }
    private void handleGradeManagement() { System.out.println("Grade management functionality"); }
    private void handleFileOperations() { System.out.println("File operations functionality"); }
    private void handleReports() { System.out.println("Reports functionality"); }
    private void handleBackupOperations() { System.out.println("Backup operations functionality"); }
    private void demonstrateArrayOperations() { System.out.println("Array operations demonstration"); }
    private void demonstrateLoopControls() { System.out.println("Loop controls demonstration"); }
}