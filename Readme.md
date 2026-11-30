# API Automation Framework

## 1. Project Overview

This project is an API automation framework developed as part of the Senior Software QC Automation Assessment.

The framework automates selected test scenarios for the FakeRESTApi Bookstore API using Java, REST Assured, TestNG, and Maven.

The project follows a modular and reusable design using the Service Object Model.

## 2. Technologies Used

- Java 17
- REST Assured
- TestNG
- Maven
- Jackson Databind
- IntelliJ IDEA

## 3. Project Structure

```text
API-Automation
│
├── src
│   ├── main
│   │   └── java
│   │       ├── config
│   │       │   └── ConfigReader.java
│   │       └── models
│   │           └── Book.java
│   │
│   └── test
│       ├── java
│       │   ├── base
│       │   │   └── BaseTest.java
│       │   ├── data
│       │   │   └── BookDataProvider.java
│       │   ├── services
│       │   │   └── BookService.java
│       │   ├── tests
│       │   │   └── BookApiTest.java
│       │   └── utils
│       │       └── TestDataReader.java
│       │
│       └── resources
│           ├── config.properties
│           └── testdata
│               └── books.json
│
├── pom.xml
├── testng.xml
└── README.md
```

## 4. Implemented Test Scenarios

| Test Scenario | Type | Description |
|---|---|---|
| Get All Books | Positive | Verify that the API successfully retrieves the books list. |
| Create Book | Positive | Verify that a book can be created and the response contains the expected data. |
| Get Book With Invalid ID | Negative | Verify the API behavior when requesting a non-existing book ID. |

The Create Book scenario uses TestNG DataProvider to execute the test with multiple externalized test data sets.

## 5. Framework Design

- **Service Object Model:** API requests are centralized in BookService.
- **Configuration Management:** Base URL and endpoint settings are externalized.
- **Data-Driven Testing:** Test data is maintained in an external JSON file.
- **Reusable Models:** Book POJO represents the API book resource.
- **TestNG:** Used for test execution and data-driven testing.
- **Maven:** Used for dependency management and test execution.

## 6. Prerequisites

- Java JDK 17 or higher.
- Maven 3.8 or higher.
- IntelliJ IDEA or another Java IDE.
- Internet connection to access the API.

## 7. How to Run the Tests

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Allow Maven to download the required dependencies.
4. Run the following command from the project root directory:

```bash
mvn clean test
```

Alternatively, execute the `testng.xml` suite from IntelliJ IDEA.

## 8. Test Execution Results

The API automation suite was executed successfully.

- Total Executions: 4
- Passed: 4
- Failed: 0
- Errors: 0
- Skipped: 0

## 9. Notes

The FakeRESTApi may simulate create, update, and delete operations without permanently storing submitted data. Test validations therefore focus on the returned API responses.