# Spring Boot API Application

This project is a modular Spring Boot application consisting of an API layer and a data layer embedded within it. The API application exposes RESTful endpoints to manage users and a simple greeting endpoint.

## Features

- REST API to create, read, update, and delete users
- Modular design with a separate data module embedded into the API application
- Uses Spring Data JPA for database access
- MySQL as the database
- Lombok for reducing boilerplate code

## Technologies Used

- Spring Boot
- Spring Data JPA
- MySQL ConnectorJ
- Lombok
- Gradle

## Endpoints

 Method  Endpoint        Description                
----------------------------------------------------
 GET     `hello`        Returns a greeting message 
 POST    `user`         Creates a new user         
 GET     `users`        Retrieves all users        
 GET     `{id}`         Retrieves a user by ID     
 PUT     `{id}`         Updates a user by ID       
 DELETE  `{id}`         Deletes a user by ID       

## Getting Started

### Prerequisites

- Java 17 or later
- MySQL server running and accessible
- Gradle installed (optional, can use the Gradle wrapper)

To embed your database module jar inside your api-application under lib/api-application

### Configuration

Configure your database connection in `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/dbtest?useSSL=false&serverTimezone=UTC
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update   # Options: none, validate, update, create, create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

logging.level.org.hibernate.SQL=DEBUG
logging.level.org.hibernate.type.descriptor.sql.BasicBinder=TRACE
spring.datasource.initialization-mode=always

spring.application.name=api-application
server.port=8080


Build and Run

Build the project using Gradle:

./gradlew build


Run the application:

./gradlew bootRun


Or run the generated JAR:

java -jar build/libs/api-application.jar

Testing the API

You can test the API endpoints using tools like Postman or curl.

Example: Get greeting message

curl http://localhost:8080/hello


---

If you want, I can help generate detailed examples for each API endpoint or add sections like Troubleshooting, Contributing, etc.
