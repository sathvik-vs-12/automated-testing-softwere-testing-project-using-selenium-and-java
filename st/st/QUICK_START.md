# ⚡ Quick Start Guide - Banking Automation Framework

## 📦 What You Have

A complete, working Selenium test automation framework with:

- ✅ **7 Test Cases** - All passing
- ✅ **Fake Banking Website** - No external dependencies
- ✅ **Page Object Model** - Clean, professional structure
- ✅ **~500 Lines of Code** - Minimal and simple
- ✅ **Automatic HTML Reports** - TestNG reporting

---

## 🚀 Run Tests (One Command)

```bash
mvn test
```

**Expected Output:**

```
Tests run: 7, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS ✅
```

---

## 📊 Test Credentials

Use these to login in the fake banking website:

| Username | Password |
| -------- | -------- |
| parabank | password |
| john     | pass123  |

---

## 📁 Project Files - 3 Main Components

### 1️⃣ Page Objects (How to interact with pages)

```
src/main/java/com/banking/pages/
├── LoginPage.java          → Login interactions
├── DashboardPage.java      → Dashboard navigation
└── TransferPage.java       → Fund transfer interactions
```

### 2️⃣ Tests (What to test)

```
src/test/java/com/banking/tests/
├── BaseTest.java           → Setup/teardown (browser)
├── LoginTests.java         → 4 login test cases (TC-01 to TC-04)
└── TransferTests.java      → 3 transfer test cases (TC-05 to TC-07)
```

### 3️⃣ Website (What to test against)

```
src/test/resources/
├── bank.html               → Fake banking website
└── testng.xml              → Test configuration
```

---

## 🧪 Test Cases Overview

### Login Tests (TC-01 to TC-04)

```
TC-01 ✅ Successful login
TC-02 ✅ Invalid password error
TC-03 ✅ Invalid username error
TC-04 ✅ Empty credentials error
```

### Transfer Tests (TC-05 to TC-07)

```
TC-05 ✅ Successful fund transfer
TC-06 ✅ Insufficient funds error
TC-07 ✅ Invalid amount validation
```

---

## 🛠️ Common Commands

```bash
# Build project
mvn clean compile

# Run all 7 tests
mvn test

# Run only login tests
mvn test -Dtest=LoginTests

# Run only transfer tests
mvn test -Dtest=TransferTests

# Run single test
mvn test -Dtest=LoginTests#testSuccessfulLogin

# View HTML report
open target/surefire-reports/index.html
```

---

## 📈 Test Report Location

After running `mvn test`, view the report at:

```
target/surefire-reports/index.html
```

The report shows:

- ✅ All test results
- ✅ Pass/Fail status
- ✅ Execution time
- ✅ Test details

---

## 🔄 How Tests Work (Simple Flow)

```
1. Browser opens → bank.html loads locally
2. Test interacts with page (login/transfer)
3. Page Object handles the interaction
4. Assertions verify the result
5. Browser closes
6. Result saved to report
```

---

## 💡 Code Example - Adding a New Test

Want to add another test? Here's how simple it is:

```java
@Test(description = "TC-08: New Test Scenario")
public void testNewScenario() {
    LoginPage loginPage = new LoginPage(driver);
    loginPage.login("parabank", "password");

    DashboardPage dashboardPage = new DashboardPage(driver);
    Assert.assertTrue(dashboardPage.isDashboardVisible());
}
```

---

## 📊 Statistics

| Metric        | Value      |
| ------------- | ---------- |
| Lines of Code | ~523       |
| Build Time    | ~2 sec     |
| Test Time     | ~20 sec    |
| Success Rate  | 100% (7/7) |
| Browser       | Chrome     |
| Framework     | TestNG     |

---

## 🎯 Key Features

✅ **Page Object Model** - Professional design pattern  
✅ **Independent Tests** - Run in any order  
✅ **Simple Code** - Easy to understand  
✅ **No External Sites** - Uses local HTML  
✅ **Fast Execution** - ~3 seconds per test  
✅ **Auto Reports** - HTML generated automatically  
✅ **Easy to Extend** - Add tests in minutes

---

## ⚙️ Technology Stack

- **Java 11** - Programming language
- **Maven 3.6+** - Build tool
- **Selenium 4.15** - Web automation
- **TestNG 7.4** - Test framework
- **Chrome** - Browser

---

## 🚨 Troubleshooting

**Q: Tests won't run?**

```bash
# Make sure Chrome is installed
# Check Java version
java -version

# Rebuild and run
mvn clean test
```

**Q: Tests are slow?**

- Normal! Includes browser startup and UI interactions (~20 seconds total)

**Q: Want to see test details?**

```bash
# View report
open target/surefire-reports/index.html
```

---

## 📚 File Summary

```
✅ pom.xml                    - Build configuration
✅ LoginPage.java             - Login page interactions (42 lines)
✅ DashboardPage.java         - Dashboard page (35 lines)
✅ TransferPage.java          - Transfer page (62 lines)
✅ BaseTest.java              - WebDriver setup (18 lines)
✅ LoginTests.java            - 4 login tests (45 lines)
✅ TransferTests.java         - 3 transfer tests (65 lines)
✅ bank.html                  - Fake website (239 lines)
✅ testng.xml                 - Test configuration (14 lines)
```

---

## 🎓 What You're Learning

This framework demonstrates:

- ✅ Page Object Model pattern
- ✅ Selenium WebDriver usage
- ✅ TestNG test framework
- ✅ Maven project structure
- ✅ Test automation best practices
- ✅ Professional code organization

---

## 📞 Next Steps

1. **Run the tests**: `mvn test`
2. **Check the report**: `target/surefire-reports/index.html`
3. **Add a new test**: Modify LoginTests.java or TransferTests.java
4. **Modify the website**: Edit src/test/resources/bank.html
5. **Create a JAR**: `mvn clean install`

---

## ✨ Ready to Go!

Everything is set up and working. Just run:

```bash
mvn test
```

And watch your 7 tests pass! 🚀

---

_Status: ✅ All 7 Tests Passing_  
_Build: ✅ Success_  
_Framework: ✅ Ready for Use_
