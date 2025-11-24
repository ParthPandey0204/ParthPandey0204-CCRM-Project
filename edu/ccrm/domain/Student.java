package edu.ccrm.domain;

import java.time.LocalDate;
import java.util.*;

public class Student extends Person {
    private String regNo;
    private Set<String> enrolledCourses;
    private Map<String, Integer> courseMarks;
    private StudentStatus status;
    
    // Inner class for student-specific operations
    public class AcademicRecord {
        public double calculateGPA() {
            if (courseMarks.isEmpty()) return 0.0;
            
            double totalGradePoints = 0.0;
            int totalCourses = 0;
            
            for (Integer marks : courseMarks.values()) {
                totalGradePoints += Grade.fromMarks(marks).getGradePoint();
                totalCourses++;
            }
            
            return totalCourses > 0 ? totalGradePoints / totalCourses : 0.0;
        }
        
        public List<String> getCoursesWithGrade(Grade grade) {
            List<String> courses = new ArrayList<>();
            courseMarks.forEach((course, marks) -> {
                if (Grade.fromMarks(marks) == grade) {
                    courses.add(course);
                }
            });
            return courses;
        }
        
        public int getTotalCreditsEarned() {
            // Assuming each course is 3 credits for simplicity
            return (int) courseMarks.entrySet().stream()
                    .filter(entry -> Grade.fromMarks(entry.getValue()) != Grade.F)
                    .count() * 3;
        }
    }
    
    public enum StudentStatus {
        ACTIVE, INACTIVE, GRADUATED, SUSPENDED
    }
    
    public Student(String id, String regNo, String fullName, String email) {
        super(id, fullName, email);
        this.regNo = Objects.requireNonNull(regNo, "Registration number cannot be null");
        this.enrolledCourses = new HashSet<>();
        this.courseMarks = new HashMap<>();
        this.status = StudentStatus.ACTIVE;
    }
    
    // Builder pattern implementation
    public static class Builder {
        private String id;
        private String regNo;
        private String fullName;
        private String email;
        private StudentStatus status = StudentStatus.ACTIVE;
        
        public Builder setId(String id) {
            this.id = id;
            return this;
        }
        
        public Builder setRegNo(String regNo) {
            this.regNo = regNo;
            return this;
        }
        
        public Builder setFullName(String fullName) {
            this.fullName = fullName;
            return this;
        }
        
        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }
        
        public Builder setStatus(StudentStatus status) {
            this.status = status;
            return this;
        }
        
        public Student build() {
            Student student = new Student(id, regNo, fullName, email);
            student.status = this.status;
            return student;
        }
    }
    
    @Override
    public String getRole() {
        return "Student";
    }
    
    @Override
    public void displayProfile() {
        System.out.println("=== Student Profile ===");
        System.out.println("ID: " + id);
        System.out.println("Registration No: " + regNo);
        System.out.println("Name: " + fullName);
        System.out.println("Email: " + email);
        System.out.println("Status: " + status);
        System.out.println("Registration Date: " + registrationDate);
        System.out.println("Enrolled Courses: " + enrolledCourses.size());
        System.out.println("GPA: " + String.format("%.2f", new AcademicRecord().calculateGPA()));
        System.out.println("Active: " + isActive);
    }
    
    public void enrollInCourse(String courseCode) {
        enrolledCourses.add(courseCode);
    }
    
    public void unenrollFromCourse(String courseCode) {
        enrolledCourses.remove(courseCode);
        courseMarks.remove(courseCode);
    }
    
    public void recordMarks(String courseCode, int marks) {
        if (enrolledCourses.contains(courseCode)) {
            courseMarks.put(courseCode, marks);
        }
    }
    
    // Getters and setters
    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { 
        this.regNo = Objects.requireNonNull(regNo, "Registration number cannot be null");
    }
    
    public Set<String> getEnrolledCourses() { return new HashSet<>(enrolledCourses); }
    public Map<String, Integer> getCourseMarks() { return new HashMap<>(courseMarks); }
    public StudentStatus getStatus() { return status; }
    public void setStatus(StudentStatus status) { this.status = status; }
    
    public AcademicRecord getAcademicRecord() {
        return new AcademicRecord();
    }
    
    @Override
    public String toString() {
        return String.format("Student{id='%s', regNo='%s', name='%s', courses=%d, gpa=%.2f}", 
                           id, regNo, fullName, enrolledCourses.size(), 
                           new AcademicRecord().calculateGPA());
    }
}