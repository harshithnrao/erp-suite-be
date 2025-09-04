INSERT INTO public.department (id, account_head, created_at, created_by, deleted_at, department_head, description, established_date, modified_by, name, status, updated_at, valid_from, valid_till, version)
VALUES
(17, 'Ajay Kumar', '2024-01-01 08:00:00', 'admin', NULL, 'Ajay Kumar', 'Software development department focused on backend services and API development.', '2020-01-01 00:00:00', NULL, 'Backend Development', 'Active', NULL, '2024-01-01 00:00:00', NULL, 1),

(18, 'Bina Sharma', '2024-01-02 09:00:00', 'admin', NULL, 'Bina Sharma', 'Department responsible for managing product lifecycle and strategies.', '2019-06-15 00:00:00', NULL, 'Product Management', 'Active', NULL, '2024-01-02 00:00:00', NULL, 1),

(19, 'Chandan Singh', '2024-01-03 10:00:00', 'admin', NULL, 'Chandan Singh', 'Handles human resources and recruitment processes within the organization.', '2018-03-10 00:00:00', NULL, 'Human Resources', 'Active', NULL, '2024-01-03 00:00:00', NULL, 1),

(20, 'Deepa Rani', '2024-01-04 11:00:00', 'admin', NULL, 'Deepa Rani', 'Adept at analyzing business processes and providing solutions to improve productivity.', '2021-05-20 00:00:00', NULL, 'Business Analysis', 'Active', NULL, '2024-01-04 00:00:00', NULL, 1),

(21, 'Ekta Mishra', '2024-01-05 12:00:00', 'admin', NULL, 'Ekta Mishra', 'Responsible for overseeing marketing strategy, campaigns, and brand development.', '2020-11-11 00:00:00', NULL, 'Marketing', 'Active', NULL, '2024-01-05 00:00:00', NULL, 1),

(22, 'Firoz Ali', '2024-01-06 13:00:00', 'admin', NULL, 'Firoz Ali', 'Specializes in managing data, performing data analysis, and machine learning model building.', '2022-02-25 00:00:00', NULL, 'Data Science', 'Active', NULL, '2024-01-06 00:00:00', NULL, 1),

(23, 'Geeta Rai', '2024-01-07 14:00:00', 'admin', NULL, 'Geeta Rai', 'Sales team that focuses on customer engagement, retention, and revenue growth.', '2021-09-15 00:00:00', NULL, 'Sales', 'Active', NULL, '2024-01-07 00:00:00', NULL, 1),

(24, 'Harish Gupta', '2024-01-08 15:00:00', 'admin', NULL, 'Harish Gupta', 'Department managing financial analysis, reports, and budgeting for the organization.', '2017-04-20 00:00:00', NULL, 'Finance', 'Active', NULL, '2024-01-08 00:00:00', NULL, 1),

(25, 'Isha Patel', '2024-01-09 16:00:00', 'admin', NULL, 'Isha Patel', 'Develops and maintains software systems, focusing on web and mobile applications.', '2021-12-10 00:00:00', NULL, 'Software Development', 'Active', NULL, '2024-01-09 00:00:00', NULL, 1),

(26, 'Jayesh Sharma', '2024-01-10 17:00:00', 'admin', NULL, 'Jayesh Sharma', 'Leads a team of developers working on large-scale enterprise applications and systems.', '2019-07-30 00:00:00', NULL, 'Engineering', 'Active', NULL, '2024-01-10 00:00:00', NULL, 1),

(27, 'Ajay Kumar', '2024-01-11 18:00:00', 'admin', NULL, 'Ajay Kumar', 'Focuses on IT infrastructure management, system operations, and network security.', '2018-09-05 00:00:00', NULL, 'Infrastructure', 'Active', NULL, '2024-01-11 00:00:00', NULL, 1);


INSERT INTO public.employee (id, created_at, created_by, deleted_at, email, hire_date, job_title, modified_by, name, password, phone_number, status, updated_at, valid_from, valid_till, version, department_id)
VALUES
(1, '2024-01-10 08:30:00', 'admin', NULL, 'ajay.kumar@example.com', '2024-01-01 09:00:00', 'Software Engineer', NULL, 'Ajay Kumar', 'abc123', '9876543210', 'Active', NULL, '2024-01-01 00:00:00', NULL, 1, 17),

(2, '2024-01-12 10:15:00', 'admin', NULL, 'bina.sharma@example.com', '2024-01-05 09:30:00', 'Product Manager', NULL, 'Bina Sharma', 'abc123', '9887654321', 'Active', NULL, '2024-01-05 00:00:00', NULL, 1, 18),

(3, '2024-01-14 11:45:00', 'admin', NULL, 'chandan.singh@example.com', '2024-01-07 10:00:00', 'HR Manager', NULL, 'Chandan Singh', 'abc123', '9998765432', 'Active', NULL, '2024-01-07 00:00:00', NULL, 1, 19),

(4, '2024-01-16 14:00:00', 'admin', NULL, 'deepa.rani@example.com', '2024-01-08 11:00:00', 'Business Analyst', NULL, 'Deepa Rani', 'abc123', '9009876543', 'Active', NULL, '2024-01-08 00:00:00', NULL, 1, 20),

(5, '2024-01-18 09:00:00', 'admin', NULL, 'ekta.mishra@example.com', '2024-01-10 08:45:00', 'Marketing Manager', NULL, 'Ekta Mishra', 'abc123', '9001122334', 'Active', NULL, '2024-01-10 00:00:00', NULL, 1, 21),

(6, '2024-01-20 13:30:00', 'admin', NULL, 'firoz.ali@example.com', '2024-01-12 09:15:00', 'Data Scientist', NULL, 'Firoz Ali', 'abc123', '9002233445', 'Active', NULL, '2024-01-12 00:00:00', NULL, 1, 22),

(7, '2024-01-22 10:00:00', 'admin', NULL, 'geeta.rai@example.com', '2024-01-15 08:30:00', 'Sales Manager', NULL, 'Geeta Rai', 'abc123', '9012345678', 'Active', NULL, '2024-01-15 00:00:00', NULL, 1, 23),

(8, '2024-01-24 11:00:00', 'admin', NULL, 'harish.gupta@example.com', '2024-01-18 07:45:00', 'Finance Analyst', NULL, 'Harish Gupta', 'abc123', '9023456789', 'Active', NULL, '2024-01-18 00:00:00', NULL, 1, 17),

(9, '2024-01-26 14:00:00', 'admin', NULL, 'isha.patel@example.com', '2024-01-20 08:15:00', 'Software Developer', NULL, 'Isha Patel', 'abc123', '9034567890', 'Active', NULL, '2024-01-20 00:00:00', NULL, 1, 18),

(10, '2024-01-28 09:30:00', 'admin', NULL, 'jayesh.sharma@example.com', '2024-01-22 10:00:00', 'Team Lead', NULL, 'Jayesh Sharma', 'abc123', '9045678901', 'Active', NULL, '2024-01-22 00:00:00', NULL, 1, 19);
