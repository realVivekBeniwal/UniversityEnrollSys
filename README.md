University Enrollment System

A Java-based University Enrollment System that manages students and course enrollments using OOP principles, JDBC, JUnit 5, Log4j2, JaCoCo, and SonarQube.
The project simulates real-world CRUD operations with database integration and quality analysis.

Features

Add students with age validation

Enroll students into courses with capacity validation

View all students with their enrolled courses

Delete students (with cascade delete of enrollments)

Custom exceptions for invalid age and full courses

JDBC-based persistence using MySQL

Logging using Log4j2

Unit testing with JUnit 5

Code coverage using JaCoCo

Static code analysis using SonarQube

Security vulnerability detection (Mend / Sonar)

Tech Stack

Java 17

Maven

MySQL

JDBC

JUnit 5

Log4j2

JaCoCo

SonarQube

Project Structure
UniversityEnrollSys
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── org.example
│   │   │       ├── Person.java
│   │   │       ├── Student.java
│   │   │       ├── Course.java
│   │   │       ├── StudentDAO.java
│   │   │       ├── DBUtil.java
│   │   │       ├── InvalidAgeException.java
│   │   │       ├── CourseFullException.java
│   │   │       └── UniversityEnrollmentApp.java
│   │   └── resources
│   │       └── log4j2.xml
│   │
│   └── test
│       └── java
│           ├── StudentTest.java
│           ├── StudentDAOTest.java
│           ├── CourseTest.java
│           └── DBUtilTest.java
│
├── pom.xml
└── README.md

Database Setup
Create Database
CREATE DATABASE university;
USE university;

Create Tables
CREATE TABLE students (
student_id INT PRIMARY KEY,
name VARCHAR(100),
age INT CHECK(age>=18)
);

CREATE TABLE courses (
course_name VARCHAR(100) PRIMARY KEY,
capacity INT
);

CREATE TABLE enrollments (
student_id INT,
course_name VARCHAR(100),
FOREIGN KEY(student_id) REFERENCES students(student_id) ON DELETE CASCADE,
FOREIGN KEY(course_name) REFERENCES courses(course_name)
);

Insert Courses
INSERT INTO courses VALUES
('Mathematics',2),
('Physics',2),
('Chemistry',1);

Maven Dependencies

Key dependencies used:

JUnit 5

Log4j2

MySQL Connector J

JaCoCo

Sonar Maven Plugin

All dependencies are defined in pom.xml.

How to Run the Application
Main Executable Class
UniversityEnrollmentApp

Run Using IDE

Right click UniversityEnrollmentApp

Run as Java Application

Run Using Terminal
mvn clean compile
java -cp target/classes org.example.UniversityEnrollmentApp

Input Commands
First Input
Enter number of operations


Example:

5

Commands
ADD Alice 20 101
ENROLL 101 Mathematics
VIEW_ALL
DELETE 101

Supported Commands
Command	Description
ADD name age id	Adds a student
ENROLL id course	Enrolls student into course
VIEW_ALL	Displays all students with courses
DELETE id	Deletes a student
Logging

Implemented using Log4j2

Logs application flow, database operations, and warnings

Configured via log4j2.xml

Running Tests
mvn clean test


JUnit 5 tests cover:

Student logic

DAO CRUD operations

Enrollment logic

Exception handling

Database connectivity

Code Coverage (JaCoCo)
mvn clean verify


Coverage report generated at:

target/site/jacoco/index.html

SonarQube Analysis
Start SonarQube (local)
http://localhost:9000

Run Analysis
mvn clean verify sonar:sonar \
-Dsonar.projectKey=UniversityEnrollSys \
-Dsonar.projectName=UniversityEnrollSys \
-Dsonar.host.url=http://localhost:9000 \
-Dsonar.token=YOUR_TOKEN

Quality Metrics

Code Coverage: ~80%+

Bugs: 0

Code Smells: Minimal

Security Rating: A

Reliability Rating: A

Common Issues
MySQL Driver Error
No suitable driver found


Fix:

Ensure mysql-connector-j dependency exists

Ensure MySQL is running

Check DB credentials in DBUtil

Future Enhancements

REST API using Spring Boot

UI using React

Authentication and Authorization

Pagination and search

Docker support
