# Farmlink‑BE

A Spring Boot backend for **Farmlink**, a platform designed to **eliminate the middleman by directly connecting buyers with farmers**.

---


## Overview

**Farmlink‑BE** is a Spring Boot backend service built to facilitate direct transactions between farmers and buyers. The goal is to empower farmers and provide fair, efficient access to fresh produce by removing unnecessary intermediaries.

---

## Features

- Manage **orders**, **items**, and **inventory** with ease.
- Utilize **JDBC** for database interaction.
- Full integration with **PostgreSQL** for data storage.
- **Maven**-based build and dependency management.
- RESTful endpoints allowing CRUD operations on core models.

---

## Technology Stack

- **Framework**: Spring Boot
- **Database**: PostgreSQL
- **Persistence**: JDBC (Spring’s `JdbcTemplate`)
- **Build Tool**: Maven
- **Language**: Java (Java 11 or higher recommended)

---

## Prerequisites

Ensure the following are installed on your local machine:

- Java 11+ (or LTS version you're using)
- Maven 3.6+
- PostgreSQL (running instance)

---

## Getting Started

**Clone the repository:**

   ```bash
   
   git clone https://github.com/harshithnrao/farmlink-be.git
   cd farmlink-be
```
**Configure the application:**

Update PostgreSQL connection settings (URL, username, password) in src/main/resources/application.properties or application.yml.

**Build the project:**
mvn clean install

**Run the application:**
mvn spring-boot:run
The service should now be running at http://localhost:8080/.

**Configuration**

Sample application.properties:
```
spring.datasource.url=jdbc:postgresql://localhost:5432/farmlinkdb
spring.datasource.username=your_db_user
spring.datasource.password=your_db_password
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
# Only if using JPA features; remove if solely on JDBC

# Server port (optional)
# server.port=8080
```
---
🧑‍💻 Author

Harshith N Rao | Software Developer | https://github.com/harshithnrao

⚠️ This project is a work-in-progress. Actively seeking feedback and collaboration.
