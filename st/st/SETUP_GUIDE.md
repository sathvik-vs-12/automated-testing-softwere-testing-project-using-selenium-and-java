# Project Setup Guide

## ⚠️ Important: Prerequisites Installation

Before running this project, you need to install the following:

### 1. Java Development Kit (JDK) 11 or Higher

**Windows Installation**:

1. Download JDK from:

   - [Oracle JDK Download](https://www.oracle.com/java/technologies/downloads/#java11)
   - **OR** [Eclipse Adoptium (Free Alternative)](https://adoptium.net/temurin/releases/?version=11)

2. Run the installer and follow the installation wizard

3. **Important**: Note the installation path (e.g., `C:\Program Files\Java\jdk-11.0.x`)

4. Verify installation by opening PowerShell and running:

   ```powershell
   java -version
   javac -version
   ```

5. **Set JAVA_HOME environment variable**:

   - Right-click on "This PC" or "My Computer"
   - Click "Properties"
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Click "New" under "System variables"
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk-11` (your JDK path)
   - Click "OK"

6. **Add JAVA_HOME to PATH**:

   - In Environment Variables, find "Path" in System variables
   - Click "Edit"
   - Click "New"
   - Add: `%JAVA_HOME%\bin`
   - Click "OK"

7. **Restart PowerShell** and verify:
   ```powershell
   java -version
   ```

---

### 2. Apache Maven 3.6 or Higher

**Windows Installation**:

1. Download Maven from:

   - [Apache Maven Official Download](https://maven.apache.org/download.cgi)
   - Download "Binary zip archive"

2. Extract to a folder (e.g., `C:\apache-maven-3.9.x`)

3. **Set M2_HOME environment variable**:

   - Open Environment Variables (same as above)
   - Click "New" under "System variables"
   - Variable name: `M2_HOME`
   - Variable value: `C:\apache-maven-3.9.x` (your Maven path)
   - Click "OK"

4. **Add Maven to PATH**:

   - In Environment Variables, find "Path" in System variables
   - Click "Edit"
   - Click "New"
   - Add: `%M2_HOME%\bin`
   - Click "OK"

5. **Restart PowerShell** and verify:
   ```powershell
   mvn -version
   ```

Expected output:

```
Apache Maven 3.9.x (...)
Maven home: C:\apache-maven-3.9.x
Java version: 11.0.x
Java home: C:\Program Files\Java\jdk-11
```

---

### 3. Supported Web Browsers

Install one or more supported browsers:

- **Google Chrome**: [Download](https://www.google.com/chrome/) (Default & Recommended)
- **Mozilla Firefox**: [Download](https://www.mozilla.org/firefox/)
- **Microsoft Edge**: [Download](https://www.microsoft.com/edge)

WebDriverManager will automatically download the correct driver version for your browser.

---

## Project Setup Steps

### Step 1: Verify Prerequisites

Open PowerShell and run:

```powershell
# Verify Java
java -version

# Verify Maven
mvn -version

# Verify Git (optional, for version control)
git --version
```

### Step 2: Navigate to Project Directory

```powershell
cd C:\coding\college\st
```

### Step 3: Build the Project

Run this command to download dependencies and build:

```powershell
mvn clean install -DskipTests
```

Expected output (last lines):

```
[INFO] BUILD SUCCESS
[INFO] Total time: X.XXs
[INFO] Finished at: YYYY-MM-DDTHH:MM:SS
```

### Step 4: Run Tests

```powershell
# Run all tests
mvn clean test

# Or run specific test class
mvn test -Dtest=LoginTests
```

---

## Troubleshooting Setup Issues

### Issue: "mvn is not recognized"

**Solution**:

1. Verify Maven is installed: `mvn -version`
2. If not found, add `%M2_HOME%\bin` to PATH
3. Restart PowerShell

### Issue: "java: command not found"

**Solution**:

1. Verify Java is installed: `java -version`
2. If not found, add `%JAVA_HOME%\bin` to PATH
3. Restart PowerShell

### Issue: "JAVA_HOME is not set or does not point to a valid JDK"

**Solution**:

```powershell
# Check if JAVA_HOME is set
$env:JAVA_HOME

# Set JAVA_HOME temporarily for current session
$env:JAVA_HOME = "C:\Program Files\Java\jdk-11"

# Verify
java -version
```

### Issue: Maven downloads are slow

**Solution**: Edit `.m2/settings.xml`:

```bash
# Location: C:\Users\{YourUsername}\.m2\settings.xml
# Add a mirror for faster downloads
```

### Issue: "Cannot find Chrome driver"

**Solution**:

1. Install Google Chrome browser
2. WebDriverManager will automatically download the driver
3. If issue persists, try setting `HEADLESS=false` in `config.properties`

---

## IDE Setup (Optional)

### Using Visual Studio Code

1. Install "Extension Pack for Java":

   - Open VS Code
   - Go to Extensions
   - Search for "Extension Pack for Java"
   - Click "Install"

2. Open project:

   - File → Open Folder
   - Select `C:\coding\college\st`

3. Wait for Maven to index project

### Using IntelliJ IDEA

1. Open IntelliJ IDEA
2. File → Open
3. Select `C:\coding\college\st`
4. Trust the project
5. Wait for Maven to index

---

## Configuration for Your Environment

### Edit Test Configuration

Open `src/test/resources/config.properties` and adjust if needed:

```properties
# Change browser if needed
BROWSER=chrome          # or firefox, edge

# Set headless mode for CI/CD environments
HEADLESS=false         # set true for headless

# Adjust timeouts based on network speed
IMPLICIT_WAIT=10       # increase if tests fail with timeout
EXPLICIT_WAIT=15
PAGE_LOAD_TIMEOUT=30
```

---

## Running Tests from Different Locations

### Command Line (PowerShell)

```powershell
cd C:\coding\college\st

# Run all tests
mvn clean test

# Run with specific configuration
mvn clean test -DBROWSER=firefox -DHEADLESS=true
```

### Visual Studio Code

1. Install "Maven for Java" extension
2. Click Maven Explorer icon in left sidebar
3. Right-click project → Run
4. Or right-click test class → Run Tests

### IntelliJ IDEA

1. Right-click test class in Project Explorer
2. Select "Run" or "Run with Coverage"

---

## Next Steps

Once setup is complete:

1. ✅ Verify build: `mvn clean install -DskipTests`
2. ✅ Run tests: `mvn clean test`
3. ✅ View results: `target/surefire-reports/index.html`
4. 📖 Read: `README.md` for project details
5. 📋 Read: `TEST_DOCUMENTATION.md` for test case details

---

## Environment Setup Summary Checklist

- [ ] Java 11+ installed and JAVA_HOME set
- [ ] Maven 3.6+ installed and M2_HOME set
- [ ] Java added to PATH
- [ ] Maven added to PATH
- [ ] PowerShell restarted after setting environment variables
- [ ] Supported browser(s) installed (Chrome/Firefox/Edge)
- [ ] Project extracted/cloned to `C:\coding\college\st`
- [ ] `mvn -version` works in PowerShell
- [ ] `java -version` works in PowerShell
- [ ] `mvn clean install -DskipTests` completes successfully

---

## Quick Start Commands

Copy and paste these commands in PowerShell:

```powershell
# Navigate to project
cd C:\coding\college\st

# Build project (first time)
mvn clean install -DskipTests

# Run all tests
mvn clean test

# View results
start target\surefire-reports\index.html
```

---

**If you encounter any issues, refer to the Troubleshooting section or check the logs in `logs/automation.log`**
