package edu.ccrm;

import edu.ccrm.cli.CLI;
import edu.ccrm.config.AppConfig;

/**
 * Campus Course & Records Manager (CCRM)
 * Main Application Class
 * 
 * This application demonstrates comprehensive Java SE features including:
 * - Object-Oriented Programming (Encapsulation, Inheritance, Abstraction, Polymorphism)
 * - Design Patterns (Singleton, Builder)
 * - File I/O with NIO.2
 * - Stream API and Lambda Expressions
 * - Exception Handling
 * - Collections Framework
 * - Date/Time API
 * - Enums with constructors
 * - Interfaces and Abstract Classes
 * - Nested Classes (Static and Inner)
 * - Functional Interfaces and Lambda Expressions
 * - Anonymous Inner Classes
 * - Recursion
 * - Multi-catch and try-with-resources
 * - Assertions
 * 
 * @author CCRM Development Team
 * @version 1.0.0
 */
public class CCRMApplication {
    
    /**
     * Main method - Entry point of the application
     * 
     * @param args Command line arguments (not used in this application)
     */
    public static void main(String[] args) {
        // Enable assertions at runtime
        // Run with: java -ea edu.ccrm.CCRMApplication
        assert validateJavaVersion() : "Java version check failed";
        
        try {
            // Initialize application configuration (Singleton pattern)
            AppConfig config = AppConfig.getInstance();
            
            // Validate application state using assertions
            assert config != null : "AppConfig initialization failed";
            assert config.getApplicationName() != null : "Application name not set";
            
            System.out.println("Starting " + config.getApplicationName() + "...");
            System.out.println("Java Version: " + System.getProperty("java.version"));
            System.out.println("Operating System: " + System.getProperty("os.name"));
            System.out.println("User Directory: " + System.getProperty("user.dir"));
            
            // Create and start the CLI interface
            CLI cli = new CLI();
            cli.start();
            
        } catch (Exception e) {
            System.err.println("Fatal error occurred during application startup:");
            System.err.println("Error: " + e.getMessage());
            
            // Print stack trace for debugging
            e.printStackTrace();
            
            System.exit(1);
        } finally {
            System.out.println("Application terminated.");
        }
    }
    
    /**
     * Validates the Java version to ensure compatibility
     * This method demonstrates assertions usage
     * 
     * @return true if Java version is compatible, false otherwise
     */
    private static boolean validateJavaVersion() {
        String javaVersion = System.getProperty("java.version");
        
        // Extract major version number
        int majorVersion;
        if (javaVersion.startsWith("1.")) {
            // Java 8 and earlier format (1.8.0_xxx)
            majorVersion = Integer.parseInt(javaVersion.substring(2, 3));
        } else {
            // Java 9+ format (11.0.1, 17.0.2, etc.)
            int dotIndex = javaVersion.indexOf('.');
            if (dotIndex > 0) {
                majorVersion = Integer.parseInt(javaVersion.substring(0, dotIndex));
            } else {
                majorVersion = Integer.parseInt(javaVersion);
            }
        }
        
        // Require Java 8 or higher
        boolean isCompatible = majorVersion >= 8;
        
        if (!isCompatible) {
            System.err.println("This application requires Java 8 or higher.");
            System.err.println("Current Java version: " + javaVersion);
        }
        
        return isCompatible;
    }
    
    /**
     * Static block - executed when class is first loaded
     * Demonstrates static initialization
     */
    static {
        System.out.println("CCRM Application class loaded");
        
        // Set system properties for better console output
        System.setProperty("file.encoding", "UTF-8");
        
        // Add shutdown hook for graceful cleanup
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\nShutdown hook executed - cleaning up resources...");
        }));
    }
    
    /**
     * Demonstrates various Java language features and concepts
     * This method is not called in normal execution but shows syntax examples
     */
    @SuppressWarnings("unused")
    private static void demonstrateJavaFeatures() {
        // Primitive variables demonstration
        byte byteVar = 127;
        short shortVar = 32767;
        int intVar = 2147483647;
        long longVar = 9223372036854775807L;
        float floatVar = 3.14f;
        double doubleVar = 3.14159265359;
        char charVar = 'A';
        boolean booleanVar = true;
        
        // Arithmetic operators with precedence
        int result = 10 + 5 * 2; // Result: 20 (multiplication before addition)
        int result2 = (10 + 5) * 2; // Result: 30 (parentheses override precedence)
        
        // Relational operators
        boolean isEqual = (10 == 10);
        boolean isNotEqual = (10 != 5);
        boolean isGreater = (10 > 5);
        boolean isLessOrEqual = (5 <= 10);
        
        // Logical operators
        boolean andResult = (true && false); // false
        boolean orResult = (true || false);  // true
        boolean notResult = !true;           // false
        
        // Bitwise operators
        int bitwiseAnd = 5 & 3;    // 1 (0101 & 0011 = 0001)
        int bitwiseOr = 5 | 3;     // 7 (0101 | 0011 = 0111)
        int bitwiseXor = 5 ^ 3;    // 6 (0101 ^ 0011 = 0110)
        int bitwiseNot = ~5;       // -6 (complement of 0101)
        int leftShift = 5 << 1;    // 10 (shift left by 1 position)
        int rightShift = 5 >> 1;   // 2 (shift right by 1 position)
        
        // Ternary operator
        String grade = (85 >= 80) ? "A" : "B";
        
        // String operations
        String str1 = "Hello";
        String str2 = "World";
        String combined = str1 + " " + str2;
        String substring = combined.substring(0, 5);
        String[] parts = combined.split(" ");
        boolean contains = combined.contains("Hello");
        int comparison = str1.compareTo(str2);
        
        // Array operations
        int[] numbers = {5, 2, 8, 1, 9};
        java.util.Arrays.sort(numbers);
        int index = java.util.Arrays.binarySearch(numbers, 5);
        
        // Decision structures
        if (result > 15) {
            System.out.println("Result is greater than 15");
        } else if (result == 15) {
            System.out.println("Result equals 15");
        } else {
            System.out.println("Result is less than 15");
        }
        
        // Switch statement
        switch (grade) {
            case "A":
                System.out.println("Excellent");
                break;
            case "B":
                System.out.println("Good");
                break;
            default:
                System.out.println("Try harder");
        }
        
        // Loops
        for (int i = 0; i < 5; i++) {
            if (i == 2) continue;
            if (i == 4) break;
            System.out.println("For loop: " + i);
        }
        
        int count = 0;
        while (count < 3) {
            System.out.println("While loop: " + count);
            count++;
        }
        
        do {
            System.out.println("Do-while loop: " + count);
            count++;
        } while (count < 5);
        
        // Enhanced for loop
        for (int number : numbers) {
            System.out.println("Enhanced for: " + number);
        }
        
        // Exception handling
        try {
            int division = 10 / 0;
        } catch (ArithmeticException | NumberFormatException e) {
            System.out.println("Multiple exception types caught: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("General exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }
        
        // Lambda expressions
        java.util.List<Integer> numbers2 = java.util.Arrays.asList(1, 2, 3, 4, 5);
        numbers2.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 2)
                .forEach(System.out::println);
        
        // Method references
        numbers2.stream()
                .map(String::valueOf)
                .forEach(System.out::println);
    }
}