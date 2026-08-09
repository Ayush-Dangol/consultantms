# Consultant Management System

**Author:** Ayush Dangol

## Features

- **Dashboard Analytics:** View statistics such as total, active, and inactive consultants, plus a Top 5 table of consultants by experience.
- **Consultant Management:** Add, edit, and delete consultant profiles.
- **Search & Filtering:** Search the database their name or technology stack.
- **Sorting & Pagination:** Sort consultants by name, technology, or experience, with paginated results.

## Tech Stack

- **Backend:** Java, Spring Boot, Spring Data JPA, Hibernate
- **Frontend:** Thymeleaf, HTML5, Bootstrap 5
- **Database:** MySQL

## Architecture

The application follows a layered architecture:

- **Controller:** handles HTTP requests, talks to Service
- **Service:** business logic, talks to Repository
- **Repository:** Spring Data JPA interface, talks to the database
- **Entity:** Consultant, maps to the consultants table

## Prerequisites

To run this application locally, ensure you have the following installed:

- Java Development Kit (JDK) 25 or higher
- MySQL Server (8.0+)

This project uses the Maven Wrapper (mvnw.cmd / mvnw), so a separate Maven installation is not required.

## Setup and Execution Instructions

### 1. Database Configuration

Open MySQL Workbench (or your MySQL terminal) and run the provided SQL script to create the database schema:

source sql/schema.sql;

This creates the consultant_db database. Spring Boot will also auto-create/update the table on startup via spring.jpa.hibernate.ddl-auto=update, but running the script manually ensures the schema exist from the start.

### 2. Application Configuration

Open src/main/resources/application.properties and update the credentials to match your local MySQL setup:

spring.datasource.url=jdbc:mysql://localhost:3306/consultant_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

### 3. Running the Application

From the project root, run:

.\mvnw.cmd spring-boot:run

Then open your browser to: http://localhost:8080

### 4. Running the Unit Tests

.\mvnw.cmd test

## Bonus Features Implemented

- **Pagination & Sorting:** The consultants list supports paged results and clickable column-header sorting (Name, Technology, Experience), built with Spring Data JPA's Pageable and Sort.
- **Unit Tests:** ConsultantServiceTest covers the service layer's save, delete, and not-found logic using JUnit 5 and Mockito.

## Screenshots

### Dashboard

![Dashboard](screenshots/dashboard.png)

### Add Consultant

![Add Consultant](screenshots/add-modal.png)

### Consultants List

![Consultants List](screenshots/consultants.png)

### Edit Consultant

![Edit Consultant](screenshots/edit.png)

### Delete Confirmation

![Delete Confirmation](screenshots/delete.png)

### Pagination (Page-2)

![Pagination (Page-2)](<screenshots/pagination(page-2).png>)

### Sorting (By Experience)

![Sorting (Experience)](<screenshots/sorting(experience).png>)

### Search

![Search](screenshots/search.png)
