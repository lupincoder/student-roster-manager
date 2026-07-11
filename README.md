# Student Main

A simple Java Spring Boot project that demonstrates basic student roster management. The application creates a list of students, stores their information, prints all student records, identifies invalid email addresses, calculates average grades, and removes students by ID.

## Project Overview

This project manages student data including:

- Student ID
- First name
- Last name
- Email address
- Age
- Three grade values

The application runs from the main Spring Boot entry point and performs roster operations using in-memory data.

## Technologies Used

- Java 17
- Spring Boot
- Spring Web MVC
- Maven


## Features

- Add students to a roster
- Print all students
- Print invalid email addresses
- Calculate and print each student's average grade
- Remove a student by student ID
- Display a message when attempting to remove a student that does not exist

## Requirements

Before running the project, make sure you have the following installed:

- Java 17 or later
- Maven 3.8 or later

You can verify your installed versions with:
bash java -version mvn -version


## How to Run

From the project root directory, run:
bash mvn spring-boot:run

Alternatively, you can build and run the JAR file:
bash mvn clean package java -jar target/Student_Main-1.jar


## Expected Behavior

When the application runs, it will:

1. Load predefined student records.
2. Print all student information.
3. Print any invalid email addresses.
4. Print each student's average grade.
5. Remove a student from the roster.
6. Attempt to remove the same student again and print a not-found message.

## Example Output

The output will include student records, invalid emails, average grades, and removal status messages.

Example:
text 1 First Name: John Last Name: Smith Age: 20 Email: John1989@gmail.com Grades: [88, 79, 59] Invalid Email: Erickson_1990@gmailcom Invalid Email: The_lawyer99yahoo.com Average Grade: 75 Student not found


## Maven Dependencies

The project uses the following main dependencies:

- `spring-boot-starter-webmvc`
- `spring-boot-devtools`
- `spring-boot-starter-webmvc-test`

## Notes

This project currently uses hardcoded student data and stores records in memory. It does not use a database or expose REST endpoints yet.

Possible future improvements include:

- Add REST API endpoints for student management
- Store student data in a database
- Add unit tests for roster operations
- Improve email validation
- Use standard Java naming conventions for class and method names
- Add input validation for student age and grades

## License

No license has been specified for this project.