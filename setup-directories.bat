@echo off
echo Creating CCRM Project Directory Structure...
echo.

REM Create main directory structure
mkdir "edu\ccrm\domain" 2>nul
mkdir "edu\ccrm\service" 2>nul
mkdir "edu\ccrm\io" 2>nul
mkdir "edu\ccrm\util" 2>nul
mkdir "edu\ccrm\config" 2>nul
mkdir "edu\ccrm\cli" 2>nul
mkdir "test-data" 2>nul
mkdir "data" 2>nul
mkdir "backups" 2>nul
mkdir "bin" 2>nul

echo Directories created:
echo [✓] edu\ccrm\domain\
echo [✓] edu\ccrm\service\
echo [✓] edu\ccrm\io\
echo [✓] edu\ccrm\util\
echo [✓] edu\ccrm\config\
echo [✓] edu\ccrm\cli\
echo [✓] test-data\
echo [✓] data\
echo [✓] backups\
echo [✓] bin\
echo.
echo Directory structure created successfully!
echo.
echo Next steps:
echo 1. Copy all Java files to their respective directories
echo 2. Run check-structure.bat to verify everything is in place
echo 3. Run compile-fixed.bat to compile the project
echo.
pause