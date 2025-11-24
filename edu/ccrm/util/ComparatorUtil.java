package edu.ccrm.util;

import edu.ccrm.domain.*;

import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class ComparatorUtil {
    
    // Lambda-based comparators for Student
    public static final Comparator<Student> BY_NAME = 
        (s1, s2) -> s1.getFullName().compareToIgnoreCase(s2.getFullName());
    
    public static final Comparator<Student> BY_REG_NO = 
        Comparator.comparing(Student::getRegNo);
    
    public static final Comparator<Student> BY_GPA = 
        (s1, s2) -> Double.compare(
            s2.getAcademicRecord().calculateGPA(), 
            s1.getAcademicRecord().calculateGPA()); // Descending order
    
    public static final Comparator<Student> BY_REGISTRATION_DATE = 
        Comparator.comparing(Student::getRegistrationDate).reversed();
    
    // Lambda-based comparators for Course
    public static final Comparator<Course> BY_COURSE_CODE = 
        Comparator.comparing(Course::getCode);
    
    public static final Comparator<Course> BY_COURSE_TITLE = 
        (c1, c2) -> c1.getTitle().compareToIgnoreCase(c2.getTitle());
    
    public static final Comparator<Course> BY_CREDITS = 
        Comparator.comparing(Course::getCredits).reversed(); // Descending
    
    public static final Comparator<Course> BY_DEPARTMENT = 
        Comparator.comparing(Course::getDepartment);
    
    public static final Comparator<Course> BY_SEMESTER = 
        Comparator.comparing((Course c) -> c.getSemester().getOrder());
    
    // Predicates for filtering
    public static final Predicate<Student> ACTIVE_STUDENTS = Student::isActive;
    
    public static final Predicate<Student> HIGH_GPA_STUDENTS = 
        student -> student.getAcademicRecord().calculateGPA() >= 8.0;
    
    public static final Predicate<Course> ACTIVE_COURSES = Course::isActive;
    
    public static final Predicate<Course> HIGH_CREDIT_COURSES = 
        course -> course.getCredits() >= 4;
    
    // Function examples
    public static final Function<Student, String> STUDENT_SUMMARY = 
        student -> String.format("%s (%s) - GPA: %.2f", 
            student.getFullName(), 
            student.getRegNo(), 
            student.getAcademicRecord().calculateGPA());
    
    public static final Function<Course, String> COURSE_SUMMARY = 
        course -> String.format("%s: %s (%d credits)", 
            course.getCode(), 
            course.getTitle(), 
            course.getCredits());
    
    // Utility methods for filtering with predicates
    public static Predicate<Student> studentsByStatus(Student.StudentStatus status) {
        return student -> student.getStatus() == status;
    }
    
    public static Predicate<Course> coursesByDepartment(String department) {
        return course -> course.getDepartment().equalsIgnoreCase(department);
    }
    
    public static Predicate<Course> coursesBySemester(Semester semester) {
        return course -> course.getSemester() == semester;
    }
    
    public static Predicate<Student> studentsWithMinGPA(double minGPA) {
        return student -> student.getAcademicRecord().calculateGPA() >= minGPA;
    }
    
    // Anonymous inner class example for custom comparator
    public static Comparator<Student> createCustomStudentComparator() {
        return new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                // First compare by GPA (descending), then by name (ascending)
                int gpaComparison = Double.compare(
                    s2.getAcademicRecord().calculateGPA(),
                    s1.getAcademicRecord().calculateGPA()
                );
                
                if (gpaComparison == 0) {
                    return s1.getFullName().compareToIgnoreCase(s2.getFullName());
                }
                return gpaComparison;
            }
        };
    }
    
    // Chained comparator example
    public static Comparator<Course> getCourseComparatorByDeptAndCredits() {
        return BY_DEPARTMENT.thenComparing(BY_CREDITS);
    }
    
    public static Comparator<Student> getStudentComparatorByGPAAndName() {
        return BY_GPA.thenComparing(BY_NAME);
    }
}