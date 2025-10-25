# Student Management REST API

A comprehensive Spring Boot REST API for managing student information with full CRUD operations, validation, and MySQL database integration.

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Architecture & Components](#architecture--components)
- [Technology Stack](#technology-stack)
- [Project Structure](#project-structure)
- [API Endpoints](#api-endpoints)
- [Data Models](#data-models)
- [Validation Rules](#validation-rules)
- [Database Configuration](#database-configuration)
- [Setup & Installation](#setup--installation)
- [API Usage Examples](#api-usage-examples)
- [Error Handling](#error-handling)
- [Development Notes](#development-notes)

## 🎯 Project Overview

This REST API provides a complete student management system with the following features:

- **Create** new students
- **Read** student information (all students or by year)
- **Update** existing student details
- **Delete** students
- **Input validation** with detailed error messages
- **MySQL database** integration
- **RESTful** API design

## 🏗️ Architecture & Components

### **Layered Architecture**

```
┌─────────────────────────────────────┐
│           Controller Layer          │  ← RestControllers.java
├─────────────────────────────────────┤
│            Service Layer            │  ← StudentService.java
├─────────────────────────────────────┤
│          Repository Layer           │  ← StudentRepository.java
├─────────────────────────────────────┤
│           Entity Layer              │  ← Student.java
├─────────────────────────────────────┤
│          Database Layer             │  ← MySQL Database
└─────────────────────────────────────┘
```

### **Component Details**

| Component      | File                     | Type              | Responsibility                       |
| -------------- | ------------------------ | ----------------- | ------------------------------------ |
| **Controller** | `RestControllers.java`   | `@RestController` | HTTP request handling, API endpoints |
| **Service**    | `StudentService.java`    | `@Service`        | Business logic, data processing      |
| **Repository** | `StudentRepository.java` | `@Repository`     | Data access, database operations     |
| **Entity**     | `Student.java`           | `@Entity`         | Data model, validation rules         |
| **Config**     | `application.properties` | Configuration     | Database connection, app settings    |

## 🛠️ Technology Stack

- **Framework**: Spring Boot 3.5.7
- **Language**: Java 21
- **Database**: MySQL 8.4.0
- **ORM**: Spring Data JPA + Hibernate
- **Validation**: Jakarta Validation API
- **Build Tool**: Gradle
- **Dependencies**: Lombok, Spring Web, Spring Data JPA

## 📁 Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/Rest_API/
│   │       ├── RestApiApplication.java          # Main Application Class
│   │       ├── RestControllers.java             # Controller Layer
│   │       ├── StudentService.java              # Service Layer
│   │       ├── StudentRepository.java           # Repository Layer
│   │       └── Entities/
│   │           └── Student.java                 # Entity Model
│   └── resources/
│       └── application.properties               # Configuration
└── test/
    └── java/
        └── com/example/Rest_API/
            └── RestApiApplicationTests.java     # Test Class
```

## 🌐 API Endpoints

### **Base URL**: `http://localhost:8080/api`

| Method | Endpoint                | Description          | Request Body | Response        |
| ------ | ----------------------- | -------------------- | ------------ | --------------- |
| `GET`  | `/getList`              | Get all students     | None         | `List<Student>` |
| `GET`  | `/hello`                | Health check         | None         | `String`        |
| `GET`  | `/student/{year}`       | Get students by year | None         | `List<Student>` |
| `POST` | `/addStudent`           | Create new student   | `Student`    | `Student` (201) |
| `PUT`  | `/student/{student_id}` | Update student       | `Student`    | `Student` (200) |

## 📊 Data Models

### **Student Entity** (`@Entity`)

```java
@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long student_id;           // Primary Key (Auto-generated)

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50)
    private String name;               // Student's full name

    @NotBlank(message = "Major is required")
    @Size(min = 2, max = 50)
    private String major;              // Academic major

    @NotNull(message = "Year of study is required")
    @Min(value = 1900)
    @Max(value = 2030)
    private int year_of_study;         // Year of enrollment

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 100)
    private String email;              // Email address
}
```

### **Database Schema**

```sql
CREATE TABLE students (
    student_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    major VARCHAR(50) NOT NULL,
    year_of_study INT NOT NULL,
    email VARCHAR(100) NOT NULL
);
```

## ✅ Validation Rules

### **Field Validations**

| Field             | Validation Rules                            | Error Messages                                                                         |
| ----------------- | ------------------------------------------- | -------------------------------------------------------------------------------------- |
| **name**          | Required, 2-50 characters                   | "Name is required", "Name must be between 2 and 50 characters"                         |
| **major**         | Required, 2-50 characters                   | "Major is required", "Major must be between 2 and 50 characters"                       |
| **year_of_study** | Required, 1900-2030                         | "Year of study is required", "Year must be at least 1900", "Year must be at most 2030" |
| **email**         | Required, valid email format, max 100 chars | "Email is required", "Invalid email format", "Email must not exceed 100 characters"    |

### **Validation Annotations Used**

- `@NotBlank` - Field cannot be null or empty
- `@NotNull` - Field cannot be null
- `@Size` - String length constraints
- `@Min/@Max` - Numeric value constraints
- `@Email` - Email format validation

## 🗄️ Database Configuration

### **application.properties**

```properties
# Application Configuration
spring.application.name=Rest-API

# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/University
spring.datasource.username=root
spring.datasource.password=mantu123
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### **Database Setup**

1. **Create MySQL Database**:

   ```sql
   CREATE DATABASE University;
   USE University;
   ```

2. **Tables are auto-created** by Hibernate (`ddl-auto=update`)

## 🚀 Setup & Installation

### **Prerequisites**

- Java 21+
- MySQL 8.0+
- Gradle 7.0+

### **Installation Steps**

1. **Clone the repository**

   ```bash
   git clone <repository-url>
   cd Rest-API
   ```

2. **Configure Database**

   - Start MySQL service
   - Create database: `CREATE DATABASE University;`
   - Update credentials in `application.properties`

3. **Build the project**

   ```bash
   ./gradlew build
   ```

4. **Run the application**

   ```bash
   ./gradlew bootRun
   ```

5. **Verify installation**
   ```bash
   curl http://localhost:8080/api/hello
   # Expected: "Hello world!"
   ```

## 📝 API Usage Examples

### **1. Create a New Student**

```bash
curl -X POST http://localhost:8080/api/addStudent \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "major": "Computer Science",
    "year_of_study": 2020,
    "email": "john.doe@email.com"
  }'
```

**Response (201 Created):**

```json
{
  "student_id": 1,
  "name": "John Doe",
  "major": "Computer Science",
  "year_of_study": 2020,
  "email": "john.doe@email.com"
}
```

### **2. Get All Students**

```bash
curl -X GET http://localhost:8080/api/getList
```

**Response (200 OK):**

```json
[
  {
    "student_id": 1,
    "name": "John Doe",
    "major": "Computer Science",
    "year_of_study": 2020,
    "email": "john.doe@email.com"
  }
]
```

### **3. Get Students by Year**

```bash
curl -X GET http://localhost:8080/api/student/2020
```

### **4. Update Student**

```bash
curl -X PUT http://localhost:8080/api/student/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Smith",
    "major": "Software Engineering",
    "year_of_study": 2021,
    "email": "john.smith@email.com"
  }'
```

### **5. Validation Error Example**

```bash
curl -X POST http://localhost:8080/api/addStudent \
  -H "Content-Type: application/json" \
  -d '{
    "name": "A",
    "major": "",
    "year_of_study": 1800,
    "email": "invalid-email"
  }'
```

**Response (400 Bad Request):**

```json
{
  "name": "Name must be between 2 and 50 characters",
  "major": "Major is required",
  "year_of_study": "Year must be at least 1900",
  "email": "Invalid email format"
}
```

## ⚠️ Error Handling

### **Current Implementation**

- **Validation Errors**: Returned as JSON with field-specific messages
- **Runtime Exceptions**: Generic RuntimeException wrapping
- **Database Errors**: Caught and re-thrown as RuntimeException

### **HTTP Status Codes**

- `200 OK` - Successful GET/PUT operations
- `201 Created` - Successful POST operations
- `400 Bad Request` - Validation errors
- `500 Internal Server Error` - Server errors

### **Error Response Format**

```json
{
  "field_name": "Error message for this field"
}
```

## 🔧 Development Notes

### **Key Implementation Details**

1. **Controller Layer** (`RestControllers.java`)

   - Uses `@RestController` for REST API
   - `@RequestMapping("/api")` for base path
   - `@Valid` annotation for input validation
   - Returns `ResponseEntity` for proper HTTP status codes

2. **Service Layer** (`StudentService.java`)

   - Contains business logic
   - Handles database operations
   - Exception handling with try-catch blocks
   - Method visibility: package-private (should be public)

3. **Repository Layer** (`StudentRepository.java`)

   - Extends `JpaRepository<Student, Long>`
   - Custom query method `getStudentByYear()`
   - Uses JPQL for database queries

4. **Entity Layer** (`Student.java`)
   - JPA entity with `@Entity` annotation
   - Lombok `@Data` for getters/setters
   - Comprehensive validation annotations
   - Auto-generated primary key

### **Known Issues & Improvements**

1. **Service Method Visibility**

   - Current: Package-private methods
   - Should be: Public methods for proper encapsulation

2. **Exception Handling**

   - Current: Generic RuntimeException
   - Should be: Custom exception classes with proper HTTP status codes

3. **Response Consistency**

   - Current: Mixed return types (String vs ResponseEntity)
   - Should be: Consistent ResponseEntity usage

4. **Database Security**
   - Current: Hardcoded credentials in properties
   - Should be: Environment variables or Spring profiles

### **Future Enhancements**

- [ ] Add Swagger/OpenAPI documentation
- [ ] Implement pagination for list endpoints
- [ ] Add logging with SLF4J
- [ ] Add unit tests
- [ ] Implement soft delete
- [ ] Add audit fields (created_at, updated_at)
- [ ] Implement caching
- [ ] Add API rate limiting

## 📚 Dependencies

### **build.gradle**

```gradle
dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
    implementation 'org.springframework.boot:spring-boot-starter-jdbc'
    implementation 'org.springframework.boot:spring-boot-starter-web'
    implementation 'org.springframework.boot:spring-boot-starter-validation'
    implementation 'com.mysql:mysql-connector-j:8.4.0'

    compileOnly 'org.projectlombok:lombok'
    developmentOnly 'org.springframework.boot:spring-boot-devtools'
    annotationProcessor 'org.projectlombok:lombok'
    testImplementation 'org.springframework.boot:spring-boot-starter-test'
    testRuntimeOnly 'org.junit.platform:junit-platform-launcher'
}
```

---

## 📞 Support

For questions or issues, please refer to the Spring Boot documentation or create an issue in the project repository.

**Happy Coding! 🚀**
