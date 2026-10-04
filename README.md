# GroupLedger

GroupLedger is a Jakarta EE web application for fair group project assessment. Student groups plan their work and log contributions, group leaders review them, and lecturers get an evidence-based view of each member's work.

**Status:** in development (course project, Dynamic Web Programming & JEE).

## Tech stack
- **Language / platform:** Java 17+, Jakarta EE 10
- **Web tier:** Servlets (controllers), JSP with EL/JSTL (views)
- **Data tier:** JDBC with the DAO pattern, MySQL
- **Server:** WildFly
- **Build:** Maven

## Features
**Working**
- Project setup and deployment to WildFly
- Database connection (`DBUtil`) and a test page
- Created `PasswordUtil` the password hashing setup
  which creates different hashes for the same plain text password
- Created the UserDao which is a class responsible for talking to the database for a specific type of data(User Data) finding a user by email

**Planned MVP(Version 1)**
- Role-based login (student, lecturer, admin) with a security Filter
- Groups, tasks and dependencies
- Critical path schedule and Gantt view
- Contribution logging with leader approval
- Lecturer dashboard

## Run it locally
1. Start MySQL (XAMPP) and run `sql/schema.sql`.
2. Start WildFly with `bin\standalone.bat`.
3. Build: `mvn clean package`
4. Deploy: `mvn wildfly:deploy`, or copy `target/groupledger.war` into WildFly's `standalone/deployments`.
5. Open `http://localhost:8080/groupledger/dbhello`.

## Project structure
- `servlet/` controllers
- `service/` business logic
- `dao/` database access
- `model/` data classes
- `filter/` access control
- `webapp/WEB-INF/views/` JSP pages
