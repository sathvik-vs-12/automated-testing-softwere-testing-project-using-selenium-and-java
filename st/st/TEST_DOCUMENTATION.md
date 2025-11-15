# Test Case Documentation

## Module 1: Login & Authentication Tests

### TC-01: Positive - Successful Login

**Objective**: Verify that a user with valid credentials can successfully log in and is redirected to the Account Overview page.

**Pre-requisites**:

- Valid demo account credentials
- Login page is accessible
- Network connectivity is available

**Test Data**:

- Username: `parabank`
- Password: `password`

**Test Steps**:

1. Navigate to login page
2. Verify login page is displayed
3. Enter valid username "parabank"
4. Enter valid password "password"
5. Click "Login" button
6. Wait for page redirect

**Expected Results**:

- User is redirected to Account Overview page
- "Accounts Overview" heading is displayed
- No error messages are shown
- Logout link is visible (indicating successful login)

**Test File**: `src/test/java/com/banking/automation/tests/LoginTests.java`
**Test Method**: `testSuccessfulLogin()`
**Data Provider**: `validLoginCredentials`

---

### TC-02: Negative - Invalid Password

**Objective**: Verify that login fails when valid username is combined with invalid password, and appropriate error message is displayed.

**Pre-requisites**:

- Valid username exists
- Login page is accessible

**Test Data**:

- Username: `parabank` (valid)
- Passwords: `wrongPassword`, `123456` (invalid)

**Test Steps**:

1. Navigate to login page
2. Verify login page is displayed
3. Enter username "parabank"
4. Enter invalid password
5. Click "Login" button
6. Wait for response

**Expected Results**:

- Error message containing "username" or "password" is displayed
- User remains on login page
- No account overview page is displayed
- Login button is still clickable

**Test File**: `src/test/java/com/banking/automation/tests/LoginTests.java`
**Test Method**: `testInvalidPassword()`
**Data Provider**: `invalidPasswordCredentials`
**Data Variations**: 2

---

### TC-03: Negative - Invalid Username

**Objective**: Verify that login fails when valid password is combined with invalid username, and appropriate error message is displayed.

**Pre-requisites**:

- Valid password exists
- Login page is accessible

**Test Data**:

- Usernames: `invalidUser`, `user123` (invalid)
- Password: `password` (valid)

**Test Steps**:

1. Navigate to login page
2. Verify login page is displayed
3. Enter invalid username
4. Enter valid password "password"
5. Click "Login" button
6. Wait for response

**Expected Results**:

- Error message containing "username" or "password" is displayed
- User remains on login page
- No account overview page is displayed

**Test File**: `src/test/java/com/banking/automation/tests/LoginTests.java`
**Test Method**: `testInvalidUsername()`
**Data Provider**: `invalidUsernameCredentials`
**Data Variations**: 2

---

### TC-04: Negative - Empty Credentials

**Objective**: Verify that login fails when both username and password fields are empty.

**Pre-requisites**:

- Login page is accessible

**Test Data**:

- Username: (empty)
- Password: (empty)

**Test Steps**:

1. Navigate to login page
2. Verify login page is displayed
3. Leave username field empty
4. Leave password field empty
5. Click "Login" button
6. Wait for response

**Expected Results**:

- Error message is displayed
- User remains on login page
- Account overview page is not displayed
- Both input fields are still visible and empty

**Test File**: `src/test/java/com/banking/automation/tests/LoginTests.java`
**Test Method**: `testEmptyCredentials()`
**Data Provider**: None (single test case)

---

## Module 2: Fund Transfer Tests

### TC-05: Positive - Successful Fund Transfer

**Objective**: Verify that a logged-in user can successfully transfer funds between two accounts and account balances are updated correctly.

**Pre-requisites**:

- User must be logged in (prerequisite login via `@BeforeMethod`)
- Account Overview page is displayed
- At least two transfer-enabled accounts exist
- Source account has sufficient funds

**Test Data**:

- From Account: `13101`
- To Account: `13102`
- Transfer Amount: `$100`

**Test Steps**:

1. User is logged in (prerequisite)
2. Navigate to Transfer Funds page
3. Verify Transfer Funds page is displayed
4. Get initial balance of source account (13101)
5. Get initial balance of destination account (13102)
6. Select source account (13101) from dropdown
7. Select destination account (13102) from dropdown
8. Enter transfer amount: 100
9. Click "Transfer" button
10. Wait for transfer completion

**Expected Results**:

- "Transfer Complete" success message is displayed
- Page shows transfer confirmation details
- Source account balance decreases by $100
- Destination account balance increases by $100
- Transfer ID/reference number is generated

**Test File**: `src/test/java/com/banking/automation/tests/TransferFundsTests.java`
**Test Method**: `testSuccessfulFundTransfer()`
**Data Provider**: `validTransferData`

---

### TC-06: Negative - Insufficient Funds

**Objective**: Verify that transfer fails with appropriate error message when attempting to transfer more than the account balance.

**Pre-requisites**:

- User must be logged in (prerequisite login via `@BeforeMethod`)
- Transfer Funds page is accessible

**Test Data**:

- From Account: `13101`
- To Account: `13102`
- Transfer Amount: `$999,999` (exceeds available balance)

**Test Steps**:

1. User is logged in (prerequisite)
2. Navigate to Transfer Funds page
3. Verify Transfer Funds page is displayed
4. Get initial balance of source account
5. Select source account
6. Select destination account
7. Enter transfer amount greater than available balance (999999)
8. Click "Transfer" button
9. Wait for response

**Expected Results**:

- Error message containing "sufficient" or "funds" is displayed
- Source account balance remains unchanged
- Destination account balance remains unchanged
- No transfer is processed
- Transfer Funds page is still displayed

**Test File**: `src/test/java/com/banking/automation/tests/TransferFundsTests.java`
**Test Method**: `testInsufficientFunds()`
**Data Provider**: None (single test case)

---

### TC-07: Negative - Invalid Amount

**Objective**: Verify that transfer fails when invalid amounts are entered (zero, negative, or empty).

**Pre-requisites**:

- User must be logged in (prerequisite login via `@BeforeMethod`)
- Transfer Funds page is accessible

**Test Data**:

- From Account: `13101`
- To Account: `13102`
- Invalid Amounts: `0`, `-50`, `` (empty)

**Test Steps** (for each amount variation):

1. User is logged in (prerequisite)
2. Navigate to Transfer Funds page
3. Verify Transfer Funds page is displayed
4. Select source account
5. Select destination account
6. Enter invalid amount (0, -50, or leave empty)
7. Click "Transfer" button
8. Wait for response

**Expected Results**:

- Error message or validation message is displayed OR
- User remains on Transfer Funds page (no transfer executed)
- Account balances are not changed
- Page remains in same state, ready for new entry

**Test File**: `src/test/java/com/banking/automation/tests/TransferFundsTests.java`
**Test Method**: `testInvalidAmount()`
**Data Provider**: `invalidAmountData`
**Data Variations**: 3

---

## Test Execution Summary

| Module                 | Test Cases | Total Scenarios\* | Execution Time   |
| ---------------------- | ---------- | ----------------- | ---------------- |
| Login & Authentication | 4          | 6                 | ~2-3 minutes     |
| Fund Transfer          | 3          | 5                 | ~3-4 minutes     |
| **Total**              | **7**      | **11**            | **~5-7 minutes** |

\*Total scenarios = Base test cases + DataProvider variations

## Test Environment Configuration

**Testing Environment**: ParaBank Demo Application

- **URL**: https://parabank.parasoft.com/parabank/index.htm
- **Browser**: Chrome (configurable: Firefox, Edge)
- **Implicit Wait**: 10 seconds
- **Explicit Wait**: 15 seconds
- **Page Load Timeout**: 30 seconds

## Test Execution Commands

### Execute All Tests

```bash
mvn clean test
```

### Execute Specific Module

```bash
# Login tests only
mvn test -Dtest=LoginTests

# Transfer tests only
mvn test -Dtest=TransferFundsTests
```

### Execute Specific Test Case

```bash
mvn test -Dtest=LoginTests#testSuccessfulLogin
mvn test -Dtest=TransferFundsTests#testSuccessfulFundTransfer
```

### Execute with Custom Configuration

```bash
# Headless mode
mvn clean test -DHEADLESS=true

# Firefox browser
mvn clean test -DBROWSER=firefox

# Verbose logging
mvn clean test -X
```

## Reporting

### TestNG Report

Location: `target/surefire-reports/index.html`

### Application Logs

Location: `logs/automation.log`

- Contains detailed execution logs
- Useful for debugging test failures

### Screenshots

Location: `screenshots/`

- Captures on test failure (if enabled)
- Named format: `{TestName}_{timestamp}.png`

## Test Success Criteria

✅ **Passed Test**:

- All assertions pass
- Expected behavior matches actual behavior
- No exceptions or errors
- Test completes within timeout

❌ **Failed Test**:

- Any assertion fails
- Unexpected exception occurs
- Timeout waiting for element
- Element state doesn't match expected

## Known Issues & Limitations

1. **Banking Demo Site Limitations**:

   - Site may be temporarily unavailable
   - Account data may reset periodically
   - Some features may have restrictions

2. **Environmental Factors**:

   - Internet connectivity required
   - Browser compatibility varies
   - System performance affects timing

3. **Framework Limitations**:
   - Single-threaded execution (parallel execution not configured)
   - Screenshots only on failure (not on success)
   - Limited to supported browsers (Chrome, Firefox, Edge)

---

**Last Updated**: November 2025
**Framework Version**: 1.0.0
