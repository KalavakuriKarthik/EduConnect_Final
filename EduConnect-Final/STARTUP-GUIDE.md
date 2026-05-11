# EduConnect - Startup Guide & Postman Testing

## Prerequisites
- Java 21
- Maven 3.8+
- MySQL 8+
- (Optional) Eureka Server running on port 8761

---

## Service Ports
| Service            | Port |
|--------------------|------|
| identity-service   | 8081 |
| content-service    | 8083 |
| assessment-service | 8084 |
| compliance-service | 8085 |

---

## Step 1: Create Databases
Run `database-schema.sql` in MySQL:
```
mysql -u root -p < database-schema.sql
```

---

## Step 2: Start Services
Each service is standalone. From each service folder:
```bash
mvn clean package -DskipTests
java -jar target/<service-name>-1.0.0.jar
```
Start in this order: identity → content → assessment → compliance

---

## Step 3: Postman Testing

### BASE URLs
- Identity:   http://localhost:8081
- Content:    http://localhost:8083
- Assessment: http://localhost:8084
- Compliance: http://localhost:8085

---

## MODULE 1: IDENTITY SERVICE (Port 8081)

### Register User (No auth needed)
```
POST http://localhost:8081/api/auth/register
Content-Type: application/json

{
  "name": "Admin User",
  "email": "admin@educonnect.com",
  "password": "Admin@123",
  "role": "ADMIN",
  "phone": "9876543210"
}
```

### Register Student
```
POST http://localhost:8081/api/auth/register
{
  "name": "John Student",
  "email": "student@educonnect.com",
  "password": "Student@123",
  "role": "STUDENT",
  "phone": "9876543211"
}
```

### Register Teacher
```
POST http://localhost:8081/api/auth/register
{
  "name": "Jane Teacher",
  "email": "teacher@educonnect.com",
  "password": "Teacher@123",
  "role": "TEACHER",
  "phone": "9876543212"
}
```

### Register Compliance Officer
```
POST http://localhost:8081/api/auth/register
{
  "name": "Compliance Officer",
  "email": "compliance@educonnect.com",
  "password": "Comply@123",
  "role": "COMPLIANCE_OFFICER"
}
```

### Login (Get JWT Token)
```
POST http://localhost:8081/api/auth/login
{
  "email": "admin@educonnect.com",
  "password": "Admin@123"
}
```
**Response:** Copy the `token` value — add to all other requests as:
`Authorization: Bearer <token>`

### Get All Users
```
GET http://localhost:8081/api/users
Authorization: Bearer <ADMIN_TOKEN>
```

### Get User By ID
```
GET http://localhost:8081/api/users/1
Authorization: Bearer <token>
```

### Get Users By Role
```
GET http://localhost:8081/api/users/role/STUDENT
Authorization: Bearer <ADMIN_TOKEN>
```

### Update User
```
PUT http://localhost:8081/api/users/1
Authorization: Bearer <ADMIN_TOKEN>
{
  "name": "Updated Admin",
  "phone": "9999999999",
  "status": "ACTIVE"
}
```

### Get All Audit Logs
```
GET http://localhost:8081/api/users/audit-logs
Authorization: Bearer <ADMIN_TOKEN>
```

### Get Audit Logs By User
```
GET http://localhost:8081/api/users/1/audit-logs
Authorization: Bearer <ADMIN_TOKEN>
```

---

## MODULE 4: CONTENT SERVICE (Port 8083)
**All requests need:** `Authorization: Bearer <token_from_identity>`

### Upload Content
```
POST http://localhost:8083/api/contents
Authorization: Bearer <TEACHER_TOKEN>
{
  "courseId": 1,
  "title": "Introduction to Java",
  "type": "VIDEO",
  "fileUri": "https://storage.educonnect.com/videos/java-intro.mp4",
  "description": "Java basics video lecture",
  "uploadedBy": 3
}
```
Content types: `VIDEO`, `PDF`, `QUIZ`, `DOCUMENT`, `PRESENTATION`, `AUDIO`

### Get All Content
```
GET http://localhost:8083/api/contents
Authorization: Bearer <token>
```

### Get Content By ID
```
GET http://localhost:8083/api/contents/1
Authorization: Bearer <token>
```

### Get Content By Course
```
GET http://localhost:8083/api/contents/course/1
Authorization: Bearer <token>
```

### Get Content By Type
```
GET http://localhost:8083/api/contents/type/VIDEO
Authorization: Bearer <token>
```

### Update Content
```
PUT http://localhost:8083/api/contents/1
Authorization: Bearer <TEACHER_TOKEN>
{
  "title": "Updated Java Introduction",
  "description": "Updated description",
  "fileUri": "https://storage.educonnect.com/videos/java-intro-v2.mp4",
  "status": "ACTIVE"
}
```

### Record Content Access (Student Viewing)
```
POST http://localhost:8083/api/contents/access
Authorization: Bearer <STUDENT_TOKEN>
{
  "studentId": 2,
  "contentId": 1,
  "status": "ACCESSED",
  "durationSeconds": 1800
}
```
Access statuses: `ACCESSED`, `COMPLETED`, `IN_PROGRESS`

### Get Access By Student
```
GET http://localhost:8083/api/contents/access/student/2
Authorization: Bearer <token>
```

### Get Access By Content
```
GET http://localhost:8083/api/contents/access/content/1
Authorization: Bearer <TEACHER_TOKEN>
```

### Get Access Count For Content
```
GET http://localhost:8083/api/contents/access/content/1/count
Authorization: Bearer <TEACHER_TOKEN>
```

### Delete (Archive) Content
```
DELETE http://localhost:8083/api/contents/1
Authorization: Bearer <TEACHER_TOKEN>
```

---

## MODULE 5: ASSESSMENT SERVICE (Port 8084)
**All requests need:** `Authorization: Bearer <token_from_identity>`

### Create Assessment
```
POST http://localhost:8084/api/assessments
Authorization: Bearer <TEACHER_TOKEN>
{
  "courseId": 1,
  "title": "Java Fundamentals Exam",
  "type": "EXAM",
  "dueDate": "2026-04-25",
  "totalMarks": 100,
  "passingMarks": 50,
  "description": "Mid-term exam on Java fundamentals",
  "createdBy": 3
}
```
Types: `ASSIGNMENT`, `EXAM`, `QUIZ`, `PROJECT`

### Get All Assessments
```
GET http://localhost:8084/api/assessments
Authorization: Bearer <token>
```

### Get Assessment By ID
```
GET http://localhost:8084/api/assessments/1
Authorization: Bearer <token>
```

### Get Assessments By Course
```
GET http://localhost:8084/api/assessments/course/1
Authorization: Bearer <token>
```

### Get Assessments By Type
```
GET http://localhost:8084/api/assessments/type/EXAM
Authorization: Bearer <token>
```

### Update Assessment
```
PUT http://localhost:8084/api/assessments/1
Authorization: Bearer <TEACHER_TOKEN>
{
  "title": "Updated Java Exam",
  "dueDate": "2026-04-30",
  "totalMarks": 100,
  "passingMarks": 40,
  "description": "Updated exam details",
  "status": "ACTIVE"
}
```

### Submit Assessment (Student)
```
POST http://localhost:8084/api/submissions
Authorization: Bearer <STUDENT_TOKEN>
{
  "assessmentId": 1,
  "studentId": 2,
  "fileUri": "https://storage.educonnect.com/submissions/student2-exam1.pdf",
  "remarks": "Completed all questions"
}
```

### Get All Submissions
```
GET http://localhost:8084/api/submissions
Authorization: Bearer <TEACHER_TOKEN>
```

### Get Submissions By Assessment
```
GET http://localhost:8084/api/submissions/assessment/1
Authorization: Bearer <TEACHER_TOKEN>
```

### Get Submissions By Student
```
GET http://localhost:8084/api/submissions/student/2
Authorization: Bearer <token>
```

### Grade Submission (Teacher)
```
PUT http://localhost:8084/api/submissions/1/grade
Authorization: Bearer <TEACHER_TOKEN>
{
  "marksObtained": 78,
  "remarks": "Good performance, improve on exception handling",
  "gradedBy": 3
}
```

### Initialize Progress (for a student in a course)
```
POST http://localhost:8084/api/progress/initialize
Authorization: Bearer <STUDENT_TOKEN>
{
  "studentId": 2,
  "courseId": 1
}
```

### Get Progress By Student
```
GET http://localhost:8084/api/progress/student/2
Authorization: Bearer <token>
```

### Get Progress By Course
```
GET http://localhost:8084/api/progress/course/1
Authorization: Bearer <TEACHER_TOKEN>
```

### Get Progress for Student in Specific Course
```
GET http://localhost:8084/api/progress/student/2/course/1
Authorization: Bearer <token>
```

### Recalculate Progress
```
POST http://localhost:8084/api/progress/recalculate/student/2/course/1
Authorization: Bearer <TEACHER_TOKEN>
```

### Get All Progress
```
GET http://localhost:8084/api/progress
Authorization: Bearer <ADMIN_TOKEN>
```

---

## MODULE 6: COMPLIANCE SERVICE (Port 8085)
**All requests need:** `Authorization: Bearer <token_from_identity>`

### Create Compliance Record
```
POST http://localhost:8085/api/compliance
Authorization: Bearer <COMPLIANCE_TOKEN>
{
  "entityId": 1,
  "type": "COURSE",
  "result": "COMPLIANT",
  "notes": "Course content meets all education policy requirements",
  "reviewedBy": 4,
  "policyReference": "EDU-POLICY-2026-001"
}
```
Entity types: `COURSE`, `ASSESSMENT`, `PROGRAM`, `CONTENT`, `USER`
Results: `COMPLIANT`, `NON_COMPLIANT`, `PARTIALLY_COMPLIANT`, `UNDER_REVIEW`

### Get All Compliance Records
```
GET http://localhost:8085/api/compliance
Authorization: Bearer <COMPLIANCE_TOKEN>
```

### Get Compliance Record By ID
```
GET http://localhost:8085/api/compliance/1
Authorization: Bearer <COMPLIANCE_TOKEN>
```

### Get Records By Entity
```
GET http://localhost:8085/api/compliance/entity/1
Authorization: Bearer <COMPLIANCE_TOKEN>
```

### Get Records By Type
```
GET http://localhost:8085/api/compliance/type/COURSE
Authorization: Bearer <COMPLIANCE_TOKEN>
```

### Get Records By Result
```
GET http://localhost:8085/api/compliance/result/NON_COMPLIANT
Authorization: Bearer <COMPLIANCE_TOKEN>
```

### Get Records By Status
```
GET http://localhost:8085/api/compliance/status/PENDING
Authorization: Bearer <COMPLIANCE_TOKEN>
```

### Get Compliance Summary (Dashboard)
```
GET http://localhost:8085/api/compliance/summary
Authorization: Bearer <COMPLIANCE_TOKEN>
```

### Update Compliance Record
```
PUT http://localhost:8085/api/compliance/1
Authorization: Bearer <COMPLIANCE_TOKEN>
{
  "result": "NON_COMPLIANT",
  "notes": "Missing mandatory assessment rubrics",
  "status": "REVIEWED",
  "policyReference": "EDU-POLICY-2026-002"
}
```

### Close Compliance Record
```
PUT http://localhost:8085/api/compliance/1/close
Authorization: Bearer <COMPLIANCE_TOKEN>
{
  "notes": "Issue resolved and verified"
}
```

### Create Audit
```
POST http://localhost:8085/api/audits
Authorization: Bearer <COMPLIANCE_TOKEN>
{
  "officerId": 4,
  "scope": "Q1 2026 - Course Compliance Review",
  "auditType": "COMPLIANCE",
  "scheduledDate": "2026-04-15T09:00:00"
}
```
Audit types: `INTERNAL`, `EXTERNAL`, `COMPLIANCE`, `PERFORMANCE`, `FINANCIAL`

### Get All Audits
```
GET http://localhost:8085/api/audits
Authorization: Bearer <COMPLIANCE_TOKEN>
```

### Get Audit By ID
```
GET http://localhost:8085/api/audits/1
Authorization: Bearer <COMPLIANCE_TOKEN>
```

### Get Audits By Officer
```
GET http://localhost:8085/api/audits/officer/4
Authorization: Bearer <COMPLIANCE_TOKEN>
```

### Get Audits By Status
```
GET http://localhost:8085/api/audits/status/PLANNED
Authorization: Bearer <COMPLIANCE_TOKEN>
```

### Start Audit
```
PUT http://localhost:8085/api/audits/1/start
Authorization: Bearer <COMPLIANCE_TOKEN>
```

### Complete Audit
```
PUT http://localhost:8085/api/audits/1/complete
Authorization: Bearer <COMPLIANCE_TOKEN>
{
  "findings": "3 courses found non-compliant. Assessment rubrics missing in 2 programs.",
  "recommendations": "Mandatory rubric upload by April 30. Re-audit scheduled for May 2026."
}
```

### Escalate Audit
```
PUT http://localhost:8085/api/audits/1/escalate
Authorization: Bearer <COMPLIANCE_TOKEN>
{
  "findings": "Critical non-compliance found. Escalating to Program Manager."
}
```

### Cancel Audit
```
PUT http://localhost:8085/api/audits/1/cancel
Authorization: Bearer <COMPLIANCE_TOKEN>
```

### Update Audit
```
PUT http://localhost:8085/api/audits/1
Authorization: Bearer <COMPLIANCE_TOKEN>
{
  "scope": "Updated Q1 2026 Audit Scope",
  "findings": "Initial findings recorded",
  "recommendations": "Follow-up required",
  "status": "IN_PROGRESS"
}
```

---

## Role Permission Reference
| Role               | Identity | Content | Assessment | Compliance |
|--------------------|----------|---------|------------|------------|
| ADMIN              | Full     | Full    | Full       | Full       |
| TEACHER            | Read     | Upload  | Create/Grade | Read     |
| STUDENT            | Self     | Read    | Submit     | —          |
| PROGRAM_MANAGER    | Read     | Read    | Read       | Read       |
| COMPLIANCE_OFFICER | Read     | Read    | Read       | Full       |
| GOVERNMENT_AUDITOR | Read     | —       | Read       | Read       |

---

## MODULE 2: STUDENT SERVICE (Port 8082)
**All requests need:** `Authorization: Bearer <token>`

### Register Student
```
POST http://localhost:8080/api/students
Authorization: Bearer <ADMIN_TOKEN>
{
  "name": "John Doe",
  "dob": "2000-05-15",
  "gender": "MALE",
  "address": "123 Main St, Chennai",
  "email": "john.doe@student.com",
  "phone": "9876543210",
  "userId": 2
}
```

### Get All Students
```
GET http://localhost:8080/api/students
Authorization: Bearer <ADMIN_TOKEN>
```

### Get Student By ID
```
GET http://localhost:8080/api/students/1
Authorization: Bearer <token>
```

### Get Student By UserId
```
GET http://localhost:8080/api/students/user/2
Authorization: Bearer <token>
```

### Get Students By Status
```
GET http://localhost:8080/api/students/status/ACTIVE
Authorization: Bearer <ADMIN_TOKEN>
```

### Update Student
```
PUT http://localhost:8080/api/students/1
Authorization: Bearer <ADMIN_TOKEN>
{
  "name": "John Doe Updated",
  "address": "456 New St, Chennai",
  "phone": "9999999999",
  "status": "ACTIVE"
}
```

### Upload Student Document
```
POST http://localhost:8080/api/students/1/documents
Authorization: Bearer <token>
{
  "docType": "ID_PROOF",
  "fileUri": "https://storage.educonnect.com/docs/student1-id.pdf",
  "remarks": "Aadhaar card"
}
```
Doc types: `ID_PROOF`, `TRANSCRIPT`, `CERTIFICATE`, `PHOTO`, `OTHER`

### Get Documents By Student
```
GET http://localhost:8080/api/students/1/documents
Authorization: Bearer <token>
```

### Get Pending Documents (For Verification)
```
GET http://localhost:8080/api/students/documents/pending
Authorization: Bearer <ADMIN_TOKEN>
```

### Verify Document
```
PUT http://localhost:8080/api/students/documents/1/verify
Authorization: Bearer <ADMIN_TOKEN>
{
  "status": "VERIFIED",
  "verifiedBy": 1,
  "remarks": "Document verified successfully"
}
```
Statuses: `VERIFIED`, `REJECTED`, `PENDING`

---

## MODULE 3: COURSE SERVICE (Port 8086)
**All requests need:** `Authorization: Bearer <token>`

### Create Course
```
POST http://localhost:8080/api/courses
Authorization: Bearer <TEACHER_TOKEN>
{
  "title": "Core Java Programming",
  "description": "Complete Java course from basics to advanced",
  "teacherId": 3,
  "startDate": "2026-04-10",
  "endDate": "2026-06-30",
  "category": "Programming",
  "maxStudents": 50,
  "creditHours": 4
}
```

### Get All Courses
```
GET http://localhost:8080/api/courses
Authorization: Bearer <token>
```

### Get Course By ID
```
GET http://localhost:8080/api/courses/1
Authorization: Bearer <token>
```

### Get Courses By Teacher
```
GET http://localhost:8080/api/courses/teacher/3
Authorization: Bearer <TEACHER_TOKEN>
```

### Get Courses By Status
```
GET http://localhost:8080/api/courses/status/ACTIVE
Authorization: Bearer <token>
```

### Search Courses
```
GET http://localhost:8080/api/courses/search?keyword=java
Authorization: Bearer <token>
```

### Update Course
```
PUT http://localhost:8080/api/courses/1
Authorization: Bearer <TEACHER_TOKEN>
{
  "title": "Core Java v21",
  "description": "Updated description",
  "startDate": "2026-04-10",
  "endDate": "2026-07-31",
  "category": "Programming",
  "status": "ACTIVE"
}
```

### Create Curriculum for Course
```
POST http://localhost:8080/api/courses/1/curriculum
Authorization: Bearer <TEACHER_TOKEN>
{
  "topicsJson": "[{\"week\":1,\"topic\":\"Java Basics\",\"objectives\":\"Variables, Data Types\"},{\"week\":2,\"topic\":\"OOP Concepts\",\"objectives\":\"Classes, Objects, Inheritance\"}]",
  "description": "Weekly curriculum breakdown"
}
```

### Get Curriculum for Course
```
GET http://localhost:8080/api/courses/1/curriculum
Authorization: Bearer <token>
```

### Update Curriculum
```
PUT http://localhost:8080/api/courses/curriculum/1
Authorization: Bearer <TEACHER_TOKEN>
{
  "topicsJson": "[{\"week\":1,\"topic\":\"Updated Java Basics\"}]",
  "description": "Updated curriculum",
  "status": "ACTIVE"
}
```

### Enroll Student in Course
```
POST http://localhost:8080/api/courses/enroll
Authorization: Bearer <STUDENT_TOKEN>
{
  "studentId": 1,
  "courseId": 1
}
```

### Get All Enrollments
```
GET http://localhost:8080/api/courses/enrollments
Authorization: Bearer <ADMIN_TOKEN>
```

### Get Enrollments By Student
```
GET http://localhost:8080/api/courses/enrollments/student/1
Authorization: Bearer <token>
```

### Get Enrollments By Course
```
GET http://localhost:8080/api/courses/1/enrollments
Authorization: Bearer <TEACHER_TOKEN>
```

### Get Enrollment Count for Course
```
GET http://localhost:8080/api/courses/1/enrollments/count
Authorization: Bearer <TEACHER_TOKEN>
```

### Update Enrollment Status
```
PUT http://localhost:8080/api/courses/enrollments/1/status
Authorization: Bearer <ADMIN_TOKEN>
{
  "status": "COMPLETED",
  "remarks": "Student completed all requirements"
}
```
Statuses: `ENROLLED`, `COMPLETED`, `DROPPED`, `SUSPENDED`

---

## MODULE 7: REPORTING SERVICE (Port 8087)
**All requests need:** `Authorization: Bearer <token>`

### Generate Report
```
POST http://localhost:8080/api/reports
Authorization: Bearer <ADMIN_TOKEN>
{
  "scope": "COURSE",
  "title": "Q1 2026 Course Performance Report",
  "description": "Quarterly course analytics report",
  "metrics": "{\"totalCourses\":10,\"activeCourses\":8,\"avgEnrollment\":35,\"completionRate\":72.5}",
  "generatedBy": 1,
  "referenceId": 1
}
```
Scopes: `COURSE`, `ASSESSMENT`, `PROGRAM`, `COMPLIANCE`, `STUDENT`, `CONTENT`, `OVERALL`

### Get All Reports
```
GET http://localhost:8080/api/reports
Authorization: Bearer <ADMIN_TOKEN>
```

### Get Report By ID
```
GET http://localhost:8080/api/reports/1
Authorization: Bearer <ADMIN_TOKEN>
```

### Get Reports By Scope
```
GET http://localhost:8080/api/reports/scope/COURSE
Authorization: Bearer <ADMIN_TOKEN>
```

### Get Reports By User
```
GET http://localhost:8080/api/reports/user/1
Authorization: Bearer <ADMIN_TOKEN>
```

### Get Reports By Date Range
```
GET http://localhost:8080/api/reports/date-range?start=2026-01-01T00:00:00&end=2026-04-30T23:59:59
Authorization: Bearer <ADMIN_TOKEN>
```

### Get Dashboard Summary (Analytics)
```
GET http://localhost:8080/api/reports/dashboard
Authorization: Bearer <ADMIN_TOKEN>
```

### Get KPI Metrics
```
GET http://localhost:8080/api/reports/kpi?scope=COURSE&referenceId=1
Authorization: Bearer <ADMIN_TOKEN>
```

### Update Report
```
PUT http://localhost:8080/api/reports/1
Authorization: Bearer <ADMIN_TOKEN>
{
  "title": "Updated Q1 Report",
  "metrics": "{\"totalCourses\":12,\"completionRate\":75.0}",
  "status": "GENERATED"
}
```

### Archive Report
```
PUT http://localhost:8080/api/reports/1/archive
Authorization: Bearer <ADMIN_TOKEN>
```

---

## MODULE 8: NOTIFICATION SERVICE (Port 8088)
**All requests need:** `Authorization: Bearer <token>`

### Send Single Notification
```
POST http://localhost:8080/api/notifications
Authorization: Bearer <ADMIN_TOKEN>
{
  "userId": 2,
  "entityId": 1,
  "title": "New Assessment Available",
  "message": "A new Java exam has been scheduled for April 25, 2026. Please prepare accordingly.",
  "category": "ASSESSMENT",
  "deliveryChannel": "IN_APP"
}
```
Categories: `COURSE`, `ASSESSMENT`, `PROGRAM`, `COMPLIANCE`, `ENROLLMENT`, `CONTENT`, `GENERAL`
Channels: `IN_APP`, `EMAIL`, `SMS`, `PUSH`

### Send Bulk Notifications
```
POST http://localhost:8080/api/notifications/bulk
Authorization: Bearer <ADMIN_TOKEN>
{
  "userIds": [1, 2, 3, 4, 5],
  "entityId": 1,
  "title": "Course Enrollment Open",
  "message": "Enrollment for Core Java v21 is now open. Enroll before April 20.",
  "category": "ENROLLMENT",
  "deliveryChannel": "IN_APP"
}
```

### Send Email Notification
```
POST http://localhost:8080/api/notifications/email
Authorization: Bearer <ADMIN_TOKEN>
{
  "toEmail": "student@educonnect.com",
  "subject": "Assessment Deadline Reminder",
  "body": "This is a reminder that your Java exam submission is due by April 25, 2026."
}
```

### Get All Notifications
```
GET http://localhost:8080/api/notifications
Authorization: Bearer <ADMIN_TOKEN>
```

### Get Notification By ID
```
GET http://localhost:8080/api/notifications/1
Authorization: Bearer <token>
```

### Get Notifications By User
```
GET http://localhost:8080/api/notifications/user/2
Authorization: Bearer <token>
```

### Get Unread Notifications for User
```
GET http://localhost:8080/api/notifications/user/2/unread
Authorization: Bearer <token>
```

### Get Unread Count
```
GET http://localhost:8080/api/notifications/user/2/unread/count
Authorization: Bearer <token>
```

### Get Notification Summary
```
GET http://localhost:8080/api/notifications/user/2/summary
Authorization: Bearer <token>
```

### Get Notifications By Category
```
GET http://localhost:8080/api/notifications/category/ASSESSMENT
Authorization: Bearer <ADMIN_TOKEN>
```

### Mark Notification as Read
```
PUT http://localhost:8080/api/notifications/1/read
Authorization: Bearer <token>
```

### Mark All Read for User
```
PUT http://localhost:8080/api/notifications/user/2/read-all
Authorization: Bearer <token>
```

### Archive Notification
```
PUT http://localhost:8080/api/notifications/1/archive
Authorization: Bearer <token>
```

### Delete Notification
```
DELETE http://localhost:8080/api/notifications/1
Authorization: Bearer <ADMIN_TOKEN>
```

---

## COMPLETE SERVICE PORT REFERENCE
| Service              | Port | Module |
|----------------------|------|--------|
| eureka-server        | 8761 | Infra  |
| api-gateway          | 8080 | Infra  |
| config-server        | 8888 | Infra  |
| identity-service     | 8081 | 1      |
| student-service      | 8082 | 2      |
| course-service       | 8086 | 3      |
| content-service      | 8083 | 4      |
| assessment-service   | 8084 | 5      |
| compliance-service   | 8085 | 6      |
| reporting-service    | 8087 | 7      |
| notification-service | 8088 | 8      |

## STARTUP ORDER
1. eureka-server (8761)
2. config-server (8888)
3. api-gateway   (8080)
4. identity-service (8081) ← start first, generates JWT
5. student-service, course-service, content-service (any order)
6. assessment-service, compliance-service (any order)
7. reporting-service, notification-service (any order)
