@echo off
echo ============================================
echo  EduConnect - Seed ALL Databases
echo ============================================
echo.

set MYSQL="C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe"
set DB_USER=root
set DB_PASS=root
set SQL_FILE=%~dp0seed-all-data.sql

echo Inserting data into all EduConnect databases...
echo.

%MYSQL% -u %DB_USER% -p%DB_PASS% < "%SQL_FILE%"

if %ERRORLEVEL% == 0 (
    echo.
    echo [SUCCESS] All data inserted successfully!
    echo.
    echo --- Verifying Records ---
    %MYSQL% -u %DB_USER% -p%DB_PASS% -e "SELECT COUNT(*) AS students    FROM educonnect_student.students;"
    %MYSQL% -u %DB_USER% -p%DB_PASS% -e "SELECT COUNT(*) AS courses     FROM educonnect_course.courses;"
    %MYSQL% -u %DB_USER% -p%DB_PASS% -e "SELECT COUNT(*) AS enrollments FROM educonnect_course.enrollments;"
    %MYSQL% -u %DB_USER% -p%DB_PASS% -e "SELECT COUNT(*) AS contents    FROM educonnect_content.contents;"
    %MYSQL% -u %DB_USER% -p%DB_PASS% -e "SELECT COUNT(*) AS assessments FROM educonnect_assessment.assessments;"
    %MYSQL% -u %DB_USER% -p%DB_PASS% -e "SELECT COUNT(*) AS submissions FROM educonnect_assessment.submissions;"
    %MYSQL% -u %DB_USER% -p%DB_PASS% -e "SELECT COUNT(*) AS progress    FROM educonnect_assessment.progress;"
    %MYSQL% -u %DB_USER% -p%DB_PASS% -e "SELECT COUNT(*) AS compliance  FROM educonnect_compliance.compliance_records;"
    %MYSQL% -u %DB_USER% -p%DB_PASS% -e "SELECT COUNT(*) AS audits      FROM educonnect_compliance.audits;"
    %MYSQL% -u %DB_USER% -p%DB_PASS% -e "SELECT COUNT(*) AS reports     FROM educonnect_reporting.reports;"
    %MYSQL% -u %DB_USER% -p%DB_PASS% -e "SELECT COUNT(*) AS notifications FROM educonnect_notification.notifications;"
) else (
    echo.
    echo [ERROR] Seed failed. Check MySQL is running with user=root pass=root
)

echo.
pause
