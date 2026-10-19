-- reset-demo.sql: puts Group 1 back to the starting demo state
SET @s3 = (SELECT id FROM users WHERE email = 'student3@test.com');

DELETE FROM assignment_submissions WHERE group_id = 1;
DELETE FROM task_submissions WHERE task_id IN (SELECT id FROM tasks WHERE group_id = 1);
DELETE FROM tasks WHERE group_id = 1
  AND name NOT IN ('Database design','Login system','Dashboard UI','Testing','Documentation');

UPDATE project_groups SET status = 'IN_PROGRESS', feedback = NULL WHERE id = 1;
UPDATE tasks SET status = 'COMPLETED' WHERE group_id = 1 AND name IN ('Database design','Login system');
UPDATE tasks SET status = 'PENDING_LEADER_APPROVAL' WHERE group_id = 1 AND name = 'Dashboard UI';
UPDATE tasks SET status = 'IN_PROGRESS' WHERE group_id = 1 AND name = 'Testing';
UPDATE tasks SET status = 'PENDING' WHERE group_id = 1 AND name = 'Documentation';

SET @t = (SELECT id FROM tasks WHERE group_id = 1 AND name = 'Dashboard UI' LIMIT 1);
INSERT INTO task_submissions (task_id, student_id, description, evidence_link)
VALUES (@t, @s3, 'Built the student and lecturer dashboard pages.', 'https://github.com/example/ui');