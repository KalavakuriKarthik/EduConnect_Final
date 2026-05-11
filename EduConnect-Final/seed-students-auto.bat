@echo off
echo ============================================
echo  EduConnect - Auto Seed Students Table
echo ============================================
echo.

set MYSQL="C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe"
set DB_USER=root
set DB_PASS=root
set DB_NAME=educonnect_student
set SQL_FILE=%~dp0seed-students.sql

echo Running seed script into %DB_NAME%...
echo.

%MYSQL% -u %DB_USER% -p%DB_PASS% %DB_NAME% < "%SQL_FILE%"

if %ERRORLEVEL% == 0 (
    echo.
    echo [SUCCESS] Student records inserted successfully!
    echo.
    echo Verifying inserted records...
    %MYSQL% -u %DB_USER% -p%DB_PASS% -e "SELECT student_id, name, email, gender, status FROM educonnect_student.students ORDER BY student_id;"
) else (
    echo.
    echo [ERROR] Failed to insert records.
)

echo.
pause
