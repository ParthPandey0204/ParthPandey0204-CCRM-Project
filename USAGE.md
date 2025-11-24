# CCRM Usage Guide

## Quick Start

### 1. Compile the Application
```bash
# Navigate to the project root directory
cd path/to/ccrm-project

# Compile all Java files
javac -d . edu/ccrm/**/*.java
```

### 2. Run the Application
```bash
# Basic execution
java edu.ccrm.CCRMApplication

# With assertions enabled (recommended)
java -ea edu.ccrm.CCRMApplication

# With increased memory (for large datasets)
java -ea -Xmx512m edu.ccrm.CCRMApplication
```

## Main Menu Navigation

When you start the application, you'll see the main menu:

```
==================================================
               MAIN MENU
==================================================
1. Student Management
2. Course Management
3. Enrollment Management
4. Grade Management
5. File Operations (Import/Export)
6. Reports & Analytics
7. Backup Operations
8. Demonstrate Array Operations
9. Demonstrate Loop Controls
0. Exit
==================================================
```

## Student Management Examples

### Adding a New Student
1. Select option `1` (Student Management)
2. Select option `1` (Add Student)
3. Enter student details:
   ```
   Enter Student ID (format: STU1234): STU009
   Enter Registration Number: 2024009
   Enter Full Name: John Doe
   Enter Email: john.doe@university.edu
   ```

### Searching Students
1. Select option `1` (Student Management)
2. Select option `3` (Search Students)
3. Choose search type:
   - By Name: Enter partial or full name
   - By Status: Enter ACTIVE, INACTIVE, GRADUATED, or SUSPENDED
   - By Minimum GPA: Enter a decimal value (e.g., 8.0)

### Viewing Student Transcript
1. Select option `1` (Student Management)
2. Select option `7` (Print Student Transcript)
3. Enter Student ID (e.g., STU001)

## Course Management Examples

### Adding a New Course
1. Select option `2` (Course Management)
2. Select option `1` (Add Course)
3. Enter course details:
   ```
   Enter Course Code (format: CS101): CS102
   Enter Course Title: Data Structures and Algorithms
   Enter Credits (1-6): 4
   Enter Department: Computer Science
   Available semesters: [SPRING, SUMMER, FALL]
   Enter Semester: FALL
   ```

### Searching Courses
1. Select option `2` (Course Management)
2. Select option `3` (Search Courses)
3. Choose search criteria:
   - By Title: Enter partial course title
   - By Department: Enter department name
   - By Semester: Choose from SPRING, SUMMER, FALL
   - By Credits: Enter credit value

## Enrollment Examples

### Enrolling a Student in a Course
1. Select option `3` (Enrollment Management)
2. Select option `1` (Enroll Student in Course)
3. Enter details:
   ```
   Enter Student ID: STU001
   Enter Course Code: CS102
   ```

### Viewing Student Enrollments
1. Select option `3` (Enrollment Management)
2. Select option `3` (List Student Enrollments)
3. Enter Student ID: STU001

## Grade Management Examples

### Recording Student Marks
1. Select option `4` (Grade Management)
2. Select option `1` (Record Student Marks)
3. Enter details:
   ```
   Enter Student ID: STU001
   Enter Course Code: CS101
   Enter Marks (0-100): 95
   ```

### Viewing Grade Distribution
1. Select option `4` (Grade Management)
2. Select option `2` (View Grade Distribution)

### Listing Top Students
1. Select option `4` (Grade Management)
2. Select option `3` (List Top Students)
3. Enter number of students to display: 5

## File Operations Examples

### Importing Students from CSV
1. Select option `5` (File Operations)
2. Select option `1` (Import Students from CSV)
3. Enter filename: `sample_students.csv`

The CSV format should be:
```csv
ID,RegNo,FullName,Email,Status,RegistrationDate,IsActive,EnrolledCourses
STU004,2024004,"David Wilson",david@university.edu,ACTIVE,2024-01-15,true,"CS101;MATH201"
```

### Importing Courses from CSV
1. Select option `5` (File Operations)
2. Select option `2` (Import Courses from CSV)
3. Enter filename: `sample_courses.csv`

The CSV format should be:
```csv
Code,Title,Credits,InstructorId,Semester,Department,IsActive,CreatedDate,MaxEnrollment
HIST101,"World History",3,INST001,FALL,History,true,2024-01-01,50
```

### Exporting Data
1. Select option `5` (File Operations)
2. Choose export option:
   - Option `3`: Export Students to CSV
   - Option `4`: Export Courses to CSV
   - Option `5`: Export Enrollments to CSV

Files are exported to the `data/` directory with names like:
- `students_export.csv`
- `courses_export.csv`
- `enrollments_export.csv`

## Backup Operations Examples

### Creating a Backup
1. Select option `7` (Backup Operations)
2. Select option `1` (Create Backup)

This creates a timestamped backup folder in `backups/` directory.

### Viewing Backup Information
1. Select option `7` (Backup Operations)
2. Select option `2` (View Backup Information)

This shows:
- Total backup size
- Number of backups
- Individual backup folder sizes

### Listing Files Recursively
1. Select option `7` (Backup Operations)
2. Select option `3` (List Files Recursively)
3. Enter maximum depth: 3

## Reports and Analytics Examples

### Student Statistics
1. Select option `6` (Reports & Analytics)
2. Select option `1` (Student Statistics)

Shows:
- Total students
- Active students
- Average GPA
- Status distribution

### GPA Distribution Report
1. Select option `6` (Reports & Analytics)
2. Select option `3` (GPA Distribution Report)

Shows students grouped by GPA ranges:
- Excellent (9.0-10.0)
- Very Good (8.0-8.9)
- Good (7.0-7.9)
- Average (6.0-6.9)
- Below Average (<6.0)

### Department-wise Course Count
1. Select option `6` (Reports & Analytics)
2. Select option `4` (Department-wise Course Count)

## Sample Data Files

The application comes with sample data files in the `test-data/` directory:

### sample_students.csv
```csv
ID,RegNo,FullName,Email,Status,RegistrationDate,IsActive,EnrolledCourses
STU004,2024004,"David Wilson",david@university.edu,ACTIVE,2024-01-15,true,"CS101;MATH201"
STU005,2024005,"Emily Brown",emily@university.edu,ACTIVE,2024-01-16,true,"ENG101;HIST101"
STU006,2024006,"Frank Miller",frank@university.edu,ACTIVE,2024-01-17,true,"CS101;ENG101"
STU007,2024007,"Grace Taylor",grace@university.edu,INACTIVE,2024-01-18,false,"MATH201"
STU008,2024008,"Henry Anderson",henry@university.edu,ACTIVE,2024-01-19,true,"HIST101;PHIL101"
```

### sample_courses.csv
```csv
Code,Title,Credits,InstructorId,Semester,Department,IsActive,CreatedDate,MaxEnrollment
HIST101,"World History",3,INST001,FALL,History,true,2024-01-01,50
PHIL101,"Introduction to Philosophy",3,INST002,SPRING,Philosophy,true,2024-01-01,40
BIO101,"General Biology",4,INST003,FALL,Biology,true,2024-01-01,60
CHEM101,"General Chemistry",4,INST004,SPRING,Chemistry,true,2024-01-01,55
PHYS101,"Physics I",4,INST005,FALL,Physics,true,2024-01-01,45
```

## Common Workflows

### Complete Student Lifecycle
1. **Add Student**: Use Student Management → Add Student
2. **Enroll in Courses**: Use Enrollment Management → Enroll Student
3. **Record Grades**: Use Grade Management → Record Student Marks
4. **View Transcript**: Use Student Management → Print Student Transcript
5. **Export Data**: Use File Operations → Export Students

### Course Setup Workflow
1. **Add Course**: Use Course Management → Add Course
2. **Assign Instructor**: Use Course Management → Assign Instructor
3. **View Statistics**: Use Course Management → Course Statistics

### Semester End Workflow
1. **Record All Grades**: Complete all grade entries
2. **Generate Reports**: Use Reports → Student Statistics
3. **Create Backup**: Use Backup Operations → Create Backup
4. **Export Data**: Export all data for archival

## Input Validation Rules

### Student ID Format
- Must start with "STU" followed by 4-6 digits
- Examples: STU001, STU12345, STU123456

### Course Code Format
- Must be 2-4 letters followed by 3-4 digits
- Examples: CS101, MATH2001, ENG101, HIST1234

### Email Format
- Must be valid email format with @ and domain
- Examples: student@university.edu, user@domain.com

### Marks Range
- Must be between 0 and 100 (inclusive)
- Used for calculating letter grades and GPA

### Credits Range
- Must be between 1 and 6 (inclusive)
- Represents course credit hours

## Error Messages and Troubleshooting

### Common Error Messages

#### "Student ID already exists!"
- **Cause**: Trying to add a student with an existing ID
- **Solution**: Use a different student ID or update the existing student

#### "Course not found: [CODE]"
- **Cause**: Referencing a non-existent course code
- **Solution**: Check course code spelling or add the course first

#### "Invalid email format"
- **Cause**: Email doesn't match required format
- **Solution**: Enter email in format: user@domain.extension

#### "Credit limit exceeded"
- **Cause**: Student trying to enroll in too many credits
- **Solution**: Check current enrollments or increase credit limit in config

#### "File not found: [filename]"
- **Cause**: Trying to import from non-existent file
- **Solution**: Check filename and ensure file exists in data/ directory

### Performance Tips

1. **Large Datasets**: Use `-Xmx512m` to increase memory
2. **Frequent Backups**: Clean old backup folders periodically
3. **Import Operations**: Use smaller CSV files for better performance
4. **Search Operations**: Use specific criteria to reduce result sets

## Advanced Features

### Assertions
Run with `-ea` flag to enable assertion checking:
```bash
java -ea edu.ccrm.CCRMApplication
```

Assertions validate:
- Non-null parameters
- Valid ID formats
- Credit limits
- Grade ranges

### Debug Mode
For troubleshooting, use verbose output:
```bash
java -verbose:class edu.ccrm.CCRMApplication
```

### Custom Configuration
Modify `AppConfig.java` to change:
- Maximum credits per semester
- Default directories
- Application settings

## Integration Examples

### Batch Operations
Create scripts for bulk operations:

#### batch_import.sh
```bash
#!/bin/bash
java edu.ccrm.CCRMApplication << EOF
5
1
sample_students.csv
5
2
sample_courses.csv
0
EOF
```

#### daily_backup.sh
```bash
#!/bin/bash
java edu.ccrm.CCRMApplication << EOF
7
1
0
EOF
```

### Data Migration
1. Export data from current system
2. Format as CSV files
3. Import using File Operations menu
4. Verify data integrity with reports

## Best Practices

1. **Regular Backups**: Create backups before major operations
2. **Data Validation**: Always validate imported data
3. **Consistent Naming**: Use consistent ID and code formats
4. **Error Handling**: Check for error messages and resolve issues
5. **Testing**: Use sample data to test new features
6. **Documentation**: Keep track of custom configurations

## Getting Help

If you encounter issues:
1. Check error messages for specific guidance
2. Verify input formats match requirements
3. Ensure all required files exist
4. Review the README.md for technical details
5. Use assertion mode for detailed error checking
