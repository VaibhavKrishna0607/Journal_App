# Journal App - Spring Boot Application

A comprehensive journal application built with Spring Boot, MongoDB, and Spring Security.

## Features

- **CRUD Operations**: Create, read, update, and delete journal entries
- **User Management**: User registration and authentication
- **Search Functionality**: Search entries by title, mood, and date range
- **Data Validation**: Input validation with proper error handling
- **Security**: Basic Spring Security configuration
- **Testing**: Unit tests, integration tests, and controller tests
- **Monitoring**: Spring Boot Actuator for health checks and metrics

## Tech Stack

- **Backend**: Spring Boot 3.4.10
- **Database**: MongoDB
- **Security**: Spring Security
- **Testing**: JUnit 5, MockMvc
- **Build Tool**: Maven
- **Java Version**: 17

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MongoDB (running on localhost:27017)

## Installation & Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd journalApp
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

3. **Start MongoDB**
   Make sure MongoDB is running on localhost:27017

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

## API Endpoints

### Journal Entries

#### Get All Entries
```http
GET /api/journal
```

#### Get Entry by ID
```http
GET /api/journal/{id}
```

#### Create Entry
```http
POST /api/journal
Content-Type: application/json

{
  "title": "My Journal Entry",
  "content": "This is the content of my journal entry",
  "mood": "Happy",
  "weather": "Sunny"
}
```

#### Update Entry
```http
PUT /api/journal/{id}
Content-Type: application/json

{
  "title": "Updated Title",
  "content": "Updated content",
  "mood": "Excited",
  "weather": "Cloudy"
}
```

#### Delete Entry
```http
DELETE /api/journal/{id}
```

#### Search by Title
```http
GET /api/journal/search/title?title=keyword
```

#### Search by Mood
```http
GET /api/journal/search/mood?mood=Happy
```

#### Search by Date Range
```http
GET /api/journal/search/date-range?start=2024-01-01T00:00:00&end=2024-12-31T23:59:59
```

### Users

#### Get All Users
```http
GET /api/users
```

#### Get User by ID
```http
GET /api/users/{id}
```

#### Create User
```http
POST /api/users
Content-Type: application/json

{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "password123"
}
```

#### Update User
```http
PUT /api/users/{id}
Content-Type: application/json

{
  "username": "updated_username",
  "email": "updated@example.com",
  "password": "newpassword123"
}
```

#### Delete User
```http
DELETE /api/users/{id}
```

### Health Check

#### Application Health
```http
GET /health-check
```

#### Actuator Health
```http
GET /actuator/health
```

## Configuration

### Application Properties

The main configuration is in `src/main/resources/application.properties`:

```properties
# MongoDB Configuration
spring.data.mongodb.host=localhost
spring.data.mongodb.port=27017
spring.data.mongodb.database=journaldb

# Server Configuration
server.port=8080

# Actuator Configuration
management.endpoints.web.exposure.include=health,info,metrics
```

## Testing

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=JournalEntryControllerTest
```

### Run Integration Tests
```bash
mvn test -Dtest=JournalEntryIntegrationTest
```

## Project Structure

```
src/
├── main/
│   ├── java/com/vaibh/journalApp/
│   │   ├── config/          # Configuration classes
│   │   ├── controller/      # REST controllers
│   │   ├── dto/            # Data Transfer Objects
│   │   ├── entity/         # JPA entities
│   │   ├── exception/      # Exception handling
│   │   ├── repository/     # Data repositories
│   │   ├── service/        # Business logic
│   │   └── JournalAppApplication.java
│   └── resources/
│       ├── application.properties
│       └── static/
└── test/
    ├── java/com/vaibh/journalApp/
    │   ├── controller/     # Controller tests
    │   ├── service/        # Service tests
    │   └── JournalEntryIntegrationTest.java
    └── resources/
        └── application-test.properties
```

## Development Progress

This application covers the following Spring Boot concepts from videos 1-15:

1. ✅ **Spring Boot Basics** - Project setup and configuration
2. ✅ **RESTful Web Services** - CRUD operations with REST endpoints
3. ✅ **Spring Data MongoDB** - Database integration and repositories
4. ✅ **Exception Handling** - Global exception handling and validation
5. ✅ **Spring Security** - Basic security configuration
6. ✅ **Testing** - Unit tests, integration tests, and controller tests
7. ✅ **Configuration Management** - Application properties and profiles
8. ✅ **Spring Boot Actuator** - Health checks and monitoring
9. ✅ **Data Validation** - Input validation with Jakarta Validation
10. ✅ **Error Handling** - Proper HTTP status codes and error responses

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## License

This project is licensed under the MIT License.
