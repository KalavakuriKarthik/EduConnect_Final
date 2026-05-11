@echo off
echo ========================================
echo EduConnect - Full Data Seed Script
echo ========================================
echo.

set BASE=http://localhost:8089
set STUDENT_BASE=http://localhost:8082
set COURSE_BASE=http://localhost:8086
set ASSESS_BASE=http://localhost:8084

echo [1] Getting Admin Token...
for /f "usebackq delims=" %%A in (`curl -s -X POST %BASE%/api/auth/login -H "Content-Type: application/json" -d "{\"email\":\"testadmin@edu.com\",\"password\":\"test123\"}"`) do set LOGIN=%%A
echo Admin login: %LOGIN%
echo.

echo NOTE: Copy the token from above and set it below, then re-run this script
echo OR use the PowerShell version: seed-data.ps1
pause
