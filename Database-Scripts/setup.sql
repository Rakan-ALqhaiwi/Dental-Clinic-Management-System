connect 'jdbc:derby:dentalclinic_db;create=true;user=app;password=app';
run '../Database-Scripts/01-schema.sql';
run '../Database-Scripts/02-sample.sql';
select count(*) as DEMO_PATIENTS from patients;
disconnect;
exit;
