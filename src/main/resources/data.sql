INSERT INTO dept_entity (dept_id, dept_name, dept_desc, dept_head)
VALUES
    (1, 'ADMIN', 'Administration Department', NULL),
    (2, 'HR', 'Human Resources Department', NULL),
    (3, 'TECHNICAL', 'Technical Department', NULL),
    (4, 'FINANCIAL', 'Finance Department', NULL),
    (5, 'MARKETING', 'Marketing Department', NULL),
    (6, 'MANAGING', 'Management Department', NULL),
    (7, 'UNASSIGNED', 'Unassigned Group', NULL);

--
-- INSERT INTO user_entity (user_id, username, email, password, current_dept, created_at)
-- VALUES
--     (1, 'admin1', 'admin1@test.com', 'pass', 1, now()),
--     (2, 'hr1', 'hr1@test.com', 'pass', 2, now()),
--     (3, 'sde1', 'sde1@test.com', 'pass', 3, now()),
--     (4, 'sde2', 'sde2@test.com', 'pass', 3, now()),
--     (5, 'finance1', 'finance1@test.com', 'pass', 4, now()),
--     (6, 'manager1', 'manager1@test.com', 'pass', 6, now());
--
--
-- INSERT INTO user_entity_roles (user_entity_user_id, roles)
-- VALUES
--     (1, 'ADMIN'),
--     (2, 'HR'),
--     (3, 'SDE'),
--     (4, 'SDE'),
--     (5, 'ADMIN'),
--     (6, 'ADMIN');
--
--
-- UPDATE dept_entity SET dept_head = 1 WHERE dept_id = 1; -- ADMIN
-- UPDATE dept_entity SET dept_head = 2 WHERE dept_id = 2; -- HR
-- UPDATE dept_entity SET dept_head = 3 WHERE dept_id = 3; -- TECH
-- UPDATE dept_entity SET dept_head = 5 WHERE dept_id = 4; -- FINANCE
-- UPDATE dept_entity SET dept_head = 6 WHERE dept_id = 6; -- MANAGING
--
--
-- INSERT INTO hr_entity (hr_id, salary)
-- VALUES
--     (2, 80000);
--
--
-- INSERT INTO sde_entity (tech_id)
-- VALUES
--     (3),
--     (4);
--
-- INSERT INTO sde_entity_skills (sde_entity_tech_id, skills)
-- VALUES
--     (3, 'Java'),
--     (3, 'Spring Boot'),
--     (3, 'PostgreSQL'),
--     (4, 'Angular'),
--     (4, 'TypeScript'),
--     (4, 'Docker');
--
--
-- INSERT INTO project_entity (project_id, project_name, project_desc, project_lead_by, created_at)
-- VALUES
--     (1, 'HRMS System', 'Human Resource Management System', 3, now()),
--     (2, 'Leave Tracker', 'Employee Leave Management System', 4, now());
--
--
-- INSERT INTO project_sde_tbl (prj_id, sde_id)
-- VALUES
--     (1, 3),
--     (1, 4),
--     (2, 4);
--
-- INSERT INTO leave_application_entity
-- (leave_id, user_id, reason, type, from_date, to_date, created_at)
-- VALUES
--     (1, 3, 'Medical leave', 'LEAVE', '2026-02-01', '2026-02-03', now()),
--     (2, 4, 'Work from home for personal work', 'WFH', '2026-02-05', '2026-02-05', now()),
--     (3, 2, 'Family emergency', 'LEAVE', '2026-02-10', '2026-02-12', now());
--
--
-- SELECT setval('dept_entity_dept_id_seq', (SELECT MAX(dept_id) FROM dept_entity));
-- SELECT setval('user_entity_user_id_seq', (SELECT MAX(user_id) FROM user_entity));
-- SELECT setval('project_entity_project_id_seq', (SELECT MAX(project_id) FROM project_entity));
-- SELECT setval('leave_application_entity_leave_id_seq', (SELECT MAX(leave_id) FROM leave_application_entity));
--
--
