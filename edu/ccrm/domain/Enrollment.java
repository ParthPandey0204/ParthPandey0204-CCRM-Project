package edu.ccrm.domain;

import java.time.LocalDate;
import java.util.Objects;

public class Enrollment {
    private String enrollmentId;
    private String studentId;
    private String courseCode;
    private LocalDate enrollmentDate;
    private LocalDate completionDate;
    private Integer marks;
    private Grade grade;
    private EnrollmentStatus status;
    
    public enum EnrollmentStatus {
        ENROLLED, COMPLETED, DROPPED, IN_PROGRESS
    }
    
    public Enrollment(String enrollmentId, String studentId, String courseCode) {
        this.enrollmentId = Objects.requireNonNull(enrollmentId, "Enrollment ID cannot be null");
        this.studentId = Objects.requireNonNull(studentId, "Student ID cannot be null");
        this.courseCode = Objects.requireNonNull(courseCode, "Course code cannot be null");
        this.enrollmentDate = LocalDate.now();
        this.status = EnrollmentStatus.ENROLLED;
    }
    
    public void recordMarks(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }
        this.marks = marks;
        this.grade = Grade.fromMarks(marks);
        this.status = EnrollmentStatus.COMPLETED;
        this.completionDate = LocalDate.now();
    }
    
    public void dropEnrollment() {
        this.status = EnrollmentStatus.DROPPED;
        this.completionDate = LocalDate.now();
    }
    
    public boolean isPassed() {
        return grade != null && grade != Grade.F;
    }
    
    public void displayEnrollmentInfo() {
        System.out.println("=== Enrollment Information ===");
        System.out.println("Enrollment ID: " + enrollmentId);
        System.out.println("Student ID: " + studentId);
        System.out.println("Course Code: " + courseCode);
        System.out.println("Enrollment Date: " + enrollmentDate);
        System.out.println("Status: " + status);
        if (marks != null) {
            System.out.println("Marks: " + marks);
            System.out.println("Grade: " + grade);
        }
        if (completionDate != null) {
            System.out.println("Completion Date: " + completionDate);
        }
    }
    
    // Getters
    public String getEnrollmentId() { return enrollmentId; }
    public String getStudentId() { return studentId; }
    public String getCourseCode() { return courseCode; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public LocalDate getCompletionDate() { return completionDate; }
    public Integer getMarks() { return marks; }
    public Grade getGrade() { return grade; }
    public EnrollmentStatus getStatus() { return status; }
    
    // Setters
    public void setStatus(EnrollmentStatus status) {
        this.status = Objects.requireNonNull(status, "Status cannot be null");
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Enrollment that = (Enrollment) obj;
        return Objects.equals(enrollmentId, that.enrollmentId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(enrollmentId);
    }
    
    @Override
    public String toString() {
        return String.format("Enrollment{id='%s', student='%s', course='%s', status=%s, grade=%s}", 
                           enrollmentId, studentId, courseCode, status, 
                           grade != null ? grade.getLetter() : "N/A");
    }
}