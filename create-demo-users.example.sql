-- Copy to create-demo-users.local.sql, replace both passwords and run locally ONLY.
-- Do not commit the .local.sql file.
connect 'jdbc:derby:dentalclinic_db;user=app;password=app';
INSERT INTO USERS (USERNAME, PASSWORD_HASH, ROLE) VALUES ('demo_admin', 'REPLACE_WITH_LOCAL_PASSWORD_1', 'Admin');
INSERT INTO USERS (USERNAME, PASSWORD_HASH, ROLE) VALUES ('demo_reception', 'REPLACE_WITH_LOCAL_PASSWORD_2', 'Receptionist');
disconnect;
exit;
