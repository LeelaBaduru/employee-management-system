# Employee Management System

A beginner-friendly Spring Boot application for managing employee records. It demonstrates the basic structure of a REST API with Spring Data JPA and PostgreSQL.

## Project overview

The application provides a small REST API for:

- retrieving all employees
- creating an employee
- checking a simple service-backed greeting endpoint

The project is currently a backend API only. It does not include a frontend, authentication, Swagger, update/delete endpoints, or a Docker configuration.

## Technologies used

- Java 21
- Spring Boot 4.0.7
- Maven
- Spring Web MVC
- Spring Data JPA
- Hibernate
- PostgreSQL
- Lombok
- IntelliJ IDEA

## Implemented features

- Hello endpoint
- Retrieve all employees
- Create an employee
- Automatic table/update behavior configured through JPA
- PostgreSQL database connection

## Project architecture

The project follows a layered architecture:

```text
HTTP request
    ↓
Controller layer
    ↓
Service layer
    ↓
Repository layer
    ↓
PostgreSQL database
```

### Folder structure

```text
employee-management-system/
├── src/
│   ├── main/
│   │   ├── java/com/example/ems/
│   │   │   ├── EmployeeManagementSystemApplication.java
│   │   │   ├── controller/
│   │   │   │   ├── EmployeeController.java
│   │   │   │   └── HelloController.java
│   │   │   ├── entity/
│   │   │   │   └── Employee.java
│   │   │   ├── repository/
│   │   │   │   └── EmployeeRepository.java
│   │   │   └── service/
│   │   │       └── EmployeeService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/java/com/example/ems/
│       └── EmployeeManagementSystemApplicationTests.java
├── pom.xml
└── mvnw
```

### Layer responsibilities

- **Entity:** `Employee` represents employee data and is mapped to a database table with JPA.
- **Repository:** `EmployeeRepository` extends `JpaRepository<Employee, Long>` and provides database operations.
- **Service:** `EmployeeService` contains employee-related application methods and delegates persistence operations to the repository.
- **Controller:** Controllers receive HTTP requests and return HTTP responses. `EmployeeController` handles employee endpoints, while `HelloController` handles `/hello`.

## Database configuration

The application uses PostgreSQL on `localhost:5434` with database name `ems_db`. JPA is configured to show SQL and update the database schema automatically:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5434/ems_db
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Database credentials are intentionally not stored in this README. Configure the required environment variables before running the application.

### PostgreSQL setup

1. Install PostgreSQL.
2. Start PostgreSQL.
3. Create a database named `ems_db`.
4. Set environment variables for the database username and password.
5. Ensure PostgreSQL is available on port `5434`.

PowerShell examples:

```powershell
$env:DB_USERNAME="your_username"
$env:DB_PASSWORD="your_password"
```

If PostgreSQL is running on its standard port `5432`, update `spring.datasource.url` accordingly. Do not commit real credentials.

## How to run

### Using IntelliJ IDEA

1. Open the project directory in IntelliJ IDEA.
2. Configure the `DB_USERNAME` and `DB_PASSWORD` environment variables for the run configuration.
3. Run `EmployeeManagementSystemApplication`.
4. Open `http://localhost:8080` in a browser or use Postman.

### Using Maven Wrapper

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The default Spring Boot port is `8080`.

## API endpoints

### Hello

**GET** `/hello`

Example:

```http
GET http://localhost:8080/hello
```

Example response:

```text
Hello from Employee Service!
```

### Get all employees

**GET** `/employees`

Example:

```http
GET http://localhost:8080/employees
```

Example response:

```json
[
  {
    "id": 1,
    "name": "John",
    "email": "john@gmail.com",
    "department": "IT"
  }
]
```

### Create an employee

**POST** `/employees`

Example request body:

```json
{
  "name": "John",
  "email": "john@gmail.com",
  "department": "IT"
}
```

Example response:

```json
{
  "id": 1,
  "name": "John",
  "email": "john@gmail.com",
  "department": "IT"
}
```

The request body does not need to contain `id` because JPA generates the ID automatically.

## Testing with Postman

1. Start PostgreSQL and the Spring Boot application.
2. Open Postman.
3. Select the HTTP method and enter the complete URL.
4. For `POST /employees`, select **Body → raw → JSON** and enter the JSON example above.
5. Send the request and inspect the status code and response body.

To test `GET /hello`, use a GET request with no body. To test `GET /employees`, use a GET request with no body.

## Future enhancements

These features are planned ideas only and are not implemented in the current project:

- `PUT /employees/{id}` to update an employee
- `DELETE /employees/{id}` to delete an employee
- `GET /employees/{id}` to retrieve one employee
- Bean Validation for required fields and email format
- Exception handling and custom error responses
- Unit and integration tests
- Authentication and authorization
- Swagger/OpenAPI documentation
- Docker and Docker Compose support
