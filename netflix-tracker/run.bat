@echo off
echo Starting Netflix Tracker Application...
echo.
echo Make sure you have:
echo 1. Java 17+ installed
echo 2. Maven installed and in PATH
echo 3. PostgreSQL running on localhost:5432
echo.
echo If Maven is not in PATH, download from: https://maven.apache.org/download.cgi
echo.
pause
mvn clean compile spring-boot:run