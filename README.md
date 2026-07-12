# Smart Job Application Tracker

A RESTful backend application built with Java and Spring Boot to manage and track job applications across different stages of the recruitment process.

## Features

- Create, view, update, and delete job applications
- Search applications by company name
- Search applications by job role
- Filter applications by recruitment status
- Pagination and sorting
- Application statistics dashboard
- Request validation
- Centralized exception handling
- Persistent MySQL database storage
- Interactive API testing with Swagger UI

## Application Statuses

- `APPLIED`
- `ASSESSMENT`
- `INTERVIEW`
- `OFFERED`
- `REJECTED`

## Tech Stack

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Jakarta Bean Validation
- Springdoc OpenAPI / Swagger UI
- Maven
- Git and GitHub

## Architecture

The application follows a layered architecture:

```text
Client / Swagger UI
        |
        v
Controller Layer
        |
        v
Service Layer
        |
        v
Repository Layer
        |
        v
JPA / Hibernate
        |
        v
MySQL Database
```

Supporting components include DTOs, entities, validation, and centralized exception handling.

## Project Structure

```text
src/main/java/com/chaitanya/smart_job_application_tracker/
├── controller/
│   └── JobApplicationController.java
├── dto/
│   ├── ApplicationStatisticsResponse.java
│   ├── JobApplicationRequest.java
│   └── JobApplicationResponse.java
├── entity/
│   ├── ApplicationStatus.java
│   └── JobApplication.java
├── exception/
│   ├── ErrorResponse.java
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── repository/
│   └── JobApplicationRepository.java
├── service/
│   └── JobApplicationService.java
└── SmartJobApplicationTrackerApplication.java
```

## API Endpoints

| Method | Endpoint                                    | Description                                      |
| ------ | ------------------------------------------- | ------------------------------------------------ |
| POST   | `/api/v1/applications`                      | Create a job application                         |
| GET    | `/api/v1/applications`                      | Get all applications with pagination and sorting |
| GET    | `/api/v1/applications/{id}`                 | Get an application by ID                         |
| PUT    | `/api/v1/applications/{id}`                 | Update an application                            |
| DELETE | `/api/v1/applications/{id}`                 | Delete an application                            |
| GET    | `/api/v1/applications/search/company?name=` | Search by company name                           |
| GET    | `/api/v1/applications/search/role?role=`    | Search by job role                               |
| GET    | `/api/v1/applications/status/{status}`      | Filter by application status                     |
| GET    | `/api/v1/applications/statistics`           | Get application statistics                       |

## Example Request

```json
{
  "companyName": "Infosys",
  "role": "Specialist Programmer",
  "location": "Hyderabad",
  "applicationDate": "2026-07-12",
  "status": "APPLIED",
  "notes": "Applied through campus recruitment"
}
```

## Database Setup

Create the MySQL database:

```sql
CREATE DATABASE job_tracker_db;
```

## Configuration

Copy:

```text
src/main/resources/application.properties.example
```

and create:

```text
src/main/resources/application.properties
```

Configure your local database credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/job_tracker_db
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

The actual `application.properties` file is excluded from Git to protect local database credentials.

## Build

```bash
mvn clean compile
```

## Run

```bash
mvn spring-boot:run
```

The application runs on:

```text
http://localhost:8080
```

## Swagger UI

After starting the application, open:

```text
http://localhost:8080/swagger-ui/index.html
```

Swagger UI can be used to explore and test all REST API endpoints.

## Verified Functionality

The following functionality has been manually tested:

- CRUD operations
- MySQL persistence
- Search by company and role
- Status filtering
- Pagination and sorting
- Application statistics
- Request validation with `400 Bad Request`
- Resource-not-found handling with `404 Not Found`
- Swagger API testing

## Author

**Chaitanya Krishna Konna**
