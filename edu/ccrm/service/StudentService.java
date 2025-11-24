package edu.ccrm.service;

import edu.ccrm.domain.*;
import edu.ccrm.config.AppConfig;

import java.io.IOException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StudentService implements Persistable<Student>, Searchable<Student> {
    private Map<String, Student> students;
    private Map<String, Enrollment> enrollments;
    private static final int MAX_CREDITS_PER_SEMESTER = AppConfig.getInstance().getMaxCreditsPerSemester();
    
    public StudentService() {
        this.students = new HashMap<>();
        this.enrollments = new HashMap<>();
    }
    
    @Override
    public void save(Student student) throws IOException {
        Objects.requireNonNull(student, "Student cannot be null");
        students.put(student.getId(), student);
        System.out.println("Student saved: " + student.getId());
    }
    
    @Override
    public void saveAll(List<Student> studentList) throws IOException {
        for (Student student : studentList) {
            save(student);
        }
    }
    
    @Override
    public Student findById(String id) {
        return students.get(id);
    }
    
    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }
    
    @Override
    public void deleteById(String id) {
        Student student = students.get(id);
        if (student != null) {
            student.setActive(false);
            System.out.println("Student deactivated: " + id);
        }
    }
    
    @Override
    public boolean exists(String id) {
        return students.containsKey(id);
    }
    
    @Override
    public List<Student> search(Predicate<Student> criteria) {
        return students.values().stream()
                .filter(criteria)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Student> findByName(String name) {
        return search(student -> student.getFullName().toLowerCase()
                .contains(name.toLowerCase()));
    }
    
    @Override
    public List<Student> searchActive() {
        return search(Student::isActive);
    }
    
    public void enrollStudentInCourse(String studentId, String courseCode) 
            throws DuplicateEnrollmentException, MaxCreditLimitExceededException {
        Student student = findById(studentId);
        if (student == null) {
            throw new IllegalArgumentException("Student not found: " + studentId);
        }
        
        // Check for duplicate enrollment
        if (student.getEnrolledCourses().contains(courseCode)) {
            throw new DuplicateEnrollmentException(studentId, courseCode);
        }
        
        // Check credit limit (assuming each course is 3 credits)
        int currentCredits = student.getEnrolledCourses().size() * 3;
        if (currentCredits + 3 > MAX_CREDITS_PER_SEMESTER) {
            throw new MaxCreditLimitExceededException(studentId, currentCredits + 3, MAX_CREDITS_PER_SEMESTER);
        }
        
        // Create enrollment
        String enrollmentId = generateEnrollmentId(studentId, courseCode);
        Enrollment enrollment = new Enrollment(enrollmentId, studentId, courseCode);
        enrollments.put(enrollmentId, enrollment);
        
        // Update student
        student.enrollInCourse(courseCode);
        
        System.out.println("Student " + studentId + " enrolled in course " + courseCode);
    }
    
    public void unenrollStudentFromCourse(String studentId, String courseCode) {
        Student student = findById(studentId);
        if (student != null) {
            student.unenrollFromCourse(courseCode);
            
            // Remove enrollment
            enrollments.entrySet().removeIf(entry -> 
                entry.getValue().getStudentId().equals(studentId) && 
                entry.getValue().getCourseCode().equals(courseCode));
                
            System.out.println("Student " + studentId + " unenrolled from course " + courseCode);
        }
    }
    
    public void recordStudentMarks(String studentId, String courseCode, int marks) {
        Student student = findById(studentId);
        if (student != null && student.getEnrolledCourses().contains(courseCode)) {
            student.recordMarks(courseCode, marks);
            
            // Update enrollment
            enrollments.values().stream()
                .filter(e -> e.getStudentId().equals(studentId) && e.getCourseCode().equals(courseCode))
                .findFirst()
                .ifPresent(enrollment -> enrollment.recordMarks(marks));
                
            System.out.println("Marks recorded for student " + studentId + " in course " + courseCode + ": " + marks);
        }
    }
    
    public List<Student> getTopStudents(int count) {
        return students.values().stream()
                .filter(Student::isActive)
                .sorted((s1, s2) -> Double.compare(
                    s2.getAcademicRecord().calculateGPA(),
                    s1.getAcademicRecord().calculateGPA()))
                .limit(count)
                .collect(Collectors.toList());
    }
    
    public Map<Grade, Long> getGradeDistribution() {
        return enrollments.values().stream()
                .filter(e -> e.getGrade() != null)
                .collect(Collectors.groupingBy(
                    Enrollment::getGrade,
                    Collectors.counting()));
    }
    
    public void printTranscript(String studentId) {
        Student student = findById(studentId);
        if (student == null) {
            System.out.println("Student not found: " + studentId);
            return;
        }
        
        System.out.println("\n=== OFFICIAL TRANSCRIPT ===");
        student.displayProfile();
        System.out.println("\n=== COURSE RECORDS ===");
        
        Map<String, Integer> courseMarks = student.getCourseMarks();
        if (courseMarks.isEmpty()) {
            System.out.println("No courses completed yet.");
        } else {
            courseMarks.forEach((course, marks) -> {
                Grade grade = Grade.fromMarks(marks);
                System.out.printf("Course: %s | Marks: %d | Grade: %s | Grade Points: %.1f%n",
                                course, marks, grade.getLetter(), grade.getGradePoint());
            });
            
            System.out.printf("\nOverall GPA: %.2f%n", student.getAcademicRecord().calculateGPA());
            System.out.printf("Total Credits Earned: %d%n", student.getAcademicRecord().getTotalCreditsEarned());
        }
        System.out.println("=== END OF TRANSCRIPT ===\n");
    }
    
    private String generateEnrollmentId(String studentId, String courseCode) {
        return "ENR_" + studentId + "_" + courseCode + "_" + System.currentTimeMillis();
    }
    
    public List<Enrollment> getEnrollments() {
        return new ArrayList<>(enrollments.values());
    }
    
    public Map<String, Student> getStudentsMap() {
        return new HashMap<>(students);
    }
    
    @Override
    public void backup() throws IOException {
        Persistable.super.backup();
        System.out.println("Student data backed up successfully");
    }
}