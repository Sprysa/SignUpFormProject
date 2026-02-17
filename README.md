# Event Sign-Up Application

A simple Spring Boot web application for event participant registration.

## Features
- Register participants with name and age
- Maximum 10 participants per event
- View all registered participants
- PostgreSQL database integration

## Prerequisites
- Java 21 or higher
- Maven
- PostgreSQL database

## Database Setup

1. Install PostgreSQL if not already installed
2. Create a database named `event_signup_db`:
```sql
CREATE DATABASE event_signup_db;
```

3. Configure application properties:
   - Copy `src/main/resources/application.properties.example` to `src/main/resources/application.properties`
   - Update the database credentials in `application.properties`:
   ```properties
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

## Running the Application

1. Navigate to the project directory:
```bash
cd SignUpFormProject
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

4. Open your browser and navigate to: `http://localhost:8080`

## Running Unit Tests

The project includes unit tests for business logic using JUnit 5 and Mockito.

Run all tests:
```bash
mvn test
```

Run specific test class:
```bash
mvn test -Dtest=ParticipantServiceTest
```

Test results will be displayed in the console. All tests use mocking (no database required).

## Endpoints

- `GET /` - Redirects to sign-up form
- `GET /signup` - Display the registration form
- `POST /signup` - Submit registration
- `GET /participants` - View all registered participants

## Technologies Used
- Java 21
- Spring Boot 3.2.1
- Spring Web (MVC)
- Spring Data JPA
- Thymeleaf
- PostgreSQL
- Maven

## Testing
- JUnit 5
- Mockito
