package edu.ccrm.domain;

import java.time.LocalDate;
import java.util.*;

public class Instructor extends Person {
    private String department;
    private String designation;
    private Set<String> assignedCourses;
    private LocalDate joinDate;
    
    public Instructor(String id, String fullName, String email, String department) {
        super(id, fullName, email);
        this.department = Objects.requireNonNull(department, "Department cannot be null");
        this.assignedCourses = new HashSet<>();
        this.joinDate = LocalDate.now();
        this.designation = "Assistant Professor"; // Default designation
    }
    
    @Override
    public String getRole() {
        return "Instructor";
    }
    
    @Override
    public void displayProfile() {
        System.out.println("=== Instructor Profile ===");
        System.out.println("ID: " + id);
        System.out.println("Name: " + fullName);
        System.out.println("Email: " + email);
        System.out.println("Department: " + department);
        System.out.println("Designation: " + designation);
        System.out.println("Join Date: " + joinDate);
        System.out.println("Assigned Courses: " + assignedCourses.size());
        System.out.println("Active: " + isActive);
    }
    
    public void assignCourse(String courseCode) {
        assignedCourses.add(courseCode);
    }
    
    public void unassignCourse(String courseCode) {
        assignedCourses.remove(courseCode);
    }
    
    // Getters and setters
    public String getDepartment() { return department; }
    public void setDepartment(String department) { 
        this.department = Objects.requireNonNull(department, "Department cannot be null");
    }
    
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
    
    public Set<String> getAssignedCourses() { return new HashSet<>(assignedCourses); }
    
    public LocalDate getJoinDate() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }
    
    @Override
    public String toString() {
        return String.format("Instructor{id='%s', name='%s', dept='%s', courses=%d}", 
                           id, fullName, department, assignedCourses.size());
    }
}