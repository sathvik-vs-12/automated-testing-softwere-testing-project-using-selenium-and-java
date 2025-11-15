# Banking Automation Framework - Minimal Version

A simple, lightweight Selenium WebDriver test automation framework for banking login and fund transfer scenarios.

## Project Structure

```
src/
├── main/java/com/banking/pages/     # Page Object Model classes
│   ├── LoginPage.java
│   ├── DashboardPage.java
│   └── TransferPage.java
├── test/java/com/banking/tests/     # Test cases
│   ├── BaseTest.java                 # Base class for WebDriver setup
│   ├── LoginTests.java               # TC-01 to TC-04
│   └── TransferTests.java            # TC-05 to TC-07
└── test/resources/
    ├── bank.html                     # Fake banking website
    └── testng.xml                    # TestNG configuration
```

## Technologies

- **Java 11**
- **Selenium 4.15.0**
- **TestNG 7.4.0**
- **Maven 3.6+**

## Test Cases

### Login Tests (TC-01 to TC-04)

- **TC-01**: Successful login with valid credentials
- **TC-02**: Failed login with invalid password
- **TC-03**: Failed login with invalid username
- **TC-04**: Failed login with empty credentials

### Transfer Tests (TC-05 to TC-07)

- **TC-05**: Successful fund transfer
- **TC-06**: Transfer fails due to insufficient funds
- **TC-07**: Transfer fails with invalid amount (zero)

## Prerequisites

- Java 11 or higher
- Maven 3.6+
- Chrome browser (latest version)

## Setup & Run

### 1. Build the project

```bash
mvn clean compile
```

### 2. Run all tests

```bash
mvn test
```

### 3. Run specific test class

```bash
mvn test -Dtest=LoginTests
mvn test -Dtest=TransferTests
```

### 4. View test report

```bash
target/surefire-reports/index.html
```

## Test Credentials

**Username**: `parabank`  
**Password**: `password`

**Alternative user**:  
**Username**: `john`  
**Password**: `pass123`

## Project Statistics

- **Total Lines of Code**: ~700 (minimal)
- **Test Cases**: 7
- **Page Objects**: 3
- **Base Classes**: 1
- **Build Time**: ~2 seconds
- **Test Execution Time**: ~20 seconds

## Key Features

✅ Page Object Model (POM) design pattern  
✅ Simple and clean code  
✅ Data-driven approach  
✅ Fake banking website for testing  
✅ TestNG framework integration  
✅ Automatic test reporting  
✅ Easy to extend and maintain

## Design Pattern

```
Tests → Page Objects → WebDriver → Fake Website
```

## Quick Reference

| Command                      | Purpose         |
| ---------------------------- | --------------- |
| `mvn clean compile`          | Compile code    |
| `mvn test`                   | Run all tests   |
| `mvn test -Dtest=LoginTests` | Run login tests |
| `mvn clean install`          | Build JAR       |

## Notes

- Tests use a local HTML file (not a real website)
- Chrome driver is auto-managed by Selenium
- All tests are independent and can run in any order
- Test reports are generated in `target/surefire-reports/`

## License

This project is for educational purposes.
