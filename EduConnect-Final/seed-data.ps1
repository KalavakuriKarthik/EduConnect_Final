# EduConnect Full Data Seed Script
# Run: powershell -ExecutionPolicy Bypass -File seed-data.ps1

$BASE = "http://localhost:8089"
$STUDENT_SVC = "http://localhost:8082"
$COURSE_SVC  = "http://localhost:8086"
$ASSESS_SVC  = "http://localhost:8084"

function Post($url, $body, $token) {
    $headers = @{ "Content-Type" = "application/json" }
    if ($token) { $headers["Authorization"] = "Bearer $token" }
    try {
        $r = Invoke-RestMethod -Method POST -Uri $url -Headers $headers -Body ($body | ConvertTo-Json -Depth 5)
        return $r
    } catch {
        Write-Host "  ERROR: $($_.Exception.Message)" -ForegroundColor Red
        return $null
    }
}

Write-Host "========================================" -ForegroundColor Cyan
Write-Host " EduConnect Data Seeder" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan

# ── STEP 1: Admin Login ──────────────────────────────────────
Write-Host "`n[1] Admin Login..." -ForegroundColor Yellow
$login = Post "$BASE/api/auth/login" @{ email="testadmin@edu.com"; password="test123" }
if (-not $login) { Write-Host "Admin login failed. Make sure services are running." -ForegroundColor Red; exit }
$TOKEN = $login.token
Write-Host "  Token obtained." -ForegroundColor Green

# ── STEP 2: Student Profiles ─────────────────────────────────
Write-Host "`n[2] Creating Student Profiles..." -ForegroundColor Yellow
$students = @(
    @{ name="Ravi Kumar";   email="ravi.kumar@edu.com";   phone="9876543201"; dob="2002-03-15"; gender="MALE";   address="12 MG Road, Bangalore";       userId=6  },
    @{ name="Priya Sharma"; email="priya.sharma@edu.com"; phone="9876543202"; dob="2001-07-22"; gender="FEMALE"; address="45 Anna Nagar, Chennai";       userId=7  },
    @{ name="Arjun Patel";  email="arjun.patel@edu.com";  phone="9876543203"; dob="2003-01-10"; gender="MALE";   address="78 Banjara Hills, Hyderabad";  userId=8  },
    @{ name="Sneha Reddy";  email="sneha.reddy@edu.com";  phone="9876543204"; dob="2002-11-05"; gender="FEMALE"; address="23 Koramangala, Bangalore";    userId=9  },
    @{ name="Vikram Singh"; email="vikram.singh@edu.com"; phone="9876543205"; dob="2001-09-18"; gender="MALE";   address="56 Connaught Place, Delhi";    userId=10 },
    @{ name="abhi";         email="abhi1@gmail.com";      phone="9873173482"; dob="2000-06-10"; gender="MALE";   address="Hyderabad";                    userId=2  },
    @{ name="Karthik";      email="karthik@gmail.com";    phone="8555028432"; dob="2001-04-20"; gender="MALE";   address="Chennai";                      userId=3  },
    @{ name="jyothi";       email="jyothi1@gmail.com";    phone="9765432375"; dob="2000-08-15"; gender="FEMALE"; address="Bangalore";                    userId=4  }
)

$studentIds = @{}
foreach ($s in $students) {
    $r = Post "$STUDENT_SVC/api/students" $s $TOKEN
    if ($r) {
        $studentIds[$s.userId] = $r.id
        Write-Host "  Created student: $($s.name) -> studentId=$($r.id)" -ForegroundColor Green
    } else {
        Write-Host "  Skipped (may already exist): $($s.name)" -ForegroundColor DarkYellow
        # Try to fetch existing
        try {
            $existing = Invoke-RestMethod -Method GET -Uri "$STUDENT_SVC/api/students/user/$($s.userId)" -Headers @{ Authorization="Bearer $TOKEN" }
            $studentIds[$s.userId] = $existing.id
            Write-Host "  Found existing: $($s.name) -> studentId=$($existing.id)" -ForegroundColor DarkYellow
        } catch {}
    }
}

# ── STEP 3: Courses ──────────────────────────────────────────
Write-Host "`n[3] Creating Courses..." -ForegroundColor Yellow
$courses = @(
    @{ title="Mathematics Fundamentals";    description="Algebra, geometry and calculus basics";          teacherId=11; startDate="2025-01-10"; endDate="2025-05-10"; category="Mathematics"; maxStudents=50; creditHours=4 },
    @{ title="English Communication";       description="Reading, writing and spoken English skills";     teacherId=11; startDate="2025-01-10"; endDate="2025-05-10"; category="Language";     maxStudents=40; creditHours=3 },
    @{ title="Introduction to Science";     description="Physics, chemistry and biology fundamentals";    teacherId=12; startDate="2025-01-15"; endDate="2025-06-15"; category="Science";      maxStudents=45; creditHours=4 },
    @{ title="Computer Science Basics";     description="Programming, algorithms and data structures";    teacherId=12; startDate="2025-02-01"; endDate="2025-06-30"; category="Technology";   maxStudents=35; creditHours=4 },
    @{ title="Social Studies";              description="History, geography and civics";                  teacherId=13; startDate="2025-01-20"; endDate="2025-05-20"; category="Social";       maxStudents=50; creditHours=3 },
    @{ title="Digital Literacy";            description="Internet safety, MS Office and digital tools";   teacherId=13; startDate="2025-03-01"; endDate="2025-07-01"; category="Technology";   maxStudents=40; creditHours=2 }
)

$courseIds = @()
foreach ($c in $courses) {
    $r = Post "$COURSE_SVC/api/courses" $c $TOKEN
    if ($r) {
        $courseIds += $r.id
        Write-Host "  Created course: $($c.title) -> courseId=$($r.id)" -ForegroundColor Green
    }
}

# ── STEP 4: Enrollments ──────────────────────────────────────
Write-Host "`n[4] Enrolling Students in Courses..." -ForegroundColor Yellow

# Map userId -> studentId for enrollment
$enrollments = @(
    @{ userId=6;  courseIdx=0 }, @{ userId=6;  courseIdx=2 }, @{ userId=6;  courseIdx=3 },
    @{ userId=7;  courseIdx=0 }, @{ userId=7;  courseIdx=1 }, @{ userId=7;  courseIdx=4 },
    @{ userId=8;  courseIdx=2 }, @{ userId=8;  courseIdx=3 }, @{ userId=8;  courseIdx=5 },
    @{ userId=9;  courseIdx=1 }, @{ userId=9;  courseIdx=4 }, @{ userId=9;  courseIdx=5 },
    @{ userId=10; courseIdx=0 }, @{ userId=10; courseIdx=3 },
    @{ userId=2;  courseIdx=0 }, @{ userId=2;  courseIdx=1 }, @{ userId=2;  courseIdx=2 },
    @{ userId=3;  courseIdx=2 }, @{ userId=3;  courseIdx=3 },
    @{ userId=4;  courseIdx=1 }, @{ userId=4;  courseIdx=4 }
)

foreach ($e in $enrollments) {
    $sid = $studentIds[$e.userId]
    if ($sid -and $e.courseIdx -lt $courseIds.Count) {
        $cid = $courseIds[$e.courseIdx]
        $r = Post "$COURSE_SVC/api/courses/enroll" @{ studentId=$sid; courseId=$cid } $TOKEN
        if ($r) { Write-Host "  Enrolled studentId=$sid in courseId=$cid" -ForegroundColor Green }
    }
}

# ── STEP 5: Assessments ──────────────────────────────────────
Write-Host "`n[5] Creating Assessments..." -ForegroundColor Yellow
$assessments = @()

if ($courseIds.Count -ge 1) {
    $assessments += @{ courseId=$courseIds[0]; title="Math Mid-Term Exam";         type="EXAM";       dueDate="2025-03-15"; totalMarks=100; passingMarks=40; description="Covers algebra and geometry"; createdBy=11 }
    $assessments += @{ courseId=$courseIds[0]; title="Math Assignment 1";          type="ASSIGNMENT"; dueDate="2025-02-10"; totalMarks=50;  passingMarks=20; description="Solve 20 algebra problems";   createdBy=11 }
    $assessments += @{ courseId=$courseIds[0]; title="Math Final Exam";            type="EXAM";       dueDate="2025-05-05"; totalMarks=100; passingMarks=40; description="Full syllabus exam";           createdBy=11 }
}
if ($courseIds.Count -ge 2) {
    $assessments += @{ courseId=$courseIds[1]; title="English Essay Writing";      type="ASSIGNMENT"; dueDate="2025-02-20"; totalMarks=50;  passingMarks=20; description="Write a 500 word essay";      createdBy=11 }
    $assessments += @{ courseId=$courseIds[1]; title="English Speaking Test";      type="EXAM";       dueDate="2025-04-10"; totalMarks=50;  passingMarks=20; description="Oral communication test";     createdBy=11 }
}
if ($courseIds.Count -ge 3) {
    $assessments += @{ courseId=$courseIds[2]; title="Science Lab Report";         type="ASSIGNMENT"; dueDate="2025-03-01"; totalMarks=50;  passingMarks=20; description="Submit lab experiment report"; createdBy=12 }
    $assessments += @{ courseId=$courseIds[2]; title="Science Mid-Term";           type="EXAM";       dueDate="2025-03-20"; totalMarks=100; passingMarks=40; description="Physics and chemistry";        createdBy=12 }
}
if ($courseIds.Count -ge 4) {
    $assessments += @{ courseId=$courseIds[3]; title="Programming Assignment";     type="ASSIGNMENT"; dueDate="2025-03-10"; totalMarks=100; passingMarks=40; description="Build a simple calculator";   createdBy=12 }
    $assessments += @{ courseId=$courseIds[3]; title="CS Quiz 1";                  type="QUIZ";       dueDate="2025-02-25"; totalMarks=30;  passingMarks=12; description="Data types and variables";    createdBy=12 }
    $assessments += @{ courseId=$courseIds[3]; title="CS Final Project";           type="PROJECT";    dueDate="2025-06-20"; totalMarks=100; passingMarks=50; description="Build a web application";     createdBy=12 }
}
if ($courseIds.Count -ge 5) {
    $assessments += @{ courseId=$courseIds[4]; title="History Essay";              type="ASSIGNMENT"; dueDate="2025-03-05"; totalMarks=50;  passingMarks=20; description="Write about Indian independence"; createdBy=13 }
    $assessments += @{ courseId=$courseIds[4]; title="Social Studies Exam";        type="EXAM";       dueDate="2025-04-15"; totalMarks=100; passingMarks=40; description="History and geography";       createdBy=13 }
}
if ($courseIds.Count -ge 6) {
    $assessments += @{ courseId=$courseIds[5]; title="Digital Tools Quiz";         type="QUIZ";       dueDate="2025-04-01"; totalMarks=30;  passingMarks=12; description="MS Office and internet";      createdBy=13 }
    $assessments += @{ courseId=$courseIds[5]; title="Digital Literacy Project";   type="PROJECT";    dueDate="2025-06-25"; totalMarks=100; passingMarks=50; description="Create a digital portfolio";  createdBy=13 }
}

$assessmentIds = @()
foreach ($a in $assessments) {
    $r = Post "$ASSESS_SVC/api/assessments" $a $TOKEN
    if ($r) {
        $assessmentIds += $r.id
        Write-Host "  Created assessment: $($a.title) -> id=$($r.id)" -ForegroundColor Green
    }
}

# ── STEP 6: Submissions ──────────────────────────────────────
Write-Host "`n[6] Creating Student Submissions..." -ForegroundColor Yellow

$fileUris = @(
    "https://storage.edu.com/submissions/math_midterm_ravi.pdf",
    "https://storage.edu.com/submissions/math_assign_priya.pdf",
    "https://storage.edu.com/submissions/english_essay_arjun.pdf",
    "https://storage.edu.com/submissions/science_lab_sneha.pdf",
    "https://storage.edu.com/submissions/cs_assignment_vikram.pdf",
    "https://storage.edu.com/submissions/history_essay_abhi.pdf",
    "https://storage.edu.com/submissions/math_final_karthik.pdf",
    "https://storage.edu.com/submissions/english_speaking_jyothi.pdf"
)

$submissions = @(
    @{ assessmentIdx=0; userId=6  },
    @{ assessmentIdx=0; userId=10 },
    @{ assessmentIdx=0; userId=2  },
    @{ assessmentIdx=1; userId=6  },
    @{ assessmentIdx=1; userId=7  },
    @{ assessmentIdx=3; userId=7  },
    @{ assessmentIdx=3; userId=9  },
    @{ assessmentIdx=4; userId=7  },
    @{ assessmentIdx=4; userId=4  },
    @{ assessmentIdx=5; userId=8  },
    @{ assessmentIdx=5; userId=3  },
    @{ assessmentIdx=6; userId=8  },
    @{ assessmentIdx=7; userId=8  },
    @{ assessmentIdx=7; userId=10 },
    @{ assessmentIdx=8; userId=8  },
    @{ assessmentIdx=10; userId=2 },
    @{ assessmentIdx=11; userId=9 },
    @{ assessmentIdx=12; userId=4 }
)

$fileIdx = 0
foreach ($sub in $submissions) {
    $sid = $studentIds[$sub.userId]
    if ($sid -and $sub.assessmentIdx -lt $assessmentIds.Count) {
        $aid = $assessmentIds[$sub.assessmentIdx]
        $uri = $fileUris[$fileIdx % $fileUris.Count]
        $r = Post "$ASSESS_SVC/api/submissions" @{ assessmentId=$aid; studentId=$sid; fileUri=$uri; status="SUBMITTED" } $TOKEN
        if ($r) { Write-Host "  Submission: studentId=$sid -> assessmentId=$aid" -ForegroundColor Green }
        $fileIdx++
    }
}

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host " Seeding Complete!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host " Courses created  : $($courseIds.Count)"
Write-Host " Assessments      : $($assessmentIds.Count)"
Write-Host " Student profiles : $($studentIds.Count)"
Write-Host ""
Write-Host " Login at http://localhost:4200"
Write-Host ""
