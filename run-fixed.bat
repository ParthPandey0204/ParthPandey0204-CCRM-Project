@echo off
echo Starting Campus Course and Records Manager...
echo.

REM Check if compiled classes exist
if not exist "bin\edu\ccrm\CCRMApplication.class" (
    echo ERROR: Application not compiled!
    echo Please run compile-fixed.bat first.
    echo.
    pause
    exit /b 1
)

echo Running CCRM with assertions enabled...
echo ============================================
echo.

REM Run with assertions enabled
java -ea -cp bin edu.ccrm.CCRMApplication

echo.
echo Application finished.
pause