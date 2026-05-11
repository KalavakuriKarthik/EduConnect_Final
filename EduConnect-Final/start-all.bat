@echo off
set "JH=C:\Program Files\Java\jdk-21"
set "BASE=C:\Users\2478359\Downloads\EduConnect-Project-All-Modules\EduConnect-Final"
set "LOGS=%BASE%\logs"
set "PATH=%JH%\bin;%PATH%"

if not exist "%LOGS%" mkdir "%LOGS%"

echo ========================================
echo  EduConnect - Starting All Services
echo ========================================
echo.

echo [1/11] Eureka Server (8761)...
start /b cmd /c ""C:\Program Files\Java\jdk-21\bin\java.exe" -jar "%BASE%\Infrastructure\eureka-server\target\eureka-server-1.0.0.jar" > "%LOGS%\eureka.log" 2>&1"
timeout /t 15 /nobreak > nul

echo [2/11] Config Server (8888)...
start /b cmd /c ""C:\Program Files\Java\jdk-21\bin\java.exe" -jar "%BASE%\Infrastructure\config-server\target\config-server-1.0.0.jar" > "%LOGS%\config.log" 2>&1"
timeout /t 10 /nobreak > nul

echo [3/11] Identity Service (8081)...
start /b cmd /c ""C:\Program Files\Java\jdk-21\bin\java.exe" -jar "%BASE%\Module-1-Identity-Service\target\identity-service-1.0.0.jar" > "%LOGS%\identity.log" 2>&1"
timeout /t 8 /nobreak > nul

echo [4/11] Student Service (8082)...
start /b cmd /c ""C:\Program Files\Java\jdk-21\bin\java.exe" -jar "%BASE%\Module-2-Student-Service\target\student-service-1.0.0.jar" > "%LOGS%\student.log" 2>&1"
timeout /t 5 /nobreak > nul

echo [5/11] Course Service (8086)...
start /b cmd /c ""C:\Program Files\Java\jdk-21\bin\java.exe" -jar "%BASE%\Module-3-Course-Service\target\course-service-1.0.0.jar" > "%LOGS%\course.log" 2>&1"
timeout /t 5 /nobreak > nul

echo [6/11] Content Service (8083)...
start /b cmd /c ""C:\Program Files\Java\jdk-21\bin\java.exe" -jar "%BASE%\Module-4-Content-Service\target\content-service-1.0.0.jar" > "%LOGS%\content.log" 2>&1"
timeout /t 5 /nobreak > nul

echo [7/11] Assessment Service (8084)...
start /b cmd /c ""C:\Program Files\Java\jdk-21\bin\java.exe" -jar "%BASE%\Module-5-Assessment-Service\target\assessment-service-1.0.0.jar" > "%LOGS%\assessment.log" 2>&1"
timeout /t 5 /nobreak > nul

echo [8/11] Compliance Service (8085)...
start /b cmd /c ""C:\Program Files\Java\jdk-21\bin\java.exe" -jar "%BASE%\Module-6-Compliance-Service\target\compliance-service-1.0.0.jar" > "%LOGS%\compliance.log" 2>&1"
timeout /t 5 /nobreak > nul

echo [9/11] Reporting Service (8087)...
start /b cmd /c ""C:\Program Files\Java\jdk-21\bin\java.exe" -jar "%BASE%\Module-7-Reporting-Service\target\reporting-service-1.0.0.jar" > "%LOGS%\reporting.log" 2>&1"
timeout /t 5 /nobreak > nul

echo [10/11] Notification Service (8088)...
start /b cmd /c ""C:\Program Files\Java\jdk-21\bin\java.exe" -jar "%BASE%\Module-8-Notification-Service\target\notification-service-1.0.0.jar" > "%LOGS%\notification.log" 2>&1"
timeout /t 5 /nobreak > nul

echo [11/11] API Gateway (8089)...
start /b cmd /c ""C:\Program Files\Java\jdk-21\bin\java.exe" -jar "%BASE%\Infrastructure\api-gateway\target\api-gateway-1.0.0.jar" > "%LOGS%\gateway.log" 2>&1"
timeout /t 10 /nobreak > nul

echo.
echo ========================================
echo  Checking Health...
echo ========================================
echo.
curl -s -o nul -w "Eureka Server    : %%{http_code}\n" http://localhost:8761/actuator/health
curl -s -o nul -w "Identity Service : %%{http_code}\n" http://localhost:8081/actuator/health
curl -s -o nul -w "Student Service  : %%{http_code}\n" http://localhost:8082/actuator/health
curl -s -o nul -w "Content Service  : %%{http_code}\n" http://localhost:8083/actuator/health
curl -s -o nul -w "Assessment Svc   : %%{http_code}\n" http://localhost:8084/actuator/health
curl -s -o nul -w "Compliance Svc   : %%{http_code}\n" http://localhost:8085/actuator/health
curl -s -o nul -w "Course Service   : %%{http_code}\n" http://localhost:8086/actuator/health
curl -s -o nul -w "Reporting Svc    : %%{http_code}\n" http://localhost:8087/actuator/health
curl -s -o nul -w "Notification Svc : %%{http_code}\n" http://localhost:8088/actuator/health
curl -s -o nul -w "API Gateway      : %%{http_code}\n" http://localhost:8089/actuator/health
echo.
echo 200=Running  000=Still starting (wait 30s and check again)
echo.
echo Eureka: http://localhost:8761  (admin/admin123)
echo.
pause
