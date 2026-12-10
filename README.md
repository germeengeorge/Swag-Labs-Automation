# Swag Labs Automation

A Java-based UI test automation framework for [Sauce Demo](https://www.saucedemo.com/), built to automate end-to-end e-commerce workflows using Selenium WebDriver and TestNG.

The framework follows the **Page Object Model (POM)** design pattern and includes reusable utilities, parallel test execution, Allure reporting, automated screenshots, and structured logging.

## Features

- **Authentication Testing:** Valid, invalid, and empty login credentials.
- **Product Testing:** Product listing, sorting, filtering, and product details.
- **Cart:** Add-to-cart and remove-from-cart scenarios.
- **Checkout:** End-to-end checkout flow and checkout field validation.
- **Cross-Browser Testing:** Chrome, Edge, and Firefox support.
- **Parallel Execution:** Parallel test execution using TestNG.
- **Screenshots:** Automatic screenshots for passed, failed, and skipped tests.
- **Reporting:** Allure HTML reports with test execution details and attachments.
- **Logging:** Structured logging using Log4j2.
- **Data-Driven Testing:** JSON-based test data and properties-based configuration.

## Tech Stack

- Java
- Selenium WebDriver
- TestNG
- Maven
- Allure
- Log4j2
- JSONPath / JSON Simple

## Project Structure

```text
SwagLabsAutomation
│
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── Drivers             # Browser setup and driver management
│   │   │   │   ├── AbstractDriver.java
│   │   │   │   ├── Browser.java
│   │   │   │   ├── ChromeFactory.java
│   │   │   │   ├── EdgeFactory.java
│   │   │   │   ├── FirefoxFactory.java
│   │   │   │   ├── GUIDriver.java
│   │   │   │   └── WebDriverProvider.java
│   │   │   ├── Listeners           # TestNG lifecycle hooks
│   │   │   │   └── ITestNGListener.java
│   │   │   ├── Pages               # Page Object Model classes
│   │   │   │   ├── CartPage.java
│   │   │   │   ├── CheckoutPage.java
│   │   │   │   ├── HomePage.java
│   │   │   │   └── LoginPage.java
│   │   │   ├── Utils               # Shared framework utilities
│   │   │   │   ├── Actions         # Browser and element interactions
│   │   │   │   │   ├── BrowserActions.java
│   │   │   │   │   ├── ElementActions.java
│   │   │   │   │   └── FrameActions.java
│   │   │   │   ├── DataReader      # Configuration and test data readers
│   │   │   │   │   ├── JsonReader.java
│   │   │   │   │   └── PropertyReader.java
│   │   │   │   ├── Reports         # Allure reporting helpers
│   │   │   │   │   ├── AllureAttachment.java
│   │   │   │   │   ├── AllureBinary.java
│   │   │   │   │   ├── AllureEnvironment.java
│   │   │   │   │   ├── AllureGenerator.java
│   │   │   │   │   └── AllureStepParameterHelper.java
│   │   │   │   ├── logs            # Logging helpers
│   │   │   │   │   └── LogsUtils.java
│   │   │   │   ├── FilesUtils.java
│   │   │   │   ├── OSUtils.java
│   │   │   │   ├── ScreenshotUtils.java
│   │   │   │   ├── TerminalUtils.java
│   │   │   │   ├── TimeUtils.java
│   │   │   │   └── WaitBot.java
│   │   │   └── Validations         # Assertion helpers
│   │   │       ├── Assertion.java
│   │   │       ├── BaseAssertion.java
│   │   │       └── SoftAssertion.java
│   │   │
│   │   └── resources
│   │       ├── META-INF
│   │       │   └── services
│   │       │       └── org.testng.ITestNGListener
│   │       ├── allure.properties
│   │       ├── config.properties
│   │       └── log4j2.properties
│   │
│   └── test
│       ├── java
│   │       └── Tests               # TestNG test cases
│       │       ├── BaseTest.java
│       │       ├── CartTest.java
│       │       ├── CheckoutTest.java
│       │       ├── HomeTest.java
│       │       └── LoginTest.java
│       │
│       └── resources
│           └── TestData
│               └── data.json
│
├── .gitignore
├── pom.xml                       
├── README.md                     
└── RunParallel.xml              
```

## Configuration

Update `src/main/resources/config.properties` before execution:

```properties
browserType=edge
baseUrl=https://www.saucedemo.com/
DefaultWait=10
PolingInterval=200
executionType=LocalHeadless
```

Test data is maintained in `src/test/resources/TestData/data.json`.

### Test Data

Test data is maintained separately in:

`src/test/resources/TestData/data.json`

The project uses JSON and properties files to manage test data and execution settings.

## Allure Reporting

Integrated Allure for generating detailed HTML test execution reports.

TestNG listener automatically attempts to generate and open the Allure report after test execution.

To control automatic report opening, update the following property in:

`src/main/resources/allure.properties`

```properties
OpenAllureReportAfterExecution=true
```

