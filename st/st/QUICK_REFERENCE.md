# Quick Reference Guide

## Project Overview

**Project Name**: Banking Automation Framework  
**Version**: 1.0.0  
**Framework**: Selenium WebDriver + TestNG  
**Language**: Java 11  
**Build Tool**: Maven 3.6+  
**Design Pattern**: Page Object Model (POM)  
**Demo Site**: ParaBank (parabank.parasoft.com)

---

## File Locations

### Configuration

```
src/test/resources/config.properties      - Test data & settings
src/main/resources/log4j.properties      - Logging configuration
src/test/resources/testng.xml           - Test suite configuration
```

### Page Objects

```
src/main/java/com/banking/automation/pages/
  ├── LoginPage.java                     - Login page interactions
  ├── AccountOverviewPage.java           - Account overview interactions
  └── TransferFundsPage.java             - Fund transfer interactions
```

### Tests

```
src/test/java/com/banking/automation/tests/
  ├── LoginTests.java                    - TC-01 to TC-04 tests
  └── TransferFundsTests.java            - TC-05 to TC-07 tests
```

### Utilities

```
src/main/java/com/banking/automation/utils/
  ├── ConfigManager.java                 - Load configuration
  ├── WaitUtil.java                      - Explicit wait methods
  └── ScreenshotUtil.java                - Screenshot capture
```

### Base Class

```
src/test/java/com/banking/automation/base/
  └── BaseTest.java                      - WebDriver setup/teardown
```

---

## Test Cases Summary

### Login Tests (TC-01 to TC-04)

| TC    | Title             | Type     | Status         |
| ----- | ----------------- | -------- | -------------- |
| TC-01 | Successful Login  | Positive | ✅ Implemented |
| TC-02 | Invalid Password  | Negative | ✅ Implemented |
| TC-03 | Invalid Username  | Negative | ✅ Implemented |
| TC-04 | Empty Credentials | Negative | ✅ Implemented |

### Transfer Tests (TC-05 to TC-07)

| TC    | Title                    | Type     | Status         |
| ----- | ------------------------ | -------- | -------------- |
| TC-05 | Successful Fund Transfer | Positive | ✅ Implemented |
| TC-06 | Insufficient Funds       | Negative | ✅ Implemented |
| TC-07 | Invalid Amount           | Negative | ✅ Implemented |

---

## Most Common Commands

### Build & Run

```bash
# First time setup (downloads dependencies)
mvn clean install -DskipTests

# Run all tests
mvn clean test

# Run specific test class
mvn test -Dtest=LoginTests

# Run specific test method
mvn test -Dtest=LoginTests#testSuccessfulLogin

# Run tests with headless mode
mvn clean test -DHEADLESS=true

# Run tests with Firefox
mvn clean test -DBROWSER=firefox
```

### View Results

```bash
# Open TestNG HTML report (Windows)
start target\surefire-reports\index.html

# View logs
type logs\automation.log

# View screenshots
explorer screenshots\
```

---

## Key Classes & Methods

### LoginPage

```java
navigateToLoginPage()           // Navigate to login URL
enterUsername(String username)  // Enter username
enterPassword(String password)  // Enter password
clickLoginButton()              // Click login button
login(String user, String pwd)  // Perform login
getErrorMessage()               // Get error message
getWelcomeMessage()            // Get welcome message
isLoginPageDisplayed()          // Check if login page visible
```

### AccountOverviewPage

```java
isAccountOverviewPageDisplayed()  // Check page visibility
getPageTitle()                    // Get page title
getTotalBalance()                 // Get total balance
clickTransferFundsLink()          // Navigate to transfer
clickLogoutLink()                 // Logout
getAccountBalance(String id)      // Get account balance
isUserLoggedIn()                  // Check login status
```

### TransferFundsPage

```java
isTransferFundsPageDisplayed()   // Check page visibility
selectFromAccount(String id)     // Select source account
selectToAccount(String id)       // Select dest account
enterTransferAmount(String amt)  // Enter amount
clickTransferButton()            // Click transfer
transferFunds(...)               // Complete transfer
getSuccessMessage()              // Get success message
getErrorMessage()                // Get error message
isErrorMessageDisplayed()        // Check error visibility
```

### BaseTest

```java
setUp()                          // Before each test (init browser)
tearDown()                       // After each test (close browser)
initializeDriver()               // Create WebDriver
captureScreenshot(String name)   // Screenshot on failure
getCurrentURL()                  // Get current URL
refreshPage()                    // Refresh page
```

### Utilities

```java
// ConfigManager
ConfigManager.getProperty(String key)
ConfigManager.getProperty(String key, String defaultValue)
ConfigManager.getIntProperty(String key)
ConfigManager.getBooleanProperty(String key)

// WaitUtil
WaitUtil.waitForElementVisible(driver, locator, seconds)
WaitUtil.waitForElementClickable(driver, locator, seconds)
WaitUtil.waitForElementPresent(driver, locator, seconds)
WaitUtil.waitForTextPresentInElement(driver, locator, text, seconds)

// ScreenshotUtil
ScreenshotUtil.captureScreenshot(driver, testName)
ScreenshotUtil.getScreenshotsDirectory()
```

---

## Configuration Properties

```properties
# Website URL
BASE_URL=https://parabank.parasoft.com/parabank/index.htm

# Demo Credentials
VALID_USERNAME=parabank
VALID_PASSWORD=password

# Browser Settings
BROWSER=chrome                  # chrome, firefox, edge
HEADLESS=false                  # true for headless mode
IMPLICIT_WAIT=10                # Implicit wait in seconds
EXPLICIT_WAIT=15                # Explicit wait in seconds
PAGE_LOAD_TIMEOUT=30            # Page load timeout in seconds

# Test Data
VALID_TRANSFER_AMOUNT=100
INVALID_TRANSFER_AMOUNT=999999
ZERO_TRANSFER_AMOUNT=0
NEGATIVE_TRANSFER_AMOUNT=-50

# Screenshot
TAKE_SCREENSHOT_ON_FAILURE=true
SCREENSHOT_PATH=screenshots/
```

---

## Test Data Management

### Login Credentials (Data Providers)

```java
// Valid credentials
{ "parabank", "password" }

// Invalid passwords
{ "parabank", "wrongPassword" }
{ "parabank", "123456" }

// Invalid usernames
{ "invalidUser", "password" }
{ "user123", "password" }
```

### Transfer Data (Data Providers)

```java
// Valid transfer
{ "13101", "13102", "100" }

// Invalid amounts
{ "13101", "13102", "0" }
{ "13101", "13102", "-50" }
{ "13101", "13102", "" }
```

---

## Locators Used

### LoginPage Locators

```xpath
// Username field
name="customer.username"

// Password field
name="customer.password"

// Login button
//input[@value='Log In']

// Error message
//p[@class='error']

// Welcome message
//h1[contains(text(), 'Welcome')]
```

### TransferFundsPage Locators

```xpath
// From account dropdown
id="fromAccount"

// To account dropdown
id="toAccount"

// Amount field
name="amount"

// Transfer button
//input[@value='Transfer']

// Success message
//p[contains(text(), 'Transfer Complete')]

// Error message
//p[@class='error']
```

---

## Logging Output Example

```
2025-11-07 14:30:45 [main] INFO  BaseTest - ========== Setting up test environment ==========
2025-11-07 14:30:45 [main] INFO  BaseTest - Initializing WebDriver - Browser: chrome, Headless: false
2025-11-07 14:30:48 [main] INFO  LoginPage - LoginPage initialized
2025-11-07 14:30:48 [main] INFO  LoginPage - Navigated to login page: https://...
2025-11-07 14:30:49 [main] INFO  LoginPage - Entered username: parabank
2025-11-07 14:30:49 [main] INFO  LoginPage - Entered password
2025-11-07 14:30:49 [main] INFO  LoginPage - Clicked login button
2025-11-07 14:30:51 [main] INFO  AccountOverviewPage - AccountOverviewPage initialized
2025-11-07 14:30:51 [main] INFO  LoginTests - TC-01 PASSED: User successfully logged in
```

---

## Error Handling

### Common Errors & Solutions

| Error                  | Cause                     | Solution                    |
| ---------------------- | ------------------------- | --------------------------- |
| TimeoutException       | Element not found         | Increase EXPLICIT_WAIT      |
| NoSuchElementException | Wrong locator             | Verify element locator      |
| WebDriverException     | Browser not installed     | Install Chrome/Firefox/Edge |
| MalformedURLException  | Invalid BASE_URL          | Check config.properties     |
| NullPointerException   | WebDriver not initialized | Check setUp() method        |

---

## Reporting Locations

| Report             | Location                             |
| ------------------ | ------------------------------------ |
| TestNG HTML Report | `target/surefire-reports/index.html` |
| Application Logs   | `logs/automation.log`                |
| Failed Screenshots | `screenshots/`                       |
| Test Output        | `target/surefire-reports/`           |

---

## Project Folder Structure

```
banking-automation-framework/
├── pom.xml
├── README.md
├── SETUP_GUIDE.md
├── TEST_DOCUMENTATION.md
├── QUICK_REFERENCE.md (this file)
├── .gitignore
├── src/
│   ├── main/
│   │   ├── java/com/banking/automation/
│   │   │   ├── pages/
│   │   │   └── utils/
│   │   └── resources/
│   └── test/
│       ├── java/com/banking/automation/
│       │   ├── base/
│       │   └── tests/
│       └── resources/
├── logs/
├── screenshots/
└── target/
```

---

## Dependencies Managed

| Dependency       | Version | Purpose            |
| ---------------- | ------- | ------------------ |
| Selenium         | 4.15.0  | Browser automation |
| TestNG           | 7.8.1   | Test framework     |
| WebDriverManager | 5.6.3   | Driver management  |
| Log4j            | 2.21.1  | Logging            |
| ExtentReports    | 5.0.9   | Advanced reporting |
| Apache POI       | 5.0.0   | Excel handling     |
| Gson             | 2.10.1  | JSON handling      |

---

## Testing Best Practices Used

✅ Page Object Model  
✅ Base Test Class  
✅ External Configuration  
✅ Data-Driven Testing (@DataProvider)  
✅ Explicit Waits (No Thread.sleep)  
✅ Proper Logging  
✅ Screenshot on Failure  
✅ TestNG Assertions  
✅ Exception Handling  
✅ Code Documentation

---

## Useful Links

- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [TestNG Documentation](https://testng.org/doc/)
- [Maven Documentation](https://maven.apache.org/guides/)
- [ParaBank Demo](https://parabank.parasoft.com/)
- [WebDriverManager](https://github.com/bonigarcia/webdrivermanager)
- [Log4j Documentation](https://logging.apache.org/log4j/2.x/)

---

## FAQ

**Q: How do I run tests in parallel?**  
A: Modify `testng.xml` to add `parallel="methods"` attribute.

**Q: How do I integrate with CI/CD?**  
A: Use `mvn clean test` in your pipeline; TestNG reports are auto-generated.

**Q: Can I use this framework for other websites?**  
A: Yes, create new Page classes and update BASE_URL in config.properties.

**Q: How do I extend the framework with new tests?**  
A: Create new page class → create test class extending BaseTest → use DataProviders.

**Q: Where are test reports?**  
A: `target/surefire-reports/index.html`

---

**For detailed information, refer to README.md and TEST_DOCUMENTATION.md**
