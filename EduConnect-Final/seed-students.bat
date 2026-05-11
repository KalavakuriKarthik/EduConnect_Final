@echo off
echo ========================================
echo EduConnect - Seed Student Profiles
echo ========================================

echo Getting admin token...
for /f "tokens=*" %%a in ('curl -s -X POST http://localhost:8089/api/auth/login -H "Content-Type: application/json" -d "{\"email\":\"testadmin@edu.com\",\"password\":\"test123\"}"') do set RESPONSE=%%a

echo Login response received. Extracting token...
for /f "tokens=2 delims=:," %%b in ('echo %RESPONSE%') do (
    set RAW=%%b
    goto :gottoken
)
:gottoken
set TOKEN=%RAW:"=%
set TOKEN=%TOKEN: =%

echo Token: %TOKEN%
echo.
echo Creating student profiles...

curl -s -X POST http://localhost:8082/api/students -H "Content-Type: application/json" -H "Authorization: Bearer %TOKEN%" -d "{\"name\":\"Ravi Kumar\",\"email\":\"ravi.kumar@edu.com\",\"phone\":\"9876543201\",\"dob\":\"2002-03-15\",\"gender\":\"MALE\",\"address\":\"12 MG Road, Bangalore\",\"userId\":6}"
echo.
curl -s -X POST http://localhost:8082/api/students -H "Content-Type: application/json" -H "Authorization: Bearer %TOKEN%" -d "{\"name\":\"Priya Sharma\",\"email\":\"priya.sharma@edu.com\",\"phone\":\"9876543202\",\"dob\":\"2001-07-22\",\"gender\":\"FEMALE\",\"address\":\"45 Anna Nagar, Chennai\",\"userId\":7}"
echo.
curl -s -X POST http://localhost:8082/api/students -H "Content-Type: application/json" -H "Authorization: Bearer %TOKEN%" -d "{\"name\":\"Arjun Patel\",\"email\":\"arjun.patel@edu.com\",\"phone\":\"9876543203\",\"dob\":\"2003-01-10\",\"gender\":\"MALE\",\"address\":\"78 Banjara Hills, Hyderabad\",\"userId\":8}"
echo.
curl -s -X POST http://localhost:8082/api/students -H "Content-Type: application/json" -H "Authorization: Bearer %TOKEN%" -d "{\"name\":\"Sneha Reddy\",\"email\":\"sneha.reddy@edu.com\",\"phone\":\"9876543204\",\"dob\":\"2002-11-05\",\"gender\":\"FEMALE\",\"address\":\"23 Koramangala, Bangalore\",\"userId\":9}"
echo.
curl -s -X POST http://localhost:8082/api/students -H "Content-Type: application/json" -H "Authorization: Bearer %TOKEN%" -d "{\"name\":\"Vikram Singh\",\"email\":\"vikram.singh@edu.com\",\"phone\":\"9876543205\",\"dob\":\"2001-09-18\",\"gender\":\"MALE\",\"address\":\"56 Connaught Place, Delhi\",\"userId\":10}"
echo.
curl -s -X POST http://localhost:8082/api/students -H "Content-Type: application/json" -H "Authorization: Bearer %TOKEN%" -d "{\"name\":\"abhi\",\"email\":\"abhi1@gmail.com\",\"phone\":\"9873173482\",\"dob\":\"2000-01-01\",\"gender\":\"MALE\",\"address\":\"Hyderabad\",\"userId\":2}"
echo.
curl -s -X POST http://localhost:8082/api/students -H "Content-Type: application/json" -H "Authorization: Bearer %TOKEN%" -d "{\"name\":\"Karthik\",\"email\":\"karthik@gmail.com\",\"phone\":\"8555028432\",\"dob\":\"2000-01-01\",\"gender\":\"MALE\",\"address\":\"Chennai\",\"userId\":3}"
echo.
curl -s -X POST http://localhost:8082/api/students -H "Content-Type: application/json" -H "Authorization: Bearer %TOKEN%" -d "{\"name\":\"jyothi\",\"email\":\"jyothi1@gmail.com\",\"phone\":\"9765432375\",\"dob\":\"2000-01-01\",\"gender\":\"FEMALE\",\"address\":\"Bangalore\",\"userId\":4}"
echo.
echo ========================================
echo Done! All student profiles created.
echo ========================================
pause
