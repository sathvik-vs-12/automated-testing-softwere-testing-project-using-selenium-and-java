# Banking Automation Framework

A robust, maintainable, and scalable test automation framework built with **Selenium WebDriver** and **Java**. This framework automates critical user scenarios for an online banking application, focusing on Login and Fund Transfer functionalities using the **Page Object Model (POM)** design pattern.

## 📋 Project Overview

This project provides automated testing for a demo banking application covering:

### Module 1: User Login & Authentication

- **TC-01**: Successful Login (Positive)
- **TC-02**: Invalid Password (Negative)
- **TC-03**: Invalid Username (Negative)
- **TC-04**: Empty Credentials (Negative)

### Module 2: Fund Transfer

- **TC-05**: Successful Fund Transfer (Positive)
- **TC-06**: Insufficient Funds (Negative)
- **TC-07**: Invalid Amount (Zero or Negative) (Negative)

## ⚠️ Important Notice

This framework uses **ParaBank** (a public demo banking application) for testing purposes. **Never use a live banking website** as it violates terms of service and can lead to account/IP blocking.

- **Demo Application URL**: [ParaBank - parabank.parasoft.com](https://parabank.parasoft.com/parabank/index.htm)
- **Alternative**: [Guru99 Demo Bank - demo.guru99.com/v4/](https://demo.guru99.com/v4/)

## 🛠️ Technical Stack

| Technology         | Version | Purpose                       |
| ------------------ | ------- | ----------------------------- |
| Java               | 11      | Programming Language          |
| Selenium WebDriver | 4.15.0  | Browser Automation            |
| TestNG             | 7.8.1   | Testing Framework             |
| Maven              | 3.x     | Build & Dependency Management |
| Log4j              | 2.21.1  | Logging                       |
| ExtentReports      | 5.0.9   | Advanced Reporting            |
| WebDriverManager   | 5.6.3   | Automatic Driver Management   |

## 📁 Project Structure

```
banking-automation-framework/
├── pom.xml                                    # Maven POM file with dependencies
├── README.md                                  # This file
├── .github/
│   └── copilot-instructions.md               # Copilot customization
├── src/
│   ├── main/
│   │   ├── java/com/banking/automation/
│   │   │   ├── pages/                        # Page Object Classes
│   │   │   │   ├── LoginPage.java
│   │   │   │   ├── AccountOverviewPage.java
│   │   │   │   └── TransferFundsPage.java
│   │   │   └── utils/                        # Utility Classes
│   │   │       ├── ConfigManager.java        # Configuration management
│   │   │       ├── ScreenshotUtil.java       # Screenshot capture utility
│   │   │       └── WaitUtil.java             # Explicit wait utilities
│   │   └── resources/
│   │       └── log4j.properties              # Logging configuration
│   ├── test/
│   │   ├── java/com/banking/automation/
│   │   │   ├── base/
│   │   │   │   └── BaseTest.java             # Base test class with setup/teardown
│   │   │   └── tests/
│   │   │       ├── LoginTests.java           # Login test cases (TC-01 to TC-04)
│   │   │       └── TransferFundsTests.java   # Transfer test cases (TC-05 to TC-07)
│   │   └── resources/
│   │       ├── config.properties             # Test configuration
│   │       └── testng.xml                    # TestNG configuration
├── logs/                                     # Application logs directory
├── screenshots/                              # Failed test screenshots
└── target/                                   # Build artifacts
```

## 🏗️ Design Pattern: Page Object Model (POM)

The framework strictly follows the **Page Object Model** design pattern:

### Key Components:

1. **Page Classes** (in `src/main/java/com/banking/automation/pages/`)

   - Encapsulate all page elements and actions
   - Contain WebElement locators using `@FindBy` annotations
   - Provide methods for user interactions
   - No direct assertions in page classes

2. **Test Classes** (in `src/test/java/com/banking/automation/tests/`)

   - Contain only test logic and assertions
   - Call methods from page classes
   - Never use `driver.findElement()` directly
   - Use TestNG annotations

3. **Base Test Class** (in `src/test/java/com/banking/automation/base/`)
   - Handles WebDriver initialization and teardown
   - Configures implicit waits and page timeouts
   - Manages browser setup and cleanup

## 📋 Test Coverage

### Login Tests (LoginTests.java)

```
TC-01: Successful Login
  ✓ Navigate to homepage
  ✓ Enter valid credentials
  ✓ Verify redirect to Account Overview page
  ✓ Verify welcome message displayed

TC-02: Invalid Password
  ✓ Enter valid username with invalid password
  ✓ Verify error message displayed
  ✓ Verify user remains on login page

TC-03: Invalid Username
  ✓ Enter invalid username with valid password
  ✓ Verify error message displayed
  ✓ Verify user remains on login page

TC-04: Empty Credentials
  ✓ Leave both fields blank
  ✓ Verify error message displayed
  ✓ Verify user remains on login page
```

### Fund Transfer Tests (TransferFundsTests.java)

```
TC-05: Successful Fund Transfer
  ✓ Login successfully
  ✓ Navigate to Transfer Funds page
  ✓ Get initial account balances
  ✓ Select source and destination accounts
  ✓ Enter valid transfer amount
  ✓ Verify success message
  ✓ Verify balance updates are correct

TC-06: Insufficient Funds
  ✓ Login successfully
  ✓ Attempt transfer with amount > available balance
  ✓ Verify error message displayed
  ✓ Verify no balance changes

TC-07: Invalid Amount
  ✓ Attempt transfer with $0 amount
  ✓ Attempt transfer with negative amount
  ✓ Verify validation error displayed
```

## 🔧 Configuration

All test data and configuration are externalized in `src/test/resources/config.properties`:

```properties
# Demo Banking Website
BASE_URL=https://parabank.parasoft.com/parabank/index.htm

# Valid Test Credentials
VALID_USERNAME=parabank
VALID_PASSWORD=password

# Browser Configuration
BROWSER=chrome              # Options: chrome, firefox, edge
HEADLESS=false             # Set true for headless mode
IMPLICIT_WAIT=10           # Seconds
EXPLICIT_WAIT=15           # Seconds
PAGE_LOAD_TIMEOUT=30       # Seconds

# Transfer Test Data
VALID_TRANSFER_AMOUNT=100
INVALID_TRANSFER_AMOUNT=999999

# Screenshot Configuration
TAKE_SCREENSHOT_ON_FAILURE=true
SCREENSHOT_PATH=screenshots/
```

## 📊 Data-Driven Testing

The framework uses **TestNG's @DataProvider** for data-driven testing:

- **LoginTests**: Multiple invalid passwords and usernames
- **TransferFundsTests**: Various transfer amounts (valid, invalid, edge cases)

This allows running the same test with different data sets without code duplication.

## 📸 Screenshot & Reporting

### Automatic Screenshot Capture

- Screenshots are automatically captured when tests fail
- Stored in `screenshots/` directory with timestamp
- Filename format: `{TestName}_{timestamp}.png`

### Test Reports

1. **TestNG Default Report**: Generated in `target/surefire-reports/`
2. **ExtentReports** (Optional): For more detailed and visual reports

## 🚀 Prerequisites

Before running the tests, ensure you have:

1. **Java Development Kit (JDK) 11** or higher

   ```bash
   java -version
   ```

2. **Apache Maven 3.6** or higher

   ```bash
   mvn -version
   ```

3. **Internet Connection** (for WebDriverManager to download drivers)

4. **Supported Browsers**:
   - Google Chrome (default)
   - Mozilla Firefox
   - Microsoft Edge

## 💻 Installation & Setup

### Step 1: Clone or Extract the Project

```bash
cd c:\coding\college\st
```

### Step 2: Verify Maven Installation

```bash
mvn -version
```

### Step 3: Install Dependencies

```bash
mvn clean install
```

This command:

- Cleans any previous builds
- Downloads all dependencies
- Compiles source code
- Runs tests (if configured)

## ▶️ Running Tests

### Run All Tests

```bash
mvn clean test
```

### Run Specific Test Suite

```bash
mvn test -Dtest=LoginTests
```

### Run Specific Test Case

```bash
mvn test -Dtest=LoginTests#testSuccessfulLogin
```

### Run with Headless Browser

Edit `config.properties` and set `HEADLESS=true`, then:

```bash
mvn clean test
```

### Run with Different Browser

Edit `config.properties` and change `BROWSER=firefox` (or `edge`), then:

```bash
mvn clean test
```

## 📈 Viewing Test Reports

### TestNG HTML Report

After running tests, view the report:

```bash
target/surefire-reports/index.html
```

### Logs

Application logs are saved in:

```bash
logs/automation.log
```

### Screenshots

Failed test screenshots are saved in:

```bash
screenshots/
```

## 🔍 Logging Configuration

Logging is configured in `src/main/resources/log4j.properties`:

- **Log Level**: DEBUG for automation logs, INFO for general logs
- **Output**: Both console and file (`logs/automation.log`)
- **Format**: Timestamp, thread, level, class, and message

## 🛡️ Best Practices Implemented

✅ **Page Object Model (POM)**

- Separate page classes for each page
- Centralized element locators
- Reusable page methods

✅ **Base Test Class**

- Common setup and teardown
- WebDriver initialization
- Automatic wait configuration

✅ **Externalized Test Data**

- Configuration in `.properties` files
- DataProviders for data-driven testing
- No hardcoded credentials

✅ **Explicit Waits**

- WaitUtil class for all wait operations
- No dependency on arbitrary sleep() calls
- Proper timeout handling

✅ **Error Handling & Logging**

- Comprehensive logging with Log4j
- Try-catch blocks with proper error messages
- Screenshot capture on failures

✅ **Assertions**

- TestNG assertions for all validations
- Clear assertion messages for debugging

✅ **Test Organization**

- Logical test grouping by modules
- Descriptive test names
- Proper test documentation

## 🐛 Troubleshooting

### Issue: "WebDriver not found"

**Solution**: Run `mvn clean install` to download WebDriver via WebDriverManager

### Issue: "Browser not launching"

**Solution**:

- Check browser installation
- Verify browser version compatibility
- Try `HEADLESS=true` in config.properties

### Issue: "Element not found"

**Solution**:

- Increase `EXPLICIT_WAIT` in config.properties
- Verify page loaded completely
- Check element locators are correct

### Issue: "Tests timing out"

**Solution**:

- Increase `PAGE_LOAD_TIMEOUT` in config.properties
- Check internet connection
- Verify demo site is accessible

## 🔗 Demo Banking Website Details

### ParaBank

- **URL**: https://parabank.parasoft.com/parabank/index.htm
- **Default Credentials**: username: `parabank`, password: `password`
- **Purpose**: Free, public demo banking application for testing

### Features

- Login functionality
- Account management
- Fund transfer
- Bill pay
- Loan services

## 📚 Further Enhancements

Potential improvements for this framework:

1. **ExtentReports Integration**: Add more detailed visual reports
2. **Parallel Execution**: Configure tests to run in parallel
3. **API Testing**: Add REST API automation
4. **Database Validation**: Verify database changes after transfers
5. **Performance Testing**: Measure page load times
6. **Cross-browser Testing**: Automated testing on multiple browsers
7. **Mobile Testing**: Extend to mobile browser testing
8. **CI/CD Integration**: Jenkins/GitHub Actions integration

## 📝 Contributing

When adding new test cases:

1. Create corresponding page objects in `pages/` directory
2. Add test methods to appropriate test class
3. Use DataProviders for parameterized tests
4. Add comprehensive logging
5. Update README with new test cases
6. Ensure all tests pass before committing

## 📄 License

This project is provided as-is for educational and testing purposes.

## ✉️ Support

For issues or questions:

1. Check the Troubleshooting section
2. Review the logs in `logs/automation.log`
3. Check screenshot in `screenshots/` for visual debugging

---

**Happy Testing! 🎉**
