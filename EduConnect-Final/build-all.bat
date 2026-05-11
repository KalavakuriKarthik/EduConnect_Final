@echo off
set "JH=C:\Program Files\Java\jdk-21"
set "MH=C:\Users\2478359\Downloads\Maven\apache-maven-3.9.6\bin"
set "BASE=C:\Users\2478359\Downloads\EduConnect-Project-All-Modules\EduConnect-Final"
set "PATH=%JH%\bin;%MH%;%PATH%"

echo ========================================
echo  EduConnect - Building All Services
echo  (Run this ONCE, then use start-all.bat)
echo ========================================
echo.

echo Building Eureka Server...
cd /d "%BASE%\Infrastructure\eureka-server" && mvn clean package -DskipTests -q
echo Building Config Server...
cd /d "%BASE%\Infrastructure\config-server" && mvn clean package -DskipTests -q
echo Building Identity Service...
cd /d "%BASE%\Module-1-Identity-Service" && mvn clean package -DskipTests -q
echo Building Student Service...
cd /d "%BASE%\Module-2-Student-Service" && mvn clean package -DskipTests -q
echo Building Course Service...
cd /d "%BASE%\Module-3-Course-Service" && mvn clean package -DskipTests -q
echo Building Content Service...
cd /d "%BASE%\Module-4-Content-Service" && mvn clean package -DskipTests -q
echo Building Assessment Service...
cd /d "%BASE%\Module-5-Assessment-Service" && mvn clean package -DskipTests -q
echo Building Compliance Service...
cd /d "%BASE%\Module-6-Compliance-Service" && mvn clean package -DskipTests -q
echo Building Reporting Service...
cd /d "%BASE%\Module-7-Reporting-Service" && mvn clean package -DskipTests -q
echo Building Notification Service...
cd /d "%BASE%\Module-8-Notification-Service" && mvn clean package -DskipTests -q
echo Building API Gateway...
cd /d "%BASE%\Infrastructure\api-gateway" && mvn clean package -DskipTests -q

echo.
echo ========================================
echo  All services built successfully!
echo  Now run start-all.bat
echo ========================================
pause
