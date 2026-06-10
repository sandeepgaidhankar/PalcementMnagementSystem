# Placement Management System

## Overview

Placement Management System is a Java-based console application developed using Java, JDBC, and MySQL. The system helps manage students, companies, placement applications, and recruitment status in an organized manner.

## Features

### Student Management

* Register Student
* View Students

### Company Management

* Add Company
* View Companies

### Placement Application Management

* Apply for Company
* View Applications
* Update Application Status

### Application Status Tracking

* Applied
* Shortlisted
* Selected
* Rejected

## Technologies Used

* Java
* JDBC
* MySQL
* VS Code
* Git & GitHub

## Database Design

### Students Table

* student_id
* name
* department
* cgpa
* email

### Companies Table

* company_id
* company_name
* role
* package_lpa

### Applications Table

* application_id
* student_id
* company_id
* status

## Project Architecture

This project follows the DAO (Data Access Object) Design Pattern:

* DBUtil.java
* StudentDAO.java
* CompanyDAO.java
* ApplicationDAO.java
* Main.java

## Learning Outcomes

* JDBC Connectivity
* MySQL Database Operations
* CRUD Operations
* SQL JOIN Queries
* Foreign Key Relationships
* DAO Design Pattern
* Git and GitHub Version Control

## Future Enhancements

* Student Login System
* Company Login System
* Placement Eligibility Check
* Placement Statistics Dashboard
* Java Swing GUI

## Author

Sandeep Gayadhankar

GitHub: https://github.com/sandeepgaidhankar
