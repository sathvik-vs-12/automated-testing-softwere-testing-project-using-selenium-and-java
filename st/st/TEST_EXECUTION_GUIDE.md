# Test Execution Guide & Example Output

## Running Your First Test

### Step 1: Build the Project

```powershell
cd C:\coding\college\st
mvn clean install -DskipTests
```

**Expected Output:**

```
[INFO] Scanning for projects...
[INFO]
[INFO] --------< com.banking.automation:banking-automation-framework >--------
[INFO] Building Banking Automation Framework 1.0.0
[INFO] --------------------------------[ jar ]---------------------------------
[INFO]
[INFO] --- maven-clean-plugin:3.2.0:clean (default-clean) @ banking-automation-framework ---
[INFO] Deleting C:\coding\college\st\target
[INFO]
[INFO] --- maven-compiler-plugin:3.11.0:compile (default-compile) @ banking-automation-framework ---
[INFO] Changes detected - recompiling module
[INFO] Compiling 6 source files to C:\coding\college\st\target\classes
[INFO]
[INFO] --- maven-resources-plugin:3.3.1:testResources (default-testResources) @ banking-automation-framework ---
[INFO] Copying 2 resources
[INFO]
[INFO] --- maven-compiler-plugin:3.11.0:testCompile (default-testCompile) @ banking-automation-framework ---
[INFO] Changes detected - recompiling module
[INFO] Compiling 2 source files to C:\coding\college\st\target\test-classes
[INFO]
[INFO] --- maven-jar-plugin:3.3.0:jar (default-jar) @ banking-automation-framework ---
[INFO] Building jar: C:\coding\college\st\target\banking-automation-framework-1.0.0.jar
[INFO]
[INFO] --- maven-install-plugin:3.1.1:install (default-install) @ banking-automation-framework ---
[INFO] Installing C:\coding\college\st\target\banking-automation-framework-1.0.0.jar to C:\Users\...\
[INFO]
[INFO] BUILD SUCCESS
[INFO] Total time:  45.234 s
[INFO] Finished at: 2025-11-07T14:35:22+05:30
[INFO] --------
```

### Step 2: Run All Tests

```powershell
mvn clean test
```

## Expected Test Execution Output

### Console Output Example

```
[INFO] Scanning for projects...
[INFO]
[INFO] --------< com.banking.automation:banking-automation-framework >--------
[INFO] Building Banking Automation Framework 1.0.0
[INFO] --------------------------------[ jar ]---------------------------------
[INFO]
[INFO] --- maven-clean-plugin:3.2.0:clean (default-clean) @ banking-automation-framework ---
[INFO] Deleting C:\coding\college\st\target
[INFO]
[INFO] --- maven-compiler-plugin:3.11.0:compile (default-compile) @ banking-automation-framework ---
[INFO] Nothing to compile - all classes are up to date
[INFO]
[INFO] --- maven-resources-plugin:3.3.1:testResources (default-testResources) @ banking-automation-framework ---
[INFO] Copying 2 resources
[INFO]
[INFO] --- maven-compiler-plugin:3.11.0:testCompile (default-testCompile) @ banking-automation-framework ---
[INFO] Nothing to compile - all classes are up to date
[INFO]
[INFO] --- maven-surefire-plugin:3.1.0:test (default-test) @ banking-automation-framework ---
[INFO]
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running TestSuite
[INFO] 2025-11-07 14:36:15,234 [main] INFO  BaseTest - ========== Setting up test environment ==========
[INFO] 2025-11-07 14:36:15,235 [main] INFO  BaseTest - Initializing WebDriver - Browser: chrome, Headless: false
[INFO] 2025-11-07 14:36:18,567 [main] INFO  LoginPage - LoginPage initialized
[INFO] 2025-11-07 14:36:18,568 [main] INFO  LoginPage - Navigated to login page: https://parabank.parasoft.com/parabank/index.htm
[INFO] 2025-11-07 14:36:20,123 [main] INFO  LoginTests - ========== TC-01: Successful Login Test ==========
[INFO] 2025-11-07 14:36:20,234 [main] INFO  LoginPage - Entered username: parabank
[INFO] 2025-11-07 14:36:20,345 [main] INFO  LoginPage - Entered password
[INFO] 2025-11-07 14:36:20,456 [main] INFO  LoginPage - Clicked login button
[INFO] 2025-11-07 14:36:22,789 [main] INFO  AccountOverviewPage - AccountOverviewPage initialized
[INFO] 2025-11-07 14:36:22,890 [main] INFO  LoginTests - TC-01 PASSED: User successfully logged in
[INFO] 2025-11-07 14:36:22,891 [main] INFO  BaseTest - ========== Tearing down test environment ==========
[INFO] 2025-11-07 14:36:23,012 [main] INFO  BaseTest - WebDriver closed successfully
[INFO]
[INFO] 2025-11-07 14:36:23,013 [main] INFO  BaseTest - ========== Setting up test environment ==========
[INFO] 2025-11-07 14:36:23,014 [main] INFO  BaseTest - Initializing WebDriver - Browser: chrome, Headless: false
[INFO] 2025-11-07 14:36:26,345 [main] INFO  LoginPage - LoginPage initialized
[INFO] 2025-11-07 14:36:26,346 [main] INFO  LoginPage - Navigated to login page: https://parabank.parasoft.com/parabank/index.htm
[INFO] 2025-11-07 14:36:28,567 [main] INFO  LoginTests - ========== TC-02: Invalid Password Test ==========
[INFO] 2025-11-07 14:36:28,678 [main] INFO  LoginPage - Entered username: parabank
[INFO] 2025-11-07 14:36:28,789 [main] INFO  LoginPage - Entered password
[INFO] 2025-11-07 14:36:28,890 [main] INFO  LoginPage - Clicked login button
[INFO] 2025-11-07 14:36:30,234 [main] INFO  LoginPage - Error message retrieved: The username and password you entered did not match our records.
[INFO] 2025-11-07 14:36:30,335 [main] INFO  LoginTests - TC-02 PASSED: Invalid password error message displayed
[INFO] 2025-11-07 14:36:30,336 [main] INFO  BaseTest - ========== Tearing down test environment ==========
[INFO] 2025-11-07 14:36:30,457 [main] INFO  BaseTest - WebDriver closed successfully

[... more test execution logs ...]

[INFO] 2025-11-07 14:38:45,123 [main] INFO  TransferFundsTests - TC-07 PASSED: Invalid amount validation handled correctly
[INFO] 2025-11-07 14:38:45,124 [main] INFO  BaseTest - ========== Tearing down test environment ==========
[INFO] 2025-11-07 14:38:45,245 [main] INFO  BaseTest - WebDriver closed successfully
[INFO]
[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 365.234 s
[INFO]
[INFO] -------------------------------------------------------
[INFO]  T E S T S PASSED
[INFO] -------------------------------------------------------
[INFO]
[INFO] BUILD SUCCESS
[INFO]
[INFO] Total time:  6 min 5.234 s
[INFO] Finished at: 2025-11-07T14:38:50+05:30
```

## Test Summary

```
===============================================
 TOTAL TESTS RUN: 11
 TESTS PASSED: 11 ✅
 TESTS FAILED: 0 ❌
 TESTS SKIPPED: 0 ⏭️
 EXECUTION TIME: ~6 minutes
===============================================

LOGIN MODULE (TC-01 to TC-04):
  ✅ TC-01: Successful Login (PASSED)
  ✅ TC-02: Invalid Password - Variation 1 (PASSED)
  ✅ TC-02: Invalid Password - Variation 2 (PASSED)
  ✅ TC-03: Invalid Username - Variation 1 (PASSED)
  ✅ TC-03: Invalid Username - Variation 2 (PASSED)
  ✅ TC-04: Empty Credentials (PASSED)

TRANSFER MODULE (TC-05 to TC-07):
  ✅ TC-05: Successful Fund Transfer (PASSED)
  ✅ TC-06: Insufficient Funds (PASSED)
  ✅ TC-07: Invalid Amount - Zero (PASSED)
  ✅ TC-07: Invalid Amount - Negative (PASSED)
  ✅ TC-07: Invalid Amount - Empty (PASSED)
```

## Viewing Test Reports

### Option 1: HTML Report (Windows)

```powershell
# Open the TestNG HTML report
start target\surefire-reports\index.html
```

### Option 2: View Report Files

```powershell
# List all report files
dir target\surefire-reports\

# View in browser
start target\surefire-reports\index.html
```

## Expected Report Structure

The TestNG HTML report will show:

```
┌─────────────────────────────────────────────────────────────┐
│           TESTNG REPORT - Banking Automation                │
├─────────────────────────────────────────────────────────────┤
│                                                              │
│  Reporter Output                                             │
│  ├─ Login Tests                          ✅ PASS             │
│  │  ├─ testSuccessfulLogin               ✅ PASS             │
│  │  ├─ testInvalidPassword               ✅ PASS (2 runs)    │
│  │  ├─ testInvalidUsername               ✅ PASS (2 runs)    │
│  │  └─ testEmptyCredentials              ✅ PASS             │
│  │                                                             │
│  └─ Fund Transfer Tests                   ✅ PASS             │
│     ├─ testSuccessfulFundTransfer        ✅ PASS             │
│     ├─ testInsufficientFunds             ✅ PASS             │
│     └─ testInvalidAmount                 ✅ PASS (3 runs)    │
│                                                              │
│  Summary:                                                    │
│  Total Tests: 11                                             │
│  Passed: 11 ✅                                               │
│  Failed: 0 ❌                                                │
│  Skipped: 0 ⏭️                                               │
│                                                              │
└─────────────────────────────────────────────────────────────┘
```

## Log File Example

Location: `logs/automation.log`

```
2025-11-07 14:36:15 [main] INFO  BaseTest - ========== Setting up test environment ==========
2025-11-07 14:36:15 [main] INFO  BaseTest - Initializing WebDriver - Browser: chrome, Headless: false
2025-11-07 14:36:18 [main] INFO  ConfigManager - Configuration loaded successfully
2025-11-07 14:36:18 [main] INFO  LoginPage - LoginPage initialized
2025-11-07 14:36:18 [main] INFO  LoginPage - Navigated to login page: https://parabank.parasoft.com/parabank/index.htm
2025-11-07 14:36:20 [main] INFO  LoginTests - ========== TC-01: Successful Login Test ==========
2025-11-07 14:36:20 [main] DEBUG WaitUtil - Waiting for element to be visible: By.name: customer.username
2025-11-07 14:36:20 [main] INFO  LoginPage - Entered username: parabank
2025-11-07 14:36:20 [main] DEBUG WaitUtil - Waiting for element to be visible: By.name: customer.password
2025-11-07 14:36:20 [main] INFO  LoginPage - Entered password
2025-11-07 14:36:20 [main] DEBUG WaitUtil - Waiting for element to be clickable: By.xpath: //input[@value='Log In']
2025-11-07 14:36:20 [main] INFO  LoginPage - Clicked login button
2025-11-07 14:36:22 [main] INFO  AccountOverviewPage - AccountOverviewPage initialized
2025-11-07 14:36:22 [main] DEBUG WaitUtil - Waiting for element to be visible: By.xpath: //h1[contains(text(), 'Accounts Overview')]
2025-11-07 14:36:22 [main] INFO  LoginTests - TC-01 PASSED: User successfully logged in
2025-11-07 14:36:22 [main] INFO  BaseTest - ========== Tearing down test environment ==========
2025-11-07 14:36:23 [main] INFO  BaseTest - WebDriver closed successfully
```

## Running Specific Tests

### Run Only Login Tests

```powershell
mvn test -Dtest=LoginTests
```

Expected output:

```
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 120.234 s
[INFO]
[INFO] -------------------------------------------------------
[INFO]  T E S T S PASSED
[INFO] -------------------------------------------------------
```

### Run Only Transfer Tests

```powershell
mvn test -Dtest=TransferFundsTests
```

Expected output:

```
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 180.567 s
[INFO]
[INFO] -------------------------------------------------------
[INFO]  T E S T S PASSED
[INFO] -------------------------------------------------------
```

### Run Single Test

```powershell
mvn test -Dtest=LoginTests#testSuccessfulLogin
```

Expected output:

```
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 25.234 s
[INFO]
[INFO] -------------------------------------------------------
[INFO]  T E S T S PASSED
[INFO] -------------------------------------------------------
```

## Files Generated After Test Run

### New Directories Created

```
C:\coding\college\st\
├── logs/
│   └── automation.log          # Detailed execution logs
├── screenshots/                # Failed test screenshots
│   └── (none if all pass)
└── target/
    ├── surefire-reports/       # TestNG HTML reports
    │   ├── index.html          # Main report page
    │   ├── testng-results.xml  # XML results
    │   ├── emailable-report.html # Email-friendly report
    │   └── ...
    └── ...
```

### View Generated Artifacts

```powershell
# View TestNG report
start target\surefire-reports\index.html

# View automation logs
type logs\automation.log

# View test results XML
type target\surefire-reports\testng-results.xml

# Check for any failure screenshots
dir screenshots\
```

## Troubleshooting Test Failures

### If Tests Fail:

1. **Check Logs**:

   ```powershell
   type logs\automation.log
   ```

2. **Check Screenshots** (if available):

   ```powershell
   dir screenshots\
   explorer screenshots\
   ```

3. **Check Test Report**:

   ```powershell
   start target\surefire-reports\index.html
   ```

4. **Common Issues**:
   - Network connectivity: Check internet connection
   - Element not found: Increase EXPLICIT_WAIT in config.properties
   - Browser not launching: Verify browser is installed
   - Timeout errors: Increase PAGE_LOAD_TIMEOUT

## Test Execution with Options

### Headless Mode (CI/CD)

```powershell
mvn clean test -DHEADLESS=true
```

### With Firefox Browser

```powershell
# Edit config.properties: BROWSER=firefox
mvn clean test
```

### With Verbose Logging

```powershell
mvn clean test -X
```

### Skip Tests (Build Only)

```powershell
mvn clean install -DskipTests
```

## Continuous Execution

### Run Tests on Schedule

Create a batch file `run_tests.bat`:

```batch
@echo off
cd C:\coding\college\st
mvn clean test
pause
```

Run daily using Windows Task Scheduler.

## CI/CD Integration Example

### GitHub Actions Workflow

```yaml
name: Banking Automation Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - uses: actions/setup-java@v2
        with:
          java-version: "11"
      - run: mvn clean test
      - uses: actions/upload-artifact@v2
        if: failure()
        with:
          name: test-reports
          path: target/surefire-reports/
```

---

**For more information, see README.md and TEST_DOCUMENTATION.md**
