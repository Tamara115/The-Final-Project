# Veli.store Automation Project
#### Educational Final Project - BDD Test Automation Framework


## Project Overview
This project is a test automation framework for  [Veli.store]()  (e-commerce website) and DummyJSON for API.
The project demonstrates automated testing for Web UI functionality and REST API endpoints.



## Technologies used:
- **Java**  - programming language
- **Selenium WebDriver** - browser Automation
- **testNg** - test execution framework
- **Maven** - project management and build tool
- **Cucumber(BDD)**- BDD framework for writing tests in Gherkin
- **RestAssured** -  API testing library
- **Cucumber HTML Reports** - reporting
- **WebDriverManager** — automatic browser driver management

## Project Features
### UI Automation

#### Automated UI tests cover:

- User Login functionality
- Product Search functionality
- cart functionality (add/remove products)

#### _Tests include both positive and negative scenarios._


### API Automation

API tests are implemented using RestAssured and verify the DummyJSON API.

#### Endpoint used:
https://dummyjson.com


## Project Structure
``` 
src
├── main
│   └── java
│       └── store.veli
│
│
├── test
│   └── java
│   │    └── store.veli
│   │       ├── Driver
│   │       │     DriverManager
│   │       ├── Hooks
│   │       │     Hooks 
│   │       ├── Runner
│   │       │     TestRunner
│   │       ├── Steps
│   │       │    ApiSteps
│   │       │    CartSteps
│   │       │    LoginSteps
│   │       │    SearchSteps
│   │       ├── Utils
│   │       │     ApiManager 
│   │       │     ConfigReader 
│   │       │     Utils 
│   │
│   │
│   └── resources
│       └── Features
│           ApiDemo.feature
│           VeliCart.feature
│           VeliLogin.feature
│           VeliSearch.feature

```
## Configuration
For configuration use `config.properties`

The configuration is read using the ConfigReader utility class.

## For Installation
Install dependencies:
`mvn clean install `

## Run tests using mvn command
To execute all tests:
`mvn clean test`

## Reports

After test execution, Cucumber HTML reports are generated in: `target/cucumber-reports.html`


## Author

Automation QA training project.