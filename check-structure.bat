@echo off
echo Checking CCRM Project Structure...
echo.

set "error_found=0"

echo === Checking Directories ===
if exist "edu\ccrm\domain" (
    echo [OK] edu\ccrm\domain\
) else (
    echo [MISSING] edu\ccrm\domain\
    set "error_found=1"
)

if exist "edu\ccrm\service" (
    echo [OK] edu\ccrm\service\
) else (
    echo [MISSING] edu\ccrm\service\
    set "error_found=1"
)

if exist "edu\ccrm\io" (
    echo [OK] edu\ccrm\io\
) else (
    echo [MISSING] edu\ccrm\io\
    set "error_found=1"
)

if exist "edu\ccrm\util" (
    echo [OK] edu\ccrm\util\
) else (
    echo [MISSING] edu\ccrm\util\
    set "error_found=1"
)

if exist "edu\ccrm\config" (
    echo [OK] edu\ccrm\config\
) else (
    echo [MISSING] edu\ccrm\config\
    set "error_found=1"
)

if exist "edu\ccrm\cli" (
    echo [OK] edu\ccrm\cli\
) else (
    echo [MISSING] edu\ccrm\cli\
    set "error_found=1"
)

echo.
echo === Checking Java Files ===

REM Domain files
if exist "edu\ccrm\domain\Semester.java" (echo [OK] Semester.java) else (echo [MISSING] Semester.java & set "error_found=1")
if exist "edu\ccrm\domain\Grade.java" (echo [OK] Grade.java) else (echo [MISSING] Grade.java & set "error_found=1")
if exist "edu\ccrm\domain\Person.java" (echo [OK] Person.java) else (echo [MISSING] Person.java & set "error_found=1")
if exist "edu\ccrm\domain\Student.java" (echo [OK] Student.java) else (echo [MISSING] Student.java & set "error_found=1")
if exist "edu\ccrm\domain\Instructor.java" (echo [OK] Instructor.java) else (echo [MISSING] Instructor.java & set "error_found=1")
if exist "edu\ccrm\domain\Course.java" (echo [OK] Course.java) else (echo [MISSING] Course.java & set "error_found=1")
if exist "edu\ccrm\domain\Enrollment.java" (echo [OK] Enrollment.java) else (echo [MISSING] Enrollment.java & set "error_found=1")
if exist "edu\ccrm\domain\DuplicateEnrollmentException.java" (echo [OK] DuplicateEnrollmentException.java) else (echo [MISSING] DuplicateEnrollmentException.java & set "error_found=1")
if exist "edu\ccrm\domain\MaxCreditLimitExceededException.java" (echo [OK] MaxCreditLimitExceededException.java) else (echo [MISSING] MaxCreditLimitExceededException.java & set "error_found=1")

REM Service files
if exist "edu\ccrm\service\Persistable.java" (echo [OK] Persistable.java) else (echo [MISSING] Persistable.java & set "error_found=1")
if exist "edu\ccrm\service\Searchable.java" (echo [OK] Searchable.java) else (echo [MISSING] Searchable.java & set "error_found=1")
if exist "edu\ccrm\service\StudentService.java" (echo [OK] StudentService.java) else (echo [MISSING] StudentService.java & set "error_found=1")
if exist "edu\ccrm\service\CourseService.java" (echo [OK] CourseService.java) else (echo [MISSING] CourseService.java & set "error_found=1")

REM Other packages
if exist "edu\ccrm\config\AppConfig.java" (echo [OK] AppConfig.java) else (echo [MISSING] AppConfig.java & set "error_found=1")
if exist "edu\ccrm\util\ValidationUtil.java" (echo [OK] ValidationUtil.java) else (echo [MISSING] ValidationUtil.java & set "error_found=1")
if exist "edu\ccrm\util\ComparatorUtil.java" (echo [OK] ComparatorUtil.java) else (echo [MISSING] ComparatorUtil.java & set "error_found=1")
if exist "edu\ccrm\io\FileIOService.java" (echo [OK] FileIOService.java) else (echo [MISSING] FileIOService.java & set "error_found=1")
if exist "edu\ccrm\cli\CLI.java" (echo [OK] CLI.java) else (echo [MISSING] CLI.java & set "error_found=1")
if exist "edu\ccrm\CCRMApplication.java" (echo [OK] CCRMApplication.java) else (echo [MISSING] CCRMApplication.java & set "error_found=1")

echo.
echo === Summary ===
if "%error_found%"=="0" (
    echo [SUCCESS] All files and directories are present!
    echo You can now run compile-fixed.bat
) else (
    echo [ERROR] Some files or directories are missing.
    echo Please create the missing items before compiling.
)

echo.
pause