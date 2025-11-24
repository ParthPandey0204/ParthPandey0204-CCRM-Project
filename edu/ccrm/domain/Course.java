package edu.ccrm.domain;

import java.time.LocalDate;
import java.util.*;

public class Course {
    private String code;
    private String title;
    private int credits;
    private String instructorId;
    private Semester semester;
    private String department;
    private boolean isActive;
    private LocalDate createdDate;
    private Set<String> prerequisites;
    private int maxEnrollment;
    
    // Private constructor for builder pattern
    private Course(Builder builder) {
        this.code = builder.code;
        this.title = builder.title;
        this.credits = builder.credits;
        this.instructorId = builder.instructorId;
        this.semester = builder.semester;
        this.department = builder.department;
        this.isActive = builder.isActive;
        this.createdDate = LocalDate.now();
        this.prerequisites = new HashSet<>(builder.prerequisites);
        this.maxEnrollment = builder.maxEnrollment;
    }
    
    // Builder pattern implementation
    public static class Builder {
        private String code;
        private String title;
        private int credits = 3; // Default credits
        private String instructorId;
        private Semester semester = Semester.FALL; // Default semester
        private String department;
        private boolean isActive = true;
        private Set<String> prerequisites = new HashSet<>();
        private int maxEnrollment = 60; // Default max enrollment
        
        public Builder setCode(String code) {
            this.code = Objects.requireNonNull(code, "Course code cannot be null");
            return this;
        }
        
        public Builder setTitle(String title) {
            this.title = Objects.requireNonNull(title, "Course title cannot be null");
            return this;
        }
        
        public Builder setCredits(int credits) {
            if (credits <= 0) {
                throw new IllegalArgumentException("Credits must be positive");
            }
            this.credits = credits;
            return this;
        }
        
        public Builder setInstructorId(String instructorId) {
            this.instructorId = instructorId;
            return this;
        }
        
        public Builder setSemester(Semester semester) {
            this.semester = Objects.requireNonNull(semester, "Semester cannot be null");
            return this;
        }
        
        public Builder setDepartment(String department) {
            this.department = Objects.requireNonNull(department, "Department cannot be null");
            return this;
        }
        
        public Builder setActive(boolean active) {
            this.isActive = active;
            return this;
        }
        
        public Builder addPrerequisite(String prerequisite) {
            this.prerequisites.add(prerequisite);
            return this;
        }
        
        public Builder setMaxEnrollment(int maxEnrollment) {
            if (maxEnrollment <= 0) {
                throw new IllegalArgumentException("Max enrollment must be positive");
            }
            this.maxEnrollment = maxEnrollment;
            return this;
        }
        
        public Course build() {
            Objects.requireNonNull(code, "Course code is required");
            Objects.requireNonNull(title, "Course title is required");
            Objects.requireNonNull(department, "Department is required");
            return new Course(this);
        }
    }
    
    // Static factory method
    public static Builder builder() {
        return new Builder();
    }
    
    public void displayCourseInfo() {
        System.out.println("=== Course Information ===");
        System.out.println("Code: " + code);
        System.out.println("Title: " + title);
        System.out.println("Credits: " + credits);
        System.out.println("Department: " + department);
        System.out.println("Semester: " + semester);
        System.out.println("Instructor ID: " + (instructorId != null ? instructorId : "Not Assigned"));
        System.out.println("Max Enrollment: " + maxEnrollment);
        System.out.println("Prerequisites: " + (prerequisites.isEmpty() ? "None" : prerequisites));
        System.out.println("Active: " + isActive);
        System.out.println("Created Date: " + createdDate);
    }
    
    // Getters
    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCredits() { return credits; }
    public String getInstructorId() { return instructorId; }
    public Semester getSemester() { return semester; }
    public String getDepartment() { return department; }
    public boolean isActive() { return isActive; }
    public LocalDate getCreatedDate() { return createdDate; }
    public Set<String> getPrerequisites() { return new HashSet<>(prerequisites); }
    public int getMaxEnrollment() { return maxEnrollment; }
    
    // Setters
    public void setTitle(String title) { 
        this.title = Objects.requireNonNull(title, "Course title cannot be null");
    }
    
    public void setCredits(int credits) {
        if (credits <= 0) {
            throw new IllegalArgumentException("Credits must be positive");
        }
        this.credits = credits;
    }
    
    public void setInstructorId(String instructorId) { 
        this.instructorId = instructorId; 
    }
    
    public void setSemester(Semester semester) { 
        this.semester = Objects.requireNonNull(semester, "Semester cannot be null");
    }
    
    public void setDepartment(String department) { 
        this.department = Objects.requireNonNull(department, "Department cannot be null");
    }
    
    public void setActive(boolean active) { 
        this.isActive = active; 
    }
    
    public void setMaxEnrollment(int maxEnrollment) {
        if (maxEnrollment <= 0) {
            throw new IllegalArgumentException("Max enrollment must be positive");
        }
        this.maxEnrollment = maxEnrollment;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Course course = (Course) obj;
        return Objects.equals(code, course.code);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
    
    @Override
    public String toString() {
        return String.format("Course{code='%s', title='%s', credits=%d, dept='%s', semester=%s}", 
                           code, title, credits, department, semester);
    }
}