-- ============================================================
-- EduConnect - Seed Data for educonnect_student.students
-- ============================================================

USE educonnect_student;

INSERT INTO students (name, dob, gender, address, email, phone, user_id, status, created_at, updated_at)
VALUES
('Ravi Kumar',       '2002-03-15', 'MALE',   '12 MG Road, Bangalore',         'ravi.kumar@edu.com',    '9876543201', 6,  'ACTIVE',    NOW(), NOW()),
('Priya Sharma',     '2001-07-22', 'FEMALE', '45 Anna Nagar, Chennai',         'priya.sharma@edu.com',  '9876543202', 7,  'ACTIVE',    NOW(), NOW()),
('Arjun Patel',      '2003-01-10', 'MALE',   '78 Banjara Hills, Hyderabad',    'arjun.patel@edu.com',   '9876543203', 8,  'ACTIVE',    NOW(), NOW()),
('Sneha Reddy',      '2002-11-05', 'FEMALE', '23 Koramangala, Bangalore',      'sneha.reddy@edu.com',   '9876543204', 9,  'ACTIVE',    NOW(), NOW()),
('Vikram Singh',     '2001-09-18', 'MALE',   '56 Connaught Place, Delhi',      'vikram.singh@edu.com',  '9876543205', 10, 'ACTIVE',    NOW(), NOW()),
('Abhi Nair',        '2000-01-01', 'MALE',   'Hyderabad',                      'abhi1@gmail.com',       '9873173482', 2,  'ACTIVE',    NOW(), NOW()),
('Karthik Rajan',    '2000-01-01', 'MALE',   'Chennai',                        'karthik@gmail.com',     '8555028432', 3,  'ACTIVE',    NOW(), NOW()),
('Jyothi Lakshmi',   '2000-01-01', 'FEMALE', 'Bangalore',                      'jyothi1@gmail.com',     '9765432375', 4,  'ACTIVE',    NOW(), NOW()),
('Ananya Iyer',      '2002-06-14', 'FEMALE', '10 T Nagar, Chennai',            'ananya.iyer@edu.com',   '9812345601', 11, 'ACTIVE',    NOW(), NOW()),
('Rohit Verma',      '2001-04-25', 'MALE',   '33 Sector 18, Noida',            'rohit.verma@edu.com',   '9812345602', 12, 'ACTIVE',    NOW(), NOW()),
('Divya Menon',      '2003-08-30', 'FEMALE', '7 Marine Drive, Mumbai',         'divya.menon@edu.com',   '9812345603', 13, 'ACTIVE',    NOW(), NOW()),
('Suresh Babu',      '2000-12-12', 'MALE',   '88 Jubilee Hills, Hyderabad',    'suresh.babu@edu.com',   '9812345604', 14, 'ACTIVE',    NOW(), NOW()),
('Meera Pillai',     '2002-02-28', 'FEMALE', '5 Residency Road, Bangalore',    'meera.pillai@edu.com',  '9812345605', 15, 'ACTIVE',    NOW(), NOW()),
('Aditya Joshi',     '2001-10-03', 'MALE',   '21 FC Road, Pune',               'aditya.joshi@edu.com',  '9812345606', 16, 'ACTIVE',    NOW(), NOW()),
('Kavya Nair',       '2003-05-17', 'FEMALE', '14 Indiranagar, Bangalore',      'kavya.nair@edu.com',    '9812345607', 17, 'ACTIVE',    NOW(), NOW()),
('Rahul Gupta',      '2000-07-08', 'MALE',   '62 Lajpat Nagar, Delhi',         'rahul.gupta@edu.com',   '9812345608', 18, 'ACTIVE',    NOW(), NOW()),
('Pooja Desai',      '2002-09-21', 'FEMALE', '39 CG Road, Ahmedabad',          'pooja.desai@edu.com',   '9812345609', 19, 'ACTIVE',    NOW(), NOW()),
('Nikhil Rao',       '2001-03-11', 'MALE',   '17 Whitefield, Bangalore',       'nikhil.rao@edu.com',    '9812345610', 20, 'ACTIVE',    NOW(), NOW()),
('Lakshmi Devi',     '2003-11-19', 'FEMALE', '50 Mylapore, Chennai',           'lakshmi.devi@edu.com',  '9812345611', 21, 'GRADUATED', NOW(), NOW()),
('Sanjay Mishra',    '2000-06-06', 'MALE',   '29 Hazratganj, Lucknow',         'sanjay.mishra@edu.com', '9812345612', 22, 'ACTIVE',    NOW(), NOW());
