# Movie Vault Application Test Summary

This document outlines the testing approach and test cases implemented for the Movie Vault application.

## 1. Password Encoder Testing (`PasswordEncoderTest.java`)

Tests the BCrypt password encoding functionality:

- Verifies that passwords are properly encoded using BCrypt
- Confirms that encoded passwords start with the BCrypt format ($2a$, $2b$, or $2y$)
- Validates that raw passwords match their encoded versions using the encoder
- Ensures that incorrect passwords do not match the encoded password

## 2. User Controller Testing (`UserControllerTest.java`)

Tests the user authentication and registration functionality:

- **Successful Login**: Verifies that users with valid credentials can log in
- **Failed Login**: Ensures users with invalid credentials cannot log in
- **Successful Registration**: Tests the user registration process with valid data

## 3. User Validation Testing (`UserValidationTest.java`)

Tests the validation rules applied to the User model:

- **Valid User**: Confirms that a properly formatted user passes all validations
- **Invalid Email**: Tests that improperly formatted emails are rejected
- **Weak Password**: Verifies that passwords not meeting complexity requirements are rejected
- **Invalid Phone**: Ensures phone numbers not meeting the format requirements are rejected

## 4. User Repository Testing (`UserRepositoryTest.java`)

Tests the data access layer functionality:

- **Find By Email**: Verifies the repository can correctly retrieve users by their email
- **Exists By Email**: Tests the functionality to check if a user exists by email

## Running the Tests

You can run all tests using Maven:

```bash
mvn test
```

Or run individual test classes:

```bash
mvn test -Dtest=UserValidationTest
```

## Test Coverage

The tests cover key areas of the application:

- **Security**: Password encryption and authentication
- **Validation**: Input validation for user data
- **Controller Logic**: API endpoints for user registration and login
- **Data Access**: Repository methods for user lookup and existence checking