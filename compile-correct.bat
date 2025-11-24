@echo off
echo "Compiling Campus Course and Records Manager..."
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java JDK and add it to your PATH
    pause
    exit /b 1
)

REM Check if source files exist
if not exist "edu\ccrm" (
    echo ERROR: Source directory 'edu\ccrm' not found!
    echo Please make sure you have created the directory structure and copied all Java files.
    echo.
    echo Expected structure:
    echo   edu\ccrm\domain\
    echo   edu\ccrm\service\
    echo   edu\ccrm\io\
    echo   edu\ccrm\util\
    echo   edu\ccrm\config\
    echo   edu\ccrm\cli\
    echo.
    pause
    exit /b 1
)

REM Create output directory
if not exist "bin" mkdir bin

echo Compiling Java files in correct dependency order...
echo.

REM STEP 1: Compile basic domain classes first (no dependencies)
echo [1/6] Compiling basic domain classes...
javac -d bin edu\ccrm\domain\Semester.java
if %errorlevel% neq 0 goto :error

javac -d bin edu\ccrm\domain\Grade.java
if %errorlevel% neq 0 goto :error

javac -d bin edu\ccrm\domain\Person.java
if %errorlevel% neq 0 goto :error

javac -d bin edu\ccrm\domain\DuplicateEnrollmentException.java
if %errorlevel% neq 0 goto :error

javac -d bin edu\ccrm\domain\MaxCreditLimitExceededException.java
if %errorlevel% neq 0 goto :error

REM STEP 2: Compile config classes (needed by services)
echo [2/6] Compiling config classes...
javac -d bin edu\ccrm\config\AppConfig.java
if %errorlevel% neq 0 goto :error

REM STEP 3: Compile domain classes that depend on others
echo [3/6] Compiling advanced domain classes...
javac -cp bin -d bin edu\ccrm\domain\Student.java
if %errorlevel% neq 0 goto :error

javac -cp bin -d bin edu\ccrm\domain\Instructor.java
if %errorlevel% neq 0 goto :error

javac -cp bin -d bin edu\ccrm\domain\Course.java
if %errorlevel% neq 0 goto :error

javac -cp bin -d bin edu\ccrm\domain\Enrollment.java
if %errorlevel% neq 0 goto :error

REM STEP 4: Compile service interfaces and utilities
echo [4/6] Compiling service interfaces and utilities...
javac -d bin edu\ccrm\service\Persistable.java
if %errorlevel% neq 0 goto :error

javac -d bin edu\ccrm\service\Searchable.java
if %errorlevel% neq 0 goto :error

javac -d bin edu\ccrm\util\ValidationUtil.java
if %errorlevel% neq 0 goto :error

javac -cp bin -d bin edu\ccrm\util\ComparatorUtil.java
if %errorlevel% neq 0 goto :error

REM STEP 5: Compile service implementations (depend on config and interfaces)
echo [5/6] Compiling service implementations...
javac -cp bin -d bin edu\ccrm\service\StudentService.java
if %errorlevel% neq 0 goto :error

javac -cp bin -d bin edu\ccrm\service\CourseService.java
if %errorlevel% neq 0 goto :error

javac -cp bin -d bin edu\ccrm\io\FileIOService.java
if %errorlevel% neq 0 goto :error

REM STEP 6: Compile CLI and main application
echo [6/6] Compiling CLI and main application...
javac -cp bin -d bin edu\ccrm\cli\CLI.java
if %errorlevel% neq 0 goto :error

javac -cp bin -d bin edu\ccrm\CCRMApplication.java
if %errorlevel% neq 0 goto :error

echo.
echo SUCCESS: All files compiled successfully!
echo.
echo Generated class files:
dir /b /s bin\*.class | find /c ".class" > temp.txt
set /p count=<temp.txt
del temp.txt
echo   Total .class files: %count%
echo.
echo To run the application:
echo   run-fixed.bat
echo.
echo Or manually:
echo   java -ea -cp bin edu.ccrm.CCRMApplication
echo.
pause
goto :end

:error
echo.
echo ERROR: Compilation failed at the above step!
echo.
echo Troubleshooting steps:
echo 1. Check that the specific Java file exists and has correct syntax
echo 2. Verify all dependencies are in the correct directories
echo 3. Make sure file names match exactly (case-sensitive)
echo 4. Check for any typos in package declarations or imports
echo.
echo If you need to start over:
echo 1. Delete the 'bin' folder
echo 2. Run setup-directories.bat
echo 3. Copy all Java files to correct locations
echo 4. Run this script again
echo.
pause
exit /b 1

:end