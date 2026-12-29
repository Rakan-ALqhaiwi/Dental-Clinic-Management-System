# Dental Clinic Management System

A Java desktop application developed as an academic project to model common dental-clinic workflows. The project demonstrates object-oriented programming, Swing UI development and relational database operations using JDBC.

## Features
- Admin and receptionist sign-in and role-based menus
- Patient, doctor and service management
- Appointment scheduling, calendar and appointment-service associations
- Billing, invoice totals and payment status
- Reports and analytics

## Technology
Java 17+, Swing, Apache Derby (embedded), JDBC, Apache NetBeans/Ant.

## Project structure

| Folder | Purpose |
| --- | --- |
| `DentalClinicMS/src/` | Java source, NetBeans form definitions and UI icons |
| `DentalClinicMS/nbproject/` | NetBeans project configuration |
| `DentalClinicMS/lib/` | Original Apache Derby dependencies |
| `Database-Scripts/` | Database schema, synthetic sample fixtures and local account setup |

## Run locally

1. Install JDK 17 or newer and Apache NetBeans.
2. Open the inner `DentalClinicMS` folder as a project in NetBeans.
3. From a terminal inside that inner folder, initialize a fresh database:

   ```sh
   java -Dij.encoding=UTF-8 -cp "lib/*" org.apache.derby.tools.ij ../Database-Scripts/setup.sql
   ```

4. Copy `Database-Scripts/create-demo-users.example.sql` to `Database-Scripts/create-demo-users.local.sql`. Replace the two password placeholders with unique, local-only test passwords. Do not commit the local copy.
5. From the same terminal directory, create the local test accounts:

   ```sh
   java -Dij.encoding=UTF-8 -cp "lib/*" org.apache.derby.tools.ij ../Database-Scripts/create-demo-users.local.sql
   ```

6. In NetBeans, Clean and Build, then Run Project. Sign in with `demo_admin` or `demo_reception` and the corresponding local password.

Only initialize an empty database once. The application expects the working directory to be the inner NetBeans project folder; do not run multiple Derby instances against one database.

## Scope and limitations

This is a classroom application, not a clinical production system. The original authentication implementation stores passwords as plaintext and requires security improvements before deployment. Do not use real patient data. The portfolio copy includes source code, anonymized synthetic records and local setup instructions, but excludes the original database, executable, bundled runtime and original demonstration credentials.

Third-party Apache Derby dependencies retain their original license and notice information. The original coursework source is provided for portfolio review; no additional license is granted here.
