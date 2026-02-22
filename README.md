# 🚀 PetStore API Automation Framework

## 📌 Project Overview

This project is a REST API Automation Framework developed using **Java,
Rest Assured, TestNG, and Maven**.

The framework automates CRUD operations for the Swagger PetStore User
API and follows a modular, scalable, and industry-standard automation
design.

It supports: - Data-Driven Testing (Excel-based) - Structured Logging
(Log4j2) - HTML Reporting (Extent Reports) - Maven-based execution -
Clean layered architecture

------------------------------------------------------------------------

## 🏗 Framework Architecture

PetStoreAutomation │ ├── src/test/java │ ├── api.endpoints → API request
methods (CRUD operations) │ ├── api.payload → POJO classes for request
bodies │ ├── api.test → Test classes (UserTests, DDTests) │ ├──
api.utilities → ExcelUtility, DataProviders, Logging, Extent │ ├──
src/test/resources │ └── log4j2.xml → Logging configuration │ ├──
TestData1 │ └── UserData.xlsx → Test data file │ ├── logs │ └──
automation.log → Execution logs │ ├── reports │ └── ExtentReport.html →
Execution report │ ├── testng.xml → TestNG suite configuration └──
pom.xml → Maven configuration

------------------------------------------------------------------------

## 🧪 Test Coverage

The framework automates the following User API operations:

-   Create User (POST)
-   Get User (GET)
-   Update User (PUT)
-   Delete User (DELETE)

Validation includes: - Status code verification - Response body
validation - Data consistency checks - Logging verification

------------------------------------------------------------------------

## 🛠 Technology Stack

-   Java 17
-   Rest Assured
-   TestNG
-   Maven
-   Log4j2
-   Extent Reports
-   Apache POI
-   Java Faker

------------------------------------------------------------------------

## ▶️ How To Run The Project

### Run Using Maven (Recommended)

mvn clean test

This will: - Compile the project - Execute testng.xml - Generate logs -
Generate Extent report

------------------------------------------------------------------------

## 📁 Reports & Logs

### Extent Report

reports/ExtentReport.html

### Logs

logs/automation.log

------------------------------------------------------------------------

## 📊 Data-Driven Testing

Test data is maintained in: TestData1/UserData.xlsx

The framework reads Excel data using Apache POI and executes tests
dynamically using TestNG DataProviders.

------------------------------------------------------------------------

## 🚀 Future Enhancements

-   CI/CD Integration (Jenkins)
-   Environment-based configuration support
-   Parallel test execution
-   JSON schema validation
-   Docker containerization

------------------------------------------------------------------------

## 👩‍💻 Author

Deepa Jangid\
Automation Test Engineer
