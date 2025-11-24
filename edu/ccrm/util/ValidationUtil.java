package edu.ccrm.util;

import java.util.regex.Pattern;

public class ValidationUtil {
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@([A-Za-z0-9.-]+\\.[A-Za-z]{2,})$");
    
    private static final Pattern STUDENT_ID_PATTERN = 
        Pattern.compile("^STU[0-9]{4,6}$");
        
    private static final Pattern COURSE_CODE_PATTERN = 
        Pattern.compile("^[A-Z]{2,4}[0-9]{3,4}$");
    
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }
    
    public static boolean isValidStudentId(String studentId) {
        return studentId != null && STUDENT_ID_PATTERN.matcher(studentId).matches();
    }
    
    public static boolean isValidCourseCode(String courseCode) {
        return courseCode != null && COURSE_CODE_PATTERN.matcher(courseCode).matches();
    }
    
    public static boolean isValidMarks(int marks) {
        return marks >= 0 && marks <= 100;
    }
    
    public static boolean isValidCredits(int credits) {
        return credits > 0 && credits <= 6;
    }
    
    public static boolean isNotNullOrEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }
    
    public static String validateAndFormat(String input, String fieldName) {
        if (!isNotNullOrEmpty(input)) {
            throw new IllegalArgumentException(fieldName + " cannot be null or empty");
        }
        return input.trim();
    }
    
    public static void validateEmail(String email) {
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format: " + email);
        }
    }
    
    public static void validateStudentId(String studentId) {
        if (!isValidStudentId(studentId)) {
            throw new IllegalArgumentException("Invalid student ID format: " + studentId + 
                " (Expected: STU followed by 4-6 digits)");
        }
    }
    
    public static void validateCourseCode(String courseCode) {
        if (!isValidCourseCode(courseCode)) {
            throw new IllegalArgumentException("Invalid course code format: " + courseCode + 
                " (Expected: 2-4 letters followed by 3-4 digits)");
        }
    }
    
    public static void validateMarks(int marks) {
        if (!isValidMarks(marks)) {
            throw new IllegalArgumentException("Marks must be between 0 and 100, got: " + marks);
        }
    }
}