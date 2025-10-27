@echo off
echo ========================================
echo   Netflix Tracker Application
echo ========================================
echo.
echo Starting the application...
echo This will use H2 in-memory database
echo.
echo Once started, open your browser to:
echo http://localhost:8080
echo.
echo Press Ctrl+C to stop the application
echo.
.\mvnw.cmd spring-boot:run
pause