# Contact Service

A Java application developed for my **CS 320: Software Test, Automation, and Quality Assurance** course. The project demonstrates object-oriented programming, input validation, service-layer operations, automated unit testing, and code coverage analysis.

## Project Overview

The Contact Service manages contact records using in-memory data structures. It allows contacts to be created, updated, and deleted while enforcing specific requirements for contact IDs, names, phone numbers, and addresses.

The project does not use a database or user interface. Its main focus is validating software requirements through automated unit testing.

## Features

* Create new contacts
* Store contacts using unique contact IDs
* Update contact information
* Delete contacts by ID
* Prevent duplicate contact IDs
* Validate contact information
* Automated unit testing with JUnit 5
* Code coverage reporting with JaCoCo

## Contact Requirements

Each contact must meet the following requirements:

* Contact ID cannot be null
* Contact ID cannot exceed 10 characters
* Contact IDs must be unique
* First name cannot be null
* First name cannot exceed 10 characters
* Last name cannot be null
* Last name cannot exceed 10 characters
* Phone number cannot be null
* Phone number must contain exactly 10 digits
* Address cannot be null
* Address cannot exceed 30 characters

## Project Structure

```text
ContactService/
├── pom.xml
├── src/
│   ├── main/
│   │   └── java/
│   │       └── contact/
│   │           ├── Contact.java
│   │           └── ContactService.java
│   └── test/
│       └── java/
│           └── contact/
│               ├── ContactTest.java
│               └── ContactServiceTest.java
└── .gitignore
```

## Technologies Used

* Java
* JDK 21
* Maven
* JUnit 5
* JaCoCo
* IntelliJ IDEA
* Git
* GitHub

## Testing

JUnit tests are included to verify that the `Contact` and `ContactService` classes meet the required specifications.

Tests cover areas such as:

* Valid contact creation
* Invalid contact IDs
* Invalid first and last names
* Invalid phone numbers
* Invalid addresses
* Adding contacts
* Preventing duplicate IDs
* Updating contact information
* Deleting contacts

## Running the Tests

From the project directory, run:

```bash
mvn test
```

This will compile the project, run the JUnit tests, and generate the JaCoCo code coverage report.

## Viewing the JaCoCo Coverage Report

After running the tests, the HTML coverage report can be found at:

```text
target/site/jacoco/index.html
```

On macOS, open it with:

```bash
open target/site/jacoco/index.html
```

The JaCoCo report provides coverage information for classes, methods, branches, and lines of code.

## What I Learned

This project helped me practice writing maintainable Java code, designing unit tests based on software requirements, and using automated code coverage tools. It also reinforced the importance of input validation, test coverage, and verifying that software behaves correctly under both valid and invalid conditions.

## Author

**Ramon Baez**

Computer Science Student
Software Development
