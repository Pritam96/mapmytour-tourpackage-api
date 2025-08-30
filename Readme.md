# Tour Package API

A RESTful API built with Spring Boot and PostgreSQL for managing tour packages.

## Table of Contents
- [Technology Stack](#technology-stack)
- [Prerequisites](#prerequisites)
- [Database Setup](#database-setup)
- [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
- [Request/Response Examples](#requestresponse-examples)
- [Error Handling](#error-handling)

## Technology Stack

- **Framework**: Spring Boot 3.x
- **Database**: PostgreSQL
- **ORM**: Spring Data JPA
- **Java Version**: 17

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- PostgreSQL

## Database Setup

### Create Database

```sql
CREATE DATABASE "tour-package-db";
```

### Configuration

Database connection configured in `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/tour-package-db
spring.datasource.username=postgres
spring.datasource.password=pritam123
spring.jpa.hibernate.ddl-auto=update
```

## Running the Application

### Option 1: Using Maven
```bash
mvn spring-boot:run
```

### Option 2: Using JAR file
```bash
# After packaging
java -jar target/tourpackage-api-0.0.1-SNAPSHOT.jar
```

The application will start on **http://localhost:8080**

### Verify the Application
```bash
curl http://localhost:8080/api/tours
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/tours` | Get all tour packages |
| GET | `/api/tours/{id}` | Get tour package by ID |
| POST | `/api/tours` | Create new tour package |

## Request/Response Examples

### 1. Create Tour Package

**Endpoint**: `POST /api/tours`

**Request Body**:
```json
{
    "image": "https://images.unsplash.com/photo-1598275277521-1885382d523a",
    "discountInPercentage": 17,
    "title": "Himalayan Trek Adventure",
    "description": "14-day trek through the Himalayas with experienced guides",
    "duration": "14Days/13Nights",
    "actualPrice": 1200,
    "discountedPrice": 1000
}
```

**Success Response**: `201 Created`
```json
{
    "id": 1,
    "image": "https://images.unsplash.com/photo-1598275277521-1885382d523a",
    "discountInPercentage": 17,
    "title": "Himalayan Trek Adventure",
    "description": "14-day trek through the Himalayas with experienced guides",
    "duration": "14Days/13Nights",
    "actualPrice": 1200.00,
    "discountedPrice": 1000.00
}
```

### 2. Get All Tours

**Endpoint**: `GET /api/tours`

**Success Response**: `200 OK`
```json
[
    {
        "id": 1,
        "image": "https://images.unsplash.com/photo-1598275277521-1885382d523a",
        "discountInPercentage": 17,
        "title": "Himalayan Trek Adventure",
        "description": "14-day trek through the Himalayas with experienced guides",
        "duration": "14Days/13Nights",
        "actualPrice": 1200.00,
        "discountedPrice": 1000.00
    },
    {
        "id": 2,
        "image": "https://images.unsplash.com/photo-1506905925346-21bda4d32df4",
        "discountInPercentage": 25,
        "title": "Maldives Paradise Getaway",
        "description": "5-day luxury resort stay with water sports and spa treatments",
        "duration": "5Days/4Nights",
        "actualPrice": 3000.00,
        "discountedPrice": 2250.00
    }
]
```

### 3. Get Tour by ID

**Endpoint**: `GET /api/tours/{id}`

**Example**: `GET /api/tours/1`

**Success Response**: `200 OK`
```json
{
    "id": 1,
    "image": "https://images.unsplash.com/photo-1598275277521-1885382d523a",
    "discountInPercentage": 17,
    "title": "Himalayan Trek Adventure",
    "description": "14-day trek through the Himalayas with experienced guides",
    "duration": "14Days/13Nights",
    "actualPrice": 1200.00,
    "discountedPrice": 1000.00
}
```

## Error Handling

The API provides comprehensive error handling with detailed JSON responses:

### 1. Validation Errors (400 Bad Request)

When required fields are missing or invalid:

**Request**:
```json
{
    "image": "https://images.unsplash.com/photo-1598275277521-1885382d523a",
    "discountInPercentage": 17
    // Missing required fields: title, description, duration, actualPrice, discountedPrice
}
```

**Error Response**:
```json
{
    "status": 400,
    "message": "Validation failed",
    "errors": {
        "title": "Title is required",
        "description": "Description is required",
        "duration": "Duration is required",
        "actualPrice": "Actual price is required",
        "discountedPrice": "Discounted price is required"
    },
    "timestamp": "2025-08-30T04:30:54.304"
}
```

### 2. Resource Not Found (404 Not Found)

When requesting a tour that doesn't exist:

**Request**: `GET /api/tours/999`

**Error Response**:
```json
{
    "status": 404,
    "message": "Package not found with given id: 999",
    "timestamp": "2025-08-30T04:30:54.304"
}
```

### 3. Invalid JSON Format (400 Bad Request)

When sending malformed JSON:

**Error Response**:
```json
{
    "status": 400,
    "message": "Invalid request body: JSON parse error: Unexpected character...",
    "timestamp": "2025-08-30T04:30:54.304"
}
```

### 4. Internal Server Error (500 Internal Server Error)

When unexpected errors occur:

**Error Response**:
```json
{
    "status": 500,
    "message": "An unexpected error occurred: Database connection failed",
    "timestamp": "2025-08-30T04:30:54.304"
}
```

## Testing

### Using cURL

#### 1. Create a Tour Package
```bash
curl -X POST http://localhost:8080/api/tours \
  -H "Content-Type: application/json" \
  -d '{
    "image": "https://images.unsplash.com/photo-1598275277521-1885382d523a",
    "discountInPercentage": 17,
    "title": "Himalayan Trek Adventure",
    "description": "14-day trek through the Himalayas with experienced guides",
    "duration": "14Days/13Nights",
    "actualPrice": 1200,
    "discountedPrice": 1000
  }'
```

#### 2. Get All Tours
```bash
curl -X GET http://localhost:8080/api/tours
```

#### 3. Get Tour by ID
```bash
curl -X GET http://localhost:8080/api/tours/1
```

#### 4. Test Validation (Missing Required Fields)
```bash
curl -X POST http://localhost:8080/api/tours \
  -H "Content-Type: application/json" \
  -d '{
    "image": "https://images.unsplash.com/photo-1598275277521-1885382d523a",
    "discountInPercentage": 17
  }'
```

### More Test Data Examples

Here are additional tour packages you can use for testing:

#### Beach Package
```json
{
    "image": "https://images.unsplash.com/photo-1506905925346-21bda4d32df4",
    "discountInPercentage": 25,
    "title": "Maldives Paradise Getaway",
    "description": "5-day luxury resort stay with water sports and spa treatments",
    "duration": "5Days/4Nights",
    "actualPrice": 3000,
    "discountedPrice": 2250
}
```

#### Cultural Tour
```json
{
    "image": "https://images.unsplash.com/photo-1524492412937-b28074a5d7da",
    "discountInPercentage": 18,
    "title": "Golden Triangle Tour",
    "description": "8-day cultural tour covering Delhi, Agra, and Jaipur with heritage sites",
    "duration": "8Days/7Nights",
    "actualPrice": 1100,
    "discountedPrice": 902
}
```

#### Adventure Package
```json
{
    "image": "https://images.unsplash.com/photo-1544966503-7cc5ac882d5f",
    "discountInPercentage": 16,
    "title": "Rishikesh Adventure Package",
    "description": "5-day adventure package with river rafting, bungee jumping, and camping",
    "duration": "5Days/4Nights",
    "actualPrice": 550,
    "discountedPrice": 462
}
```

## Project Structure

```
src/
├── main/
│   ├── java/com/mapmytour/tourpackage/
│   │   ├── controller/
│   │   │   └── TourController.java
│   │   ├── dto/
│   │   │   └── TourDto.java
│   │   ├── entity/
│   │   │   └── Tour.java
│   │   ├── exception/
│   │   │   ├── GlobalExceptionHandler.java
│   │   │   └── ResourceNotFoundException.java
│   │   ├── mapper/
│   │   │   └── TourMapper.java
│   │   ├── repository/
│   │   │   └── TourRepository.java
│   │   ├── service/
│   │   │   ├── TourService.java
│   │   │   └── impl/
│   │   │       └── TourServiceImpl.java
│   │   └── TourPackageApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/mapmytour/tourpackage/
        └── [test files]
```

## Troubleshooting

### Common Issues

1. **Database Connection Error**
    - Make sure PostgreSQL is running
    - Verify database name, username, and password
    - Check if the database `tour-package-db` exists

2. **Port Already in Use**
    - Change the port in `application.properties`: `server.port=8081`

3. **Build Failures**
    - Ensure Java 17+ is installed
    - Run `mvn clean install` to resolve dependencies

4. **Table Not Found**
    - The application will auto-create tables on first run
    - Make sure `spring.jpa.hibernate.ddl-auto=update` is set


---

**Thank You!**
