# Registration Validation Spring Boot Project

## Overview
A Spring Boot application demonstrating:
- DTO-based validation
- Custom global validation annotation (`@PasswordMatches`)
- Exception handling with structured JSON errors
- MVC and REST endpoints
- Unit tests using MockMvc and JUnit 5

## Technologies
- Java 25
- Spring Boot 4.0.0
- Maven

## Endpoints
### REST API
- `POST /api/register`  
  Accepts JSON payload:
  ```json
  {
    "email": "test@example.com",
    "password": "password123",
    "confirmPassword": "password123"
  }
Response for valid data:

"Registered OK"


Response for invalid data:

{
  "message": "Validation failed",
  "fieldErrors": [
    {"field": "email", "message": "Must be a valid email"}
  ],
  "globalErrors": [
    {"message": "Passwords do not match"}
  ]
}
### Testing With Postman
The REST API endpoint `/api/register` was tested using Postman. 
Various JSON payloads were submitted to verify:
- Email validation
- Password length validation
- Custom global validation (`@PasswordMatches`)
- Error response format from the global exception handler

Requests were sent as JSON with the header `Content-Type: application/json`.

