-- ============================================================
-- EduConnect - Master Seed Data for ALL Databases
-- ============================================================

-- ============================================================
-- 1. educonnect_student
-- ============================================================
USE educonnect_student;

INSERT IGNORE INTO students (name, dob, gender, address, email, phone, user_id, status, created_at, updated_at) VALUES
('Ravi Kumar',      '2002-03-15', 'MALE',   '12 MG Road, Bangalore',       'ravi.kumar@edu.com',    '9876543201', 6,  'ACTIVE',    NOW(), NOW()),
('Priya Sharma',    '2001-07-22', 'FEMALE', '45 Anna Nagar, Chennai',       'priya.sharma@edu.com',  '9876543202', 7,  'ACTIVE',    NOW(), NOW()),
('Arjun Patel',     '2003-01-10', 'MALE',   '78 Banjara Hills, Hyderabad',  'arjun.patel@edu.com',   '9876543203', 8,  'ACTIVE',    NOW(), NOW()),
('Sneha Reddy',     '2002-11-05', 'FEMALE', '23 Koramangala, Bangalore',    'sneha.reddy@edu.com',   '9876543204', 9,  'ACTIVE',    NOW(), NOW()),
('Vikram Singh',    '2001-09-18', 'MALE',   '56 Connaught Place, Delhi',    'vikram.singh@edu.com',  '9876543205', 10, 'ACTIVE',    NOW(), NOW()),
('Ananya Iyer',     '2002-06-14', 'FEMALE', '10 T Nagar, Chennai',          'ananya.iyer@edu.com',   '9812345601', 11, 'ACTIVE',    NOW(), NOW()),
('Rohit Verma',     '2001-04-25', 'MALE',   '33 Sector 18, Noida',          'rohit.verma@edu.com',   '9812345602', 12, 'ACTIVE',    NOW(), NOW()),
('Divya Menon',     '2003-08-30', 'FEMALE', '7 Marine Drive, Mumbai',       'divya.menon@edu.com',   '9812345603', 13, 'ACTIVE',    NOW(), NOW()),
('Suresh Babu',     '2000-12-12', 'MALE',   '88 Jubilee Hills, Hyderabad',  'suresh.babu@edu.com',   '9812345604', 14, 'ACTIVE',    NOW(), NOW()),
('Meera Pillai',    '2002-02-28', 'FEMALE', '5 Residency Road, Bangalore',  'meera.pillai@edu.com',  '9812345605', 15, 'ACTIVE',    NOW(), NOW()),
('Aditya Joshi',    '2001-10-03', 'MALE',   '21 FC Road, Pune',             'aditya.joshi@edu.com',  '9812345606', 16, 'ACTIVE',    NOW(), NOW()),
('Kavya Nair',      '2003-05-17', 'FEMALE', '14 Indiranagar, Bangalore',    'kavya.nair@edu.com',    '9812345607', 17, 'ACTIVE',    NOW(), NOW()),
('Rahul Gupta',     '2000-07-08', 'MALE',   '62 Lajpat Nagar, Delhi',       'rahul.gupta@edu.com',   '9812345608', 18, 'ACTIVE',    NOW(), NOW()),
('Pooja Desai',     '2002-09-21', 'FEMALE', '39 CG Road, Ahmedabad',        'pooja.desai@edu.com',   '9812345609', 19, 'ACTIVE',    NOW(), NOW()),
('Nikhil Rao',      '2001-03-11', 'MALE',   '17 Whitefield, Bangalore',     'nikhil.rao@edu.com',    '9812345610', 20, 'ACTIVE',    NOW(), NOW()),
('Lakshmi Devi',    '2003-11-19', 'FEMALE', '50 Mylapore, Chennai',         'lakshmi.devi@edu.com',  '9812345611', 21, 'GRADUATED', NOW(), NOW()),
('Sanjay Mishra',   '2000-06-06', 'MALE',   '29 Hazratganj, Lucknow',       'sanjay.mishra@edu.com', '9812345612', 22, 'ACTIVE',    NOW(), NOW()),
('Abhi Nair',       '2000-01-01', 'MALE',   'Hyderabad',                    'abhi1@gmail.com',       '9873173482', 2,  'ACTIVE',    NOW(), NOW()),
('Karthik Rajan',   '2000-01-01', 'MALE',   'Chennai',                      'karthik@gmail.com',     '8555028432', 3,  'ACTIVE',    NOW(), NOW()),
('Jyothi Lakshmi',  '2000-01-01', 'FEMALE', 'Bangalore',                    'jyothi1@gmail.com',     '9765432375', 4,  'ACTIVE',    NOW(), NOW());

-- ============================================================
-- 2. educonnect_course
-- ============================================================
USE educonnect_course;

INSERT IGNORE INTO courses (title, description, teacher_id, start_date, end_date, category, max_students, credit_hours, status, created_at, updated_at) VALUES
('Java Programming Fundamentals',   'Core Java concepts including OOP, collections and streams',         1, '2024-01-15', '2024-06-15', 'Computer Science', 60, 4, 'ACTIVE',   NOW(), NOW()),
('Web Development with Angular',    'Build modern SPAs using Angular framework',                          1, '2024-02-01', '2024-07-01', 'Web Technology',   50, 3, 'ACTIVE',   NOW(), NOW()),
('Database Management Systems',     'Relational databases, SQL, normalization and transactions',          2, '2024-01-20', '2024-05-20', 'Computer Science', 55, 4, 'ACTIVE',   NOW(), NOW()),
('Machine Learning Basics',         'Introduction to ML algorithms, supervised and unsupervised learning',2, '2024-03-01', '2024-08-01', 'Data Science',     40, 3, 'ACTIVE',   NOW(), NOW()),
('Cloud Computing with AWS',        'AWS services, deployment, S3, EC2, Lambda and IAM',                  1, '2024-02-15', '2024-07-15', 'Cloud Technology', 45, 3, 'ACTIVE',   NOW(), NOW()),
('Cyber Security Fundamentals',     'Network security, encryption, ethical hacking basics',               2, '2024-01-10', '2024-04-10', 'Security',         35, 3, 'CLOSED',   NOW(), NOW()),
('Data Structures and Algorithms',  'Arrays, linked lists, trees, graphs and algorithm complexity',       1, '2024-04-01', '2024-09-01', 'Computer Science', 60, 4, 'ACTIVE',   NOW(), NOW()),
('Python for Data Science',         'Python programming, pandas, numpy, matplotlib for data analysis',    2, '2024-03-15', '2024-08-15', 'Data Science',     50, 3, 'ACTIVE',   NOW(), NOW()),
('Mobile App Development',          'Android and iOS app development using React Native',                  1, '2024-05-01', '2024-10-01', 'Mobile Technology',40, 3, 'DRAFT',    NOW(), NOW()),
('DevOps and CI/CD',                'Docker, Kubernetes, Jenkins, GitHub Actions and deployment pipelines',2,'2024-04-15', '2024-09-15', 'DevOps',           35, 3, 'ACTIVE',   NOW(), NOW());

INSERT IGNORE INTO curriculums (course_id, topics_json, description, status, created_at, updated_at) VALUES
(1, '[{"week":1,"topic":"Java Basics"},{"week":2,"topic":"OOP Concepts"},{"week":3,"topic":"Collections"},{"week":4,"topic":"Streams & Lambda"}]',         'Java core curriculum', 'ACTIVE', NOW(), NOW()),
(2, '[{"week":1,"topic":"Angular Setup"},{"week":2,"topic":"Components"},{"week":3,"topic":"Services"},{"week":4,"topic":"Routing & HTTP"}]',               'Angular curriculum',   'ACTIVE', NOW(), NOW()),
(3, '[{"week":1,"topic":"SQL Basics"},{"week":2,"topic":"Joins"},{"week":3,"topic":"Normalization"},{"week":4,"topic":"Transactions"}]',                    'DBMS curriculum',      'ACTIVE', NOW(), NOW()),
(4, '[{"week":1,"topic":"ML Intro"},{"week":2,"topic":"Linear Regression"},{"week":3,"topic":"Classification"},{"week":4,"topic":"Clustering"}]',           'ML curriculum',        'ACTIVE', NOW(), NOW()),
(5, '[{"week":1,"topic":"AWS Intro"},{"week":2,"topic":"EC2 & S3"},{"week":3,"topic":"Lambda"},{"week":4,"topic":"IAM & Security"}]',                       'AWS curriculum',       'ACTIVE', NOW(), NOW());

INSERT IGNORE INTO enrollments (student_id, course_id, status, enrolled_date, updated_at) VALUES
(1, 1, 'ENROLLED',  NOW(), NOW()),
(1, 2, 'ENROLLED',  NOW(), NOW()),
(2, 1, 'ENROLLED',  NOW(), NOW()),
(2, 3, 'ENROLLED',  NOW(), NOW()),
(3, 2, 'ENROLLED',  NOW(), NOW()),
(3, 4, 'ENROLLED',  NOW(), NOW()),
(4, 1, 'ENROLLED',  NOW(), NOW()),
(4, 5, 'ENROLLED',  NOW(), NOW()),
(5, 3, 'ENROLLED',  NOW(), NOW()),
(5, 7, 'ENROLLED',  NOW(), NOW()),
(6, 2, 'COMPLETED', NOW(), NOW()),
(6, 8, 'ENROLLED',  NOW(), NOW()),
(7, 4, 'ENROLLED',  NOW(), NOW()),
(7, 5, 'DROPPED',   NOW(), NOW()),
(8, 1, 'ENROLLED',  NOW(), NOW()),
(9, 6, 'COMPLETED', NOW(), NOW()),
(10,7, 'ENROLLED',  NOW(), NOW());

-- ============================================================
-- 3. educonnect_content
-- ============================================================
USE educonnect_content;

INSERT IGNORE INTO contents (course_id, title, type, file_uri, description, uploaded_by, uploaded_date, updated_at, status) VALUES
(1, 'Java Basics Introduction',         'VIDEO',        'https://edu.com/content/java-intro.mp4',         'Introduction to Java programming',          1, NOW(), NOW(), 'ACTIVE'),
(1, 'OOP Concepts Guide',               'PDF',          'https://edu.com/content/oop-guide.pdf',          'Object oriented programming concepts',      1, NOW(), NOW(), 'ACTIVE'),
(1, 'Java Collections Quiz',            'QUIZ',         'https://edu.com/content/java-quiz.json',         'Test your Java collections knowledge',      1, NOW(), NOW(), 'ACTIVE'),
(2, 'Angular Architecture Overview',    'VIDEO',        'https://edu.com/content/angular-arch.mp4',       'Angular components and modules overview',   1, NOW(), NOW(), 'ACTIVE'),
(2, 'Angular Components Guide',         'PDF',          'https://edu.com/content/angular-comp.pdf',       'Deep dive into Angular components',         1, NOW(), NOW(), 'ACTIVE'),
(3, 'SQL Fundamentals',                 'VIDEO',        'https://edu.com/content/sql-basics.mp4',         'SQL queries and database operations',       2, NOW(), NOW(), 'ACTIVE'),
(3, 'Database Normalization Notes',     'DOCUMENT',     'https://edu.com/content/normalization.docx',     'Normalization forms explained',             2, NOW(), NOW(), 'ACTIVE'),
(4, 'ML Introduction Slides',           'PRESENTATION', 'https://edu.com/content/ml-intro.pptx',          'Machine learning overview slides',          2, NOW(), NOW(), 'ACTIVE'),
(4, 'Python ML Tutorial',               'VIDEO',        'https://edu.com/content/python-ml.mp4',          'Hands-on ML with Python',                   2, NOW(), NOW(), 'ACTIVE'),
(5, 'AWS Services Overview',            'VIDEO',        'https://edu.com/content/aws-overview.mp4',       'Introduction to AWS cloud services',        1, NOW(), NOW(), 'ACTIVE'),
(5, 'AWS Lab Guide',                    'PDF',          'https://edu.com/content/aws-lab.pdf',            'Hands-on AWS lab instructions',             1, NOW(), NOW(), 'ACTIVE'),
(7, 'DSA Lecture Notes',                'PDF',          'https://edu.com/content/dsa-notes.pdf',          'Data structures and algorithms notes',      1, NOW(), NOW(), 'ACTIVE'),
(8, 'Python Basics Audio',              'AUDIO',        'https://edu.com/content/python-audio.mp3',       'Python programming audio guide',            2, NOW(), NOW(), 'ACTIVE'),
(10,'DevOps Pipeline Guide',            'DOCUMENT',     'https://edu.com/content/devops-guide.docx',      'CI/CD pipeline setup guide',                2, NOW(), NOW(), 'ACTIVE');

INSERT IGNORE INTO content_access (student_id, content_id, access_date, status, duration_seconds) VALUES
(1, 1, NOW(), 'COMPLETED',   1800),
(1, 2, NOW(), 'COMPLETED',   600),
(1, 3, NOW(), 'IN_PROGRESS', 300),
(2, 1, NOW(), 'COMPLETED',   1800),
(2, 6, NOW(), 'IN_PROGRESS', 900),
(3, 4, NOW(), 'COMPLETED',   2100),
(3, 5, NOW(), 'ACCESSED',    120),
(4, 8, NOW(), 'IN_PROGRESS', 1500),
(5, 12,NOW(), 'ACCESSED',    240),
(6, 4, NOW(), 'COMPLETED',   2100);

-- ============================================================
-- 4. educonnect_assessment
-- ============================================================
USE educonnect_assessment;

INSERT IGNORE INTO assessments (course_id, title, type, due_date, total_marks, passing_marks, created_by, description, status, created_at, updated_at) VALUES
(1, 'Java Basics Assignment',           'ASSIGNMENT', '2024-03-01', 100, 50, 1, 'Basic Java programming assignment',         'ACTIVE', NOW(), NOW()),
(1, 'Java Mid-Term Exam',               'EXAM',       '2024-04-01', 100, 60, 1, 'Mid-term examination for Java course',      'ACTIVE', NOW(), NOW()),
(2, 'Angular Components Quiz',          'QUIZ',       '2024-03-15', 50,  25, 1, 'Quiz on Angular components and directives', 'ACTIVE', NOW(), NOW()),
(3, 'SQL Query Assignment',             'ASSIGNMENT', '2024-03-10', 100, 50, 2, 'Write SQL queries for given scenarios',     'ACTIVE', NOW(), NOW()),
(3, 'DBMS Final Exam',                  'EXAM',       '2024-05-10', 100, 60, 2, 'Final exam covering all DBMS topics',       'ACTIVE', NOW(), NOW()),
(4, 'ML Algorithm Project',             'PROJECT',    '2024-05-01', 150, 75, 2, 'Implement a ML algorithm from scratch',     'ACTIVE', NOW(), NOW()),
(5, 'AWS Deployment Assignment',        'ASSIGNMENT', '2024-04-20', 100, 50, 1, 'Deploy an app on AWS EC2',                  'ACTIVE', NOW(), NOW()),
(7, 'DSA Problem Set',                  'ASSIGNMENT', '2024-06-01', 100, 50, 1, 'Solve 10 DSA problems',                     'ACTIVE', NOW(), NOW()),
(8, 'Python Data Analysis Quiz',        'QUIZ',       '2024-05-15', 50,  25, 2, 'Quiz on pandas and numpy',                  'ACTIVE', NOW(), NOW()),
(10,'DevOps Pipeline Project',          'PROJECT',    '2024-07-01', 150, 75, 2, 'Build a complete CI/CD pipeline',           'DRAFT',  NOW(), NOW());

INSERT IGNORE INTO submissions (assessment_id, student_id, file_uri, remarks, marks_obtained, graded_by, status, submitted_date, updated_at) VALUES
(1, 1, 'https://edu.com/submissions/s1-a1.zip', 'Good work',          85, 1, 'GRADED',    NOW(), NOW()),
(1, 2, 'https://edu.com/submissions/s2-a1.zip', 'Needs improvement',  60, 1, 'GRADED',    NOW(), NOW()),
(1, 3, 'https://edu.com/submissions/s3-a1.zip', NULL,                 NULL,NULL,'SUBMITTED', NOW(), NOW()),
(2, 1, 'https://edu.com/submissions/s1-a2.zip', 'Excellent',          92, 1, 'GRADED',    NOW(), NOW()),
(2, 2, 'https://edu.com/submissions/s2-a2.zip', 'Average',            65, 1, 'GRADED',    NOW(), NOW()),
(3, 3, 'https://edu.com/submissions/s3-a3.zip', 'Good',               45, 1, 'GRADED',    NOW(), NOW()),
(4, 4, 'https://edu.com/submissions/s4-a4.zip', NULL,                 NULL,NULL,'SUBMITTED', NOW(), NOW()),
(4, 5, 'https://edu.com/submissions/s5-a4.zip', 'Late submission',    55, 2, 'LATE',      NOW(), NOW()),
(6, 6, 'https://edu.com/submissions/s6-a6.zip', 'Outstanding project',140,2, 'GRADED',    NOW(), NOW()),
(7, 4, 'https://edu.com/submissions/s4-a7.zip', 'Well deployed',      88, 1, 'GRADED',    NOW(), NOW());

INSERT IGNORE INTO progress (student_id, course_id, completion_percentage, total_assessments, assessments_passed, assessments_failed, average_score, status, created_at, updated_at) VALUES
(1, 1, 85.0,  2, 2, 0, 88.5, 'IN_PROGRESS', NOW(), NOW()),
(1, 2, 60.0,  1, 1, 0, 45.0, 'IN_PROGRESS', NOW(), NOW()),
(2, 1, 70.0,  2, 2, 0, 62.5, 'IN_PROGRESS', NOW(), NOW()),
(2, 3, 40.0,  1, 0, 1, 40.0, 'IN_PROGRESS', NOW(), NOW()),
(3, 2, 55.0,  1, 1, 0, 45.0, 'IN_PROGRESS', NOW(), NOW()),
(3, 4, 30.0,  0, 0, 0, 0.0,  'IN_PROGRESS', NOW(), NOW()),
(4, 1, 50.0,  1, 0, 1, 0.0,  'IN_PROGRESS', NOW(), NOW()),
(4, 5, 80.0,  1, 1, 0, 88.0, 'IN_PROGRESS', NOW(), NOW()),
(5, 3, 45.0,  1, 1, 0, 55.0, 'IN_PROGRESS', NOW(), NOW()),
(6, 2, 100.0, 1, 1, 0, 140.0,'COMPLETED',   NOW(), NOW());

-- ============================================================
-- 5. educonnect_compliance
-- ============================================================
USE educonnect_compliance;

INSERT IGNORE INTO compliance_records (entity_id, type, result, notes, reviewed_by, policy_reference, status, created_date, updated_at, review_date) VALUES
(1, 'COURSE',      'COMPLIANT',           'Course meets all curriculum standards',              1, 'EDU-POL-001', 'REVIEWED',  NOW(), NOW(), NOW()),
(2, 'COURSE',      'COMPLIANT',           'Web development course approved',                    1, 'EDU-POL-001', 'REVIEWED',  NOW(), NOW(), NOW()),
(3, 'COURSE',      'PARTIALLY_COMPLIANT', 'Missing some lab components',                        1, 'EDU-POL-002', 'PENDING',   NOW(), NOW(), NULL),
(4, 'COURSE',      'UNDER_REVIEW',        'ML course under curriculum review',                  2, 'EDU-POL-003', 'PENDING',   NOW(), NOW(), NULL),
(1, 'ASSESSMENT',  'COMPLIANT',           'Assessment criteria meets standards',                1, 'EDU-POL-004', 'REVIEWED',  NOW(), NOW(), NOW()),
(2, 'ASSESSMENT',  'COMPLIANT',           'Exam format approved',                               1, 'EDU-POL-004', 'REVIEWED',  NOW(), NOW(), NOW()),
(1, 'PROGRAM',     'COMPLIANT',           'Overall program compliance verified',                2, 'EDU-POL-005', 'CLOSED',    NOW(), NOW(), NOW()),
(5, 'COURSE',      'NON_COMPLIANT',       'Cyber security course missing safety guidelines',    2, 'EDU-POL-006', 'ESCALATED', NOW(), NOW(), NOW()),
(3, 'CONTENT',     'COMPLIANT',           'Content reviewed and approved',                      1, 'EDU-POL-007', 'REVIEWED',  NOW(), NOW(), NOW()),
(1, 'USER',        'COMPLIANT',           'User data handling compliant with policy',           2, 'EDU-POL-008', 'CLOSED',    NOW(), NOW(), NOW());

INSERT IGNORE INTO audits (officer_id, scope, findings, recommendations, audit_type, status, scheduled_date, completed_date, created_at, updated_at) VALUES
(1, 'Java Programming Course Audit',        'Course content is up to date and well structured',          'Continue current approach',                    'INTERNAL',    'COMPLETED', NOW(), NOW(), NOW(), NOW()),
(1, 'Student Assessment Audit Q1 2024',     'All assessments conducted fairly and on time',              'Add more practical assessments',               'COMPLIANCE',  'COMPLETED', NOW(), NOW(), NOW(), NOW()),
(2, 'Cyber Security Course Audit',          'Missing mandatory safety and ethics modules',               'Add ethics module before next semester',        'EXTERNAL',    'COMPLETED', NOW(), NOW(), NOW(), NOW()),
(2, 'Overall Program Performance Audit',    'Program meeting 85% of KPIs',                              'Focus on completion rates improvement',         'PERFORMANCE', 'IN_PROGRESS',NOW(),NULL, NOW(), NOW()),
(1, 'Content Delivery Audit',               'Digital content accessible and well organized',             'Improve mobile accessibility',                 'INTERNAL',    'COMPLETED', NOW(), NOW(), NOW(), NOW()),
(2, 'Financial Compliance Audit 2024',      'Budget utilization within approved limits',                 'Optimize resource allocation',                 'FINANCIAL',   'PLANNED',   NOW(), NULL, NOW(), NOW()),
(1, 'Government Compliance Review',         'All government mandated policies implemented',              'Maintain current compliance standards',         'EXTERNAL',    'COMPLETED', NOW(), NOW(), NOW(), NOW());

-- ============================================================
-- 6. educonnect_reporting
-- ============================================================
USE educonnect_reporting;

INSERT IGNORE INTO reports (scope, metrics, title, description, generated_by, status, reference_id, generated_date) VALUES
('COURSE',      '{"totalCourses":10,"activeCourses":8,"avgEnrollment":42,"completionRate":"78%"}',                    'Course Performance Report Q1 2024',        'Quarterly course performance analysis',         1, 'GENERATED', 1,  NOW()),
('STUDENT',     '{"totalStudents":20,"activeStudents":18,"graduatedStudents":1,"avgProgress":"65%"}',                 'Student Progress Report Q1 2024',          'Student progress and performance summary',      1, 'GENERATED', NULL,NOW()),
('ASSESSMENT',  '{"totalAssessments":10,"submitted":10,"graded":8,"avgScore":"72%","passRate":"80%"}',                'Assessment Analytics Report',              'Assessment submission and grading analytics',   2, 'GENERATED', NULL,NOW()),
('COMPLIANCE',  '{"totalRecords":10,"compliant":6,"nonCompliant":1,"underReview":1,"partiallyCompliant":2}',          'Compliance Status Report Q1 2024',         'Compliance monitoring and audit summary',        2, 'GENERATED', NULL,NOW()),
('PROGRAM',     '{"enrollmentRate":"85%","completionRate":"72%","dropRate":"8%","avgScore":"74%"}',                   'Education Program Overview 2024',          'Overall education program performance metrics', 1, 'GENERATED', NULL,NOW()),
('CONTENT',     '{"totalContent":14,"videos":5,"pdfs":4,"quizzes":1,"documents":2,"presentations":1,"audio":1}',     'Content Delivery Report',                  'Digital content usage and access statistics',   1, 'GENERATED', NULL,NOW()),
('OVERALL',     '{"students":20,"courses":10,"enrollments":17,"assessments":10,"complianceRate":"60%"}',              'EduConnect Overall System Report 2024',    'Complete system-wide performance report',       2, 'GENERATED', NULL,NOW());

-- ============================================================
-- 7. educonnect_notification
-- ============================================================
USE educonnect_notification;

INSERT IGNORE INTO notifications (user_id, entity_id, message, title, category, status, delivery_channel, read_at, created_date, updated_at) VALUES
(2,  1,  'You have been enrolled in Java Programming Fundamentals',                    'New Enrollment',              'ENROLLMENT',  'UNREAD',   'IN_APP', NULL, NOW(), NOW()),
(2,  1,  'Assignment due: Java Basics Assignment is due on 2024-03-01',               'Assignment Due Soon',         'ASSESSMENT',  'UNREAD',   'IN_APP', NULL, NOW(), NOW()),
(2,  1,  'New content uploaded: Java Basics Introduction video is now available',     'New Content Available',       'COURSE',      'READ',     'IN_APP', NOW(), NOW(), NOW()),
(3,  2,  'You have been enrolled in Web Development with Angular',                    'New Enrollment',              'ENROLLMENT',  'UNREAD',   'IN_APP', NULL, NOW(), NOW()),
(3,  3,  'Angular Components Quiz is scheduled for 2024-03-15',                       'Upcoming Quiz',               'ASSESSMENT',  'READ',     'IN_APP', NOW(), NOW(), NOW()),
(4,  3,  'You have been enrolled in Database Management Systems',                     'New Enrollment',              'ENROLLMENT',  'UNREAD',   'IN_APP', NULL, NOW(), NOW()),
(4,  4,  'SQL Query Assignment has been graded. Check your score',                    'Assignment Graded',           'ASSESSMENT',  'READ',     'IN_APP', NOW(), NOW(), NOW()),
(5,  4,  'ML Algorithm Project deadline is approaching: 2024-05-01',                  'Project Deadline Reminder',   'ASSESSMENT',  'UNREAD',   'IN_APP', NULL, NOW(), NOW()),
(6,  5,  'AWS Deployment Assignment submitted successfully',                           'Submission Confirmed',        'ASSESSMENT',  'READ',     'IN_APP', NOW(), NOW(), NOW()),
(1,  1,  'Compliance review completed for Java Programming course',                   'Compliance Update',           'COMPLIANCE',  'READ',     'IN_APP', NOW(), NOW(), NOW()),
(1,  7,  'New audit report available: Student Assessment Audit Q1 2024',              'Audit Report Ready',          'COMPLIANCE',  'UNREAD',   'IN_APP', NULL, NOW(), NOW()),
(1,  1,  'Course Performance Report Q1 2024 has been generated',                      'Report Generated',            'PROGRAM',     'READ',     'IN_APP', NOW(), NOW(), NOW()),
(2,  2,  'Your progress in Java Programming is 85%. Keep it up!',                     'Progress Update',             'COURSE',      'UNREAD',   'IN_APP', NULL, NOW(), NOW()),
(3,  2,  'New content added to Angular course: Angular Components Guide',             'Content Update',              'CONTENT',     'UNREAD',   'IN_APP', NULL, NOW(), NOW()),
(1,  5,  'Cyber Security course flagged as NON_COMPLIANT. Review required',           'Compliance Alert',            'COMPLIANCE',  'UNREAD',   'IN_APP', NULL, NOW(), NOW());
