-- ============================================================
-- EduConnect - Database Schema
-- Modules: Identity, Content, Assessment, Compliance
-- ============================================================

-- Identity Service DB
CREATE DATABASE IF NOT EXISTS educonnect_identity;
USE educonnect_identity;

CREATE TABLE IF NOT EXISTS users (
    user_id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    name          VARCHAR(255) NOT NULL,
    role          ENUM('STUDENT','TEACHER','ADMIN','PROGRAM_MANAGER','COMPLIANCE_OFFICER','GOVERNMENT_AUDITOR') NOT NULL,
    email         VARCHAR(255) NOT NULL UNIQUE,
    password      VARCHAR(255) NOT NULL,
    phone         VARCHAR(20),
    status        ENUM('ACTIVE','INACTIVE','SUSPENDED') NOT NULL DEFAULT 'ACTIVE',
    created_at    DATETIME,
    updated_at    DATETIME
);

CREATE TABLE IF NOT EXISTS audit_logs (
    audit_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT NOT NULL,
    action      VARCHAR(100) NOT NULL,
    resource    VARCHAR(100) NOT NULL,
    timestamp   DATETIME,
    ip_address  VARCHAR(50),
    details     TEXT
);

-- Content Service DB
CREATE DATABASE IF NOT EXISTS educonnect_content;
USE educonnect_content;

CREATE TABLE IF NOT EXISTS contents (
    content_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
    course_id     BIGINT NOT NULL,
    title         VARCHAR(255) NOT NULL,
    type          ENUM('VIDEO','PDF','QUIZ','DOCUMENT','PRESENTATION','AUDIO') NOT NULL,
    file_uri      VARCHAR(500) NOT NULL,
    description   TEXT,
    uploaded_by   BIGINT,
    uploaded_date DATETIME,
    updated_at    DATETIME,
    status        ENUM('ACTIVE','INACTIVE','DRAFT','ARCHIVED') NOT NULL DEFAULT 'ACTIVE'
);

CREATE TABLE IF NOT EXISTS content_access (
    access_id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id       BIGINT NOT NULL,
    content_id       BIGINT NOT NULL,
    access_date      DATETIME,
    status           ENUM('ACCESSED','COMPLETED','IN_PROGRESS') NOT NULL DEFAULT 'ACCESSED',
    duration_seconds INT
);

-- Assessment Service DB
CREATE DATABASE IF NOT EXISTS educonnect_assessment;
USE educonnect_assessment;

CREATE TABLE IF NOT EXISTS assessments (
    assessment_id  BIGINT AUTO_INCREMENT PRIMARY KEY,
    course_id      BIGINT NOT NULL,
    title          VARCHAR(255) NOT NULL,
    type           ENUM('ASSIGNMENT','EXAM','QUIZ','PROJECT') NOT NULL,
    due_date       DATE,
    total_marks    INT,
    passing_marks  INT,
    created_by     BIGINT,
    description    TEXT,
    status         ENUM('DRAFT','ACTIVE','CLOSED','ARCHIVED') NOT NULL DEFAULT 'ACTIVE',
    created_at     DATETIME,
    updated_at     DATETIME
);

CREATE TABLE IF NOT EXISTS submissions (
    submission_id   BIGINT AUTO_INCREMENT PRIMARY KEY,
    assessment_id   BIGINT NOT NULL,
    student_id      BIGINT NOT NULL,
    file_uri        VARCHAR(500),
    remarks         TEXT,
    marks_obtained  INT,
    graded_by       BIGINT,
    status          ENUM('SUBMITTED','GRADED','RETURNED','LATE') NOT NULL DEFAULT 'SUBMITTED',
    submitted_date  DATETIME,
    updated_at      DATETIME
);

CREATE TABLE IF NOT EXISTS progress (
    progress_id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id             BIGINT NOT NULL,
    course_id              BIGINT NOT NULL,
    metrics_json           TEXT,
    completion_percentage  DOUBLE,
    total_assessments      INT,
    assessments_passed     INT,
    assessments_failed     INT,
    average_score          DOUBLE,
    status                 ENUM('IN_PROGRESS','COMPLETED','DROPPED') NOT NULL DEFAULT 'IN_PROGRESS',
    created_at             DATETIME,
    updated_at             DATETIME
);

-- Compliance Service DB
CREATE DATABASE IF NOT EXISTS educonnect_compliance;
USE educonnect_compliance;

CREATE TABLE IF NOT EXISTS compliance_records (
    compliance_id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    entity_id          BIGINT NOT NULL,
    type               ENUM('COURSE','ASSESSMENT','PROGRAM','CONTENT','USER') NOT NULL,
    result             ENUM('COMPLIANT','NON_COMPLIANT','PARTIALLY_COMPLIANT','UNDER_REVIEW') NOT NULL,
    notes              TEXT,
    reviewed_by        BIGINT,
    policy_reference   VARCHAR(255),
    status             ENUM('PENDING','REVIEWED','CLOSED','ESCALATED') NOT NULL DEFAULT 'PENDING',
    created_date       DATETIME,
    updated_at         DATETIME,
    review_date        DATETIME
);

CREATE TABLE IF NOT EXISTS audits (
    audit_id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    officer_id       BIGINT NOT NULL,
    scope            VARCHAR(500) NOT NULL,
    findings         TEXT,
    recommendations  TEXT,
    audit_type       ENUM('INTERNAL','EXTERNAL','COMPLIANCE','PERFORMANCE','FINANCIAL') NOT NULL,
    status           ENUM('PLANNED','IN_PROGRESS','COMPLETED','CANCELLED','ESCALATED') NOT NULL DEFAULT 'PLANNED',
    scheduled_date   DATETIME,
    completed_date   DATETIME,
    created_at       DATETIME,
    updated_at       DATETIME
);

-- ============================================================
-- Student Service DB (Module 2)
-- ============================================================
CREATE DATABASE IF NOT EXISTS educonnect_student;
USE educonnect_student;

CREATE TABLE IF NOT EXISTS students (
    student_id  BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(255) NOT NULL,
    dob         DATE NOT NULL,
    gender      ENUM('MALE','FEMALE','OTHER'),
    address     TEXT,
    email       VARCHAR(255),
    phone       VARCHAR(20),
    user_id     BIGINT,
    status      ENUM('ACTIVE','INACTIVE','SUSPENDED','GRADUATED') NOT NULL DEFAULT 'ACTIVE',
    created_at  DATETIME,
    updated_at  DATETIME
);

CREATE TABLE IF NOT EXISTS student_documents (
    document_id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id           BIGINT NOT NULL,
    doc_type             ENUM('ID_PROOF','TRANSCRIPT','CERTIFICATE','PHOTO','OTHER') NOT NULL,
    file_uri             VARCHAR(500) NOT NULL,
    uploaded_date        DATETIME,
    verification_status  ENUM('PENDING','VERIFIED','REJECTED') NOT NULL DEFAULT 'PENDING',
    verified_by          BIGINT,
    remarks              TEXT
);

-- ============================================================
-- Course Service DB (Module 3)
-- ============================================================
CREATE DATABASE IF NOT EXISTS educonnect_course;
USE educonnect_course;

CREATE TABLE IF NOT EXISTS courses (
    course_id     BIGINT AUTO_INCREMENT PRIMARY KEY,
    title         VARCHAR(255) NOT NULL,
    description   TEXT,
    teacher_id    BIGINT NOT NULL,
    start_date    DATE,
    end_date      DATE,
    category      VARCHAR(100),
    max_students  INT,
    credit_hours  INT,
    status        ENUM('DRAFT','ACTIVE','CLOSED','ARCHIVED') NOT NULL DEFAULT 'ACTIVE',
    created_at    DATETIME,
    updated_at    DATETIME
);

CREATE TABLE IF NOT EXISTS curriculums (
    curriculum_id  BIGINT AUTO_INCREMENT PRIMARY KEY,
    course_id      BIGINT NOT NULL,
    topics_json    TEXT NOT NULL,
    description    TEXT,
    status         ENUM('DRAFT','ACTIVE','ARCHIVED') NOT NULL DEFAULT 'ACTIVE',
    created_at     DATETIME,
    updated_at     DATETIME
);

CREATE TABLE IF NOT EXISTS enrollments (
    enrollment_id   BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id      BIGINT NOT NULL,
    course_id       BIGINT NOT NULL,
    status          ENUM('ENROLLED','COMPLETED','DROPPED','SUSPENDED') NOT NULL DEFAULT 'ENROLLED',
    enrolled_date   DATETIME,
    updated_at      DATETIME,
    completed_date  DATETIME,
    remarks         TEXT
);

-- ============================================================
-- Reporting Service DB (Module 7)
-- ============================================================
CREATE DATABASE IF NOT EXISTS educonnect_reporting;
USE educonnect_reporting;

CREATE TABLE IF NOT EXISTS reports (
    report_id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    scope           ENUM('COURSE','ASSESSMENT','PROGRAM','COMPLIANCE','STUDENT','CONTENT','OVERALL') NOT NULL,
    metrics         TEXT NOT NULL,
    title           VARCHAR(255),
    description     TEXT,
    generated_by    BIGINT,
    status          ENUM('GENERATED','ARCHIVED','DRAFT') NOT NULL DEFAULT 'GENERATED',
    reference_id    BIGINT,
    generated_date  DATETIME
);

-- ============================================================
-- Notification Service DB (Module 8)
-- ============================================================
CREATE DATABASE IF NOT EXISTS educonnect_notification;
USE educonnect_notification;

CREATE TABLE IF NOT EXISTS notifications (
    notification_id   BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id           BIGINT NOT NULL,
    entity_id         BIGINT,
    message           TEXT NOT NULL,
    title             VARCHAR(255),
    category          ENUM('COURSE','ASSESSMENT','PROGRAM','COMPLIANCE','ENROLLMENT','CONTENT','GENERAL') NOT NULL,
    status            ENUM('UNREAD','READ','ARCHIVED') NOT NULL DEFAULT 'UNREAD',
    delivery_channel  ENUM('IN_APP','EMAIL','SMS','PUSH') NOT NULL DEFAULT 'IN_APP',
    read_at           DATETIME,
    created_date      DATETIME,
    updated_at        DATETIME
);
