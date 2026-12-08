# Student Management System
Project Overview
The Student Management System is a Java desktop application designed to manage student information, academic departments, instructors, courses, enrollments, and grades through a relational database.
The application uses Java Swing to provide a graphical user interface and JDBC (Java Database Connectivity) to communicate with a MySQL database. It follows a three-tier architecture consisting of a presentation layer, application layer, and data layer.
The system allows administrators and instructors to manage student records, maintain course information, enroll students in courses, and track academic performance.

Technology Stack
The project uses the following technologies and tools:
Java : Main application programming language 
Java Swing : Graphical user interface 
JDBC : Communication between Java and MySQL 
MySQL : Relational database management system 
MySQL Connector/J : JDBC driver for MySQL 
Eclipse IDE : Java development environment 
MySQL Workbench : Database administration and SQL execution 

Package Descriptions
- config: Contains the database connection configuration used by the application.
- model: Contains Java classes representing the database entities.
- dao: Contains Data Access Object classes that execute SQL statements through JDBC.
- service: Contains application logic, validation, and business rules.
- ui: Contains the Swing graphical interface and its management panels.
- lib: Contains the MySQL JDBC driver.
- sql: Contains the database schema and sample-data scripts.

4. Dependencies and Required Software
The following software must be installed before running the application:
### Java Development Kit (JDK)
A compatible JDK is required to compile and execute the Java application. The JDK configured for the Eclipse project should be used.
### Eclipse IDE
Eclipse is used to open, compile, and run the Java project.
### MySQL Server
MySQL Server must be installed and running locally. The application connects to the MySQL database using the default local connection settings.
### MySQL Workbench
MySQL Workbench is recommended for executing SQL scripts, viewing database records, and verifying changes made through the Java application.
### MySQL Connector/J
MySQL Connector/J is the JDBC driver required for Java to communicate with MySQL.
The driver can be downloaded from:
https://dev.mysql.com/downloads/connector/j/
(Download the Platform Independent ZIP Archive)

In Eclipse, add the JAR to the project build path:
1. Right-click the project.
2. Select Build Path → Configure Build Path**.
3. Select the Libraries tab.
4. Select Classpath → Add JARs.
5. Select the Connector/J JAR inside the lib folder.
6. Click Apply and Close**.

Database Setup
The application uses a MySQL database named `StudentManagement`.
The database contains six tables:

Students - Stores student names, email addresses, and phone numbers. 
Departments - Stores academic department information. 
Instructors - Stores instructor information and department assignments. 
Courses - Stores course information, assigned instructors, departments, capacity, and availability. 
Enrollments -  Connects students to courses and records the academic term and enrollment date. 
Grades  - Stores percentage-based grades associated with student enrollments. 

Step 1: Start MySQL Server
Ensure that the local MySQL Server service is running.
The application uses the following default database connection settings:
Host - localhost 
Port - 3306 
Database - StudentManagement 
Username - root 
Password - Configured locally through an environment variable 
These settings can be modified in `DatabaseConnection.java` if the MySQL installation uses a different username, port, or database name.
Step 2: Create the Database Schema
The `sql/schema.sql` file contains the SQL statements required to create the StudentManagement database and its six tables.
Using MySQL Workbench:
1. Open MySQL Workbench.
2. Connect to the local MySQL Server.
3. Select **File → Open SQL Script**.
4. Navigate to the project's `sql` directory.
5. Open `schema.sql`.
6. Execute the script using the lightning bolt button.

This creates the database, tables, primary keys, foreign keys, and database constraints.
Note: The provided schema script is intended for initial setup or resetting the development database. It drops and recreates the project tables, so executing it again can erase existing records.

Step 3: Insert Sample Data
After executing `schema.sql`, execute `seed.sql`.
The `seed.sql` file inserts sample records into all six tables.

Execute `seed.sql` only once after creating the schema. Running it repeatedly without resetting the database may cause duplicate-key errors.
### Alternative: Execute SQL Scripts Through Terminal

### Configure DB_PASSWORD in Eclipse

The MySQL password must be configured locally in Eclipse.

1. Open Eclipse.
2. Select Run → Run Configurations.
3. Select the Java Application configuration for `Main`.
4. Open the Environment tab.
5. Click New.
6. Set the name to `DB_PASSWORD`.
7. Enter the actual MySQL password as the value.
8. Click Apply, then Run.

This allows the application to retrieve the password through `System.getenv("DB_PASSWORD")`.

Running the Application
After the database has been created, populated, and configured, the application can be launched through Eclipse.
1. Open Eclipse.
2. Import or open the `StudentManagementSystem` project.
3. Verify that MySQL Connector/J is included in the project's build path.
4. Ensure MySQL Server is running.
5. Verify that the `DB_PASSWORD` environment variable is configured in the run configuration.
6. Locate `Main.java` inside the `studentmanagement` package.
7. Right-click `Main.java`.
8. Select Run As → Java Application.

The Student Management System graphical interface should open.


Additional Notes
The project is designed as a local Java desktop application. MySQL Server must remain available while the application is running.
The SQL scripts are included separately so that the database can be recreated and populated without requiring the Java application to generate its own tables.

For Eclipse, the project's actual filesystem location can be found by right-clicking the project, selecting **Properties → Resource**, and checking the **Location** field.

This project demonstrates the implementation of a relational database application using Java, JDBC, MySQL, and a three-tier architecture.
