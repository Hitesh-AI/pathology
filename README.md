# Pathology Management System
# Pathology Management System

A Spring Boot application for managing pathology tests, orders, and results.

## Features
- Manage pathology tests
- Create and track test orders
- Record and view test results

## Prerequisites
- Java 17 or higher
- Maven 3.6+

## Setup Instructions

2. **Build and Run the application**
    - you can run:
       ```sh
       ./run-backend.sh
       ```

4. **Access the application**
   - The application will start on [http://localhost:8080](http://localhost:8080)

## Database
- Uses Flyway for database migrations (see `src/main/resources/db/migration/`)
- Default configuration uses H2 in-memory database (see `application.yaml`)
- To use MySQL instead:
   - Create the database: CREATE DATABASE pathology_db;
   - Change the active profile in application.yaml from h2 to sql

---

For more details, see the code and comments in the respective packages.
