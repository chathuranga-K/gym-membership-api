<h1 align="center">Gym & Fitness Membership Management API</h1>

<p align="center">
  <img src="https://img.shields.io/badge/Java-25-orange" alt="Java 25">
  <img src="https://img.shields.io/badge/Spring%20Boot-4.2.0-6DB33F" alt="Spring Boot 4.2.0">
  <img src="https://img.shields.io/badge/Maven-Wrapper-C71A36" alt="Maven Wrapper">
  <img src="https://img.shields.io/badge/License-MIT-yellow.svg" alt="MIT License">
</p>

A REST API built with Java and Spring Boot for managing gym memberships, fitness classes, trainers and class bookings. This project is the individual coursework for 5COSC019W Object Oriented Programming at the University of Westminster.

## Overview

| Item | Details |
|------|---------|
| Domain | Gym & Fitness (Domain 8) |
| Entities | Member, FitnessClass, Trainer, ClassBooking, Membership |
| Hierarchy | Membership → BasicMembership, PremiumMembership, StudentMembership |
| Key operation | Book a place in a class |
| Variant | B: weekly booking limit by membership |
| Personal extension | [TBD: describe your extension] |

### Business Rules

| Rule | Description | Value |
|------|-------------|-------|
| Capacity | A full class cannot accept more bookings | [TBD] |
| No duplicate booking | A member cannot book the same class twice | — |
| Weekly limit (Variant B) | Maximum bookings per week, set by membership type | [TBD] |

## Features

- Create, list, retrieve by ID, update and delete for the main entities
- Book and cancel places in fitness classes, with rules enforced in the service layer
- List a member's bookings through a one-to-many endpoint
- Search and summary endpoints using query parameters and the Streams API
- Clear error responses (400, 404, 409) through a global exception handler
- Example data loaded at start-up
- Swagger UI documentation for every endpoint

## Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 25 | Programming language |
| Spring Boot | 4.2.0 | Application framework |
| Spring Web | (managed by Spring Boot) | Builds the REST endpoints |
| springdoc-openapi | [TBD] | Generates the Swagger UI documentation |
| Maven Wrapper | (`mvnw`) | Builds and runs the project without a separate Maven install |
| JUnit 5 | (managed by Spring Boot) | Test framework for automated tests |
| Mockito | (managed by Spring Boot) | Creates fake collaborators so services can be tested in isolation |
| Git / GitHub | — | Version control |

## Getting Started

### Prerequisites

- JDK 25
- IntelliJ IDEA (or another Java IDE)
- Git

### Run the Application

```bash
git clone https://github.com/chathuranga-K/gym-membership-api.git
cd gym-membership-api
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd spring-boot:run`.

Once the application has started, open Swagger UI at:

```
http://localhost:8080/swagger-ui.html
```

### Run the Tests

```bash
./mvnw test
```

On Windows, use `mvnw.cmd test`.

## API Endpoints

[To be completed: list each endpoint with its method, path, description and response codes.]

| Method | Endpoint | Description | Success | Errors |
|--------|----------|-------------|---------|--------|
| [TBD] | [TBD] | [TBD] | [TBD] | [TBD] |

## Documentation

- Class diagram: [TBD link]
- Sequence diagram: [TBD link]
- Development log: [TBD link]
- Testing notes: [TBD link]
- Design notes: [TBD link]

## Demo Video

[Demo video link: TBD]

## Licence

This project is licensed under the MIT Licence. See the [LICENSE](LICENSE) file for details.
## Author

GitHub: [@chathuranga-K](https://github.com/chathuranga-K)

<p align="center">
  <a href="https://www.linkedin.com/in/chathurang" target="_blank">
    <img src="https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white" alt="LinkedIn"/>
  </a>
  <a href="https://github.com/chathuranga-K" target="_blank">
    <img src="https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub"/>
  </a>
</p>

---

<p align="center">
  University of Westminster · 5COSC019W Object Oriented Programming
</p>
