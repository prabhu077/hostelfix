USE hostelfix;
INSERT INTO technicians (name, specialization, phone) VALUES
('Ramesh','PLUMBING','9000000001'),('Suresh','ELECTRICAL','9000000002'),
('Anitha','CLEANING','9000000003'),('Vijay','INTERNET','9000000004');
INSERT INTO complaints (student_name, room_no, category, description, priority, status, created_at) VALUES
('Arun','A-101','PLUMBING','Bathroom tap leaking','HIGH','PENDING',NOW()),
('Divya','B-204','ELECTRICAL','Fan not working','MEDIUM','PENDING',NOW()),
('Karthik','A-110','INTERNET','Wi-Fi very slow','LOW','PENDING',NOW());
