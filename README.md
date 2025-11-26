# Registration Form Validation with Spring Boot

## Project Overview
This is a Spring Boot project demonstrating **DTO validation**, **custom validation annotations**, and **structured error handling**.

The project includes:
- `RegistrationForm` DTO with validation annotations
- Custom `@PasswordMatches` annotation for password confirmation
- `ValidationExceptionHandler` to handle validation errors in REST APIs
- Example MVC and REST controllers

---

## Project Structure
Example JSON Request
{
  "email": "test@example.com",
  "password": "password123",
  "confirmPassword": "password123"
}
Example JSON ERROR Response
{
  "message": "Validation failed",
  "fieldErrors": [
    { "field": "email", "message": "Must be a valid email" }
  ],
  "globalErrors": [
    { "message": "Passwords do not match" }
  ]
}

