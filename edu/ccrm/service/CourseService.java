package edu.ccrm.service;

import edu.ccrm.domain.*;

import java.io.IOException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class CourseService implements Persistable<Course>, Searchable<Course> {
    private Map<String, Course> courses;
    
    public CourseService() {
        this.courses = new HashMap<>();
    }
    
    @Override
    public void save(Course course) throws IOException {
        Objects.requireNonNull(course, "Course cannot be null");
        courses.put(course.getCode(), course);
        System.out.println("Course saved: " + course.getCode());
    }
    
    @Override
    public void saveAll(List<Course> courseList) throws IOException {
        for (Course course : courseList) {
            save(course);
        }
    }
    
    @Override
    public Course findById(String code) {
        return courses.get(code);
    }
    
    @Override
    public List<Course> findAll() {
        return new ArrayList<>(courses.values());
    }
    
    @Override
    public void deleteById(String code) {
        Course course = courses.get(code);
        if (course != null) {
            course.setActive(false);
            System.out.println("Course deactivated: " + code);
        }
    }
    
    @Override
    public boolean exists(String code) {
        return courses.containsKey(code);
    }
    
    @Override
    public List<Course> search(Predicate<Course> criteria) {
        return courses.values().stream()
                .filter(criteria)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Course> findByName(String name) {
        return search(course -> course.getTitle().toLowerCase()
                .contains(name.toLowerCase()));
    }
    
    @Override
    public List<Course> searchActive() {
        return search(Course::isActive);
    }
    
    public List<Course> findByInstructor(String instructorId) {
        return search(course -> Objects.equals(course.getInstructorId(), instructorId));
    }
    
    public List<Course> findByDepartment(String department) {
        return search(course -> course.getDepartment().equalsIgnoreCase(department));
    }
    
    public List<Course> findBySemester(Semester semester) {
        return search(course -> course.getSemester() == semester);
    }
    
    public List<Course> findByCredits(int credits) {
        return search(course -> course.getCredits() == credits);
    }
    
    public void assignInstructor(String courseCode, String instructorId) {
        Course course = findById(courseCode);
        if (course != null) {
            course.setInstructorId(instructorId);
            System.out.println("Instructor " + instructorId + " assigned to course " + courseCode);
        } else {
            System.out.println("Course not found: " + courseCode);
        }
    }
    
    public void unassignInstructor(String courseCode) {
        Course course = findById(courseCode);
        if (course != null) {
            course.setInstructorId(null);
            System.out.println("Instructor unassigned from course " + courseCode);
        }
    }
    
    public Map<String, Long> getCoursesByDepartment() {
        return courses.values().stream()
                .filter(Course::isActive)
                .collect(Collectors.groupingBy(
                    Course::getDepartment,
                    Collectors.counting()));
    }
    
    public Map<Semester, Long> getCoursesBySemester() {
        return courses.values().stream()
                .filter(Course::isActive)
                .collect(Collectors.groupingBy(
                    Course::getSemester,
                    Collectors.counting()));
    }
    
    public List<Course> getCoursesWithoutInstructor() {
        return search(course -> course.getInstructorId() == null || course.getInstructorId().isEmpty());
    }
    
    public double getAverageCredits() {
        return courses.values().stream()
                .filter(Course::isActive)
                .mapToInt(Course::getCredits)
                .average()
                .orElse(0.0);
    }
    
    public void displayCourseStatistics() {
        System.out.println("\n=== COURSE STATISTICS ===");
        System.out.println("Total Courses: " + courses.size());
        System.out.println("Active Courses: " + searchActive().size());
        System.out.println("Average Credits: " + String.format("%.2f", getAverageCredits()));
        System.out.println("Courses without Instructor: " + getCoursesWithoutInstructor().size());
        
        System.out.println("\nCourses by Department:");
        getCoursesByDepartment().forEach((dept, count) -> 
            System.out.println("  " + dept + ": " + count));
            
        System.out.println("\nCourses by Semester:");
        getCoursesBySemester().forEach((semester, count) -> 
            System.out.println("  " + semester + ": " + count));
        System.out.println("========================\n");
    }
    
    public Map<String, Course> getCoursesMap() {
        return new HashMap<>(courses);
    }
    
    @Override
    public void backup() throws IOException {
        Persistable.super.backup();
        System.out.println("Course data backed up successfully");
    }
}