COURSE REGISTRATION SYSTEM - SPRING BOOT

This project is based on your old CourseRegistrationSystem and follows the com.mvc package style from EMSBoot.

REQUIREMENTS
- Java 17
- Eclipse with Spring Tools (or Maven support)
- MySQL Server

1. DATABASE
The application uses database name: cr
The application.properties file creates the database if it does not exist.
If you already have the old database, keep it and back it up first.

2. MYSQL PASSWORD
Open src/main/resources/application.properties and replace:
CHANGE_THIS_TO_YOUR_MYSQL_PASSWORD
with your own local MySQL root password.

3. ADMIN ACCOUNT
Admin login checks the existing admins table. Ensure it contains a valid row:
INSERT INTO admins (admin_name, username, password)
VALUES ('Administrator', 'admin', 'your_password');
Run this only if the admins table has no admin account. If the row already exists, do not insert it again.
This starter keeps legacy plain-text password comparison for compatibility with the old project. It is not production-secure; add password hashing and Spring Security before deployment.

4. ECLIPSE
- Extract CourseRegistrationSpringBoot.zip.
- In Eclipse choose File > Import > Existing Maven Projects.
- Browse to the extracted CourseRegistrationSpringBoot folder.
- Select the pom.xml project and click Finish.
- Right-click the project > Maven > Update Project.
- Right-click CourseRegistrationApplication.java > Run As > Spring Boot App (or Java Application).
- Open http://localhost:8080/

5. FEATURES
Student registration/login, browse courses, enroll, view/cancel own registrations.
Admin login, dashboard, add/edit/delete courses, manage students, view/delete registrations.
A course with registrations cannot be deleted until those registrations are removed.

NOTE
Hibernate uses ddl-auto=update. Back up your old database before first run. Check the actual table and column names if your local database differs.
