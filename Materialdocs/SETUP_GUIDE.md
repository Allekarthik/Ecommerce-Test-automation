# Smart E-Commerce Test Automation Framework - Complete Setup Guide

## Project Overview
This project automates testing for a demo e-commerce website using Selenium, Java, and CI/CD pipelines.

## Prerequisites Checklist
- ✅ Windows OS
- ✅ Java JDK 21 installed
- ✅ VS Code installed
- ⬜ Maven (we'll install this)
- ⬜ Git (we'll install this)
- ⬜ Chrome browser

---

## STEP 1: Install Required Software

### 1.1 Install Git for Windows
1. Download from: https://git-scm.com/download/win
2. Run the installer
3. Use default settings (just keep clicking "Next")
4. Verify installation:
   - Open Command Prompt (Windows Key + R, type `cmd`, press Enter)
   - Type: `git --version`
   - You should see something like: `git version 2.x.x`

### 1.2 Install Maven
1. Download Maven from: https://maven.apache.org/download.cgi
   - Download the "Binary zip archive" (apache-maven-3.x.x-bin.zip)
2. Extract the zip file to `C:\Program Files\Apache\maven`
3. Set up Environment Variables:
   - Right-click "This PC" → Properties → Advanced System Settings → Environment Variables
   - Under "System Variables", click "New":
     - Variable name: `MAVEN_HOME`
     - Variable value: `C:\Program Files\Apache\maven\apache-maven-3.x.x`
   - Find "Path" variable, click "Edit", then "New", and add:
     - `%MAVEN_HOME%\bin`
4. Verify installation:
   - Open NEW Command Prompt
   - Type: `mvn --version`
   - You should see Maven version info

### 1.3 Verify Java Installation
1. Open Command Prompt
2. Type: `java -version`
3. You should see Java version 21
4. Type: `javac -version`
5. You should see Java compiler version 21

### 1.4 Install VS Code Extensions
Open VS Code and install these extensions:
1. "Extension Pack for Java" by Microsoft
2. "Test Runner for Java" by Microsoft
3. "Maven for Java" by Microsoft
4. "GitLens" by GitKraken (optional but helpful)

---

## STEP 2: Set Up Your Project

### 2.1 Create Project Directory
1. Open Command Prompt
2. Navigate to where you want your project:
   ```cmd
   cd C:\Users\YourUsername\Documents
   mkdir ecommerce-test-automation
   cd ecommerce-test-automation
   ```

### 2.2 Initialize Git Repository
```cmd
git init
git config user.name "Your Name"
git config user.email "your.email@example.com"
```

### 2.3 Create Maven Project Structure
I'll provide all the files you need. Create this folder structure:

```
ecommerce-test-automation/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── ecommerce/
│   │               ├── pages/
│   │               └── utils/
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── ecommerce/
│       │           └── tests/
│       └── resources/
├── test-output/
├── pom.xml
├── testng.xml
├── .gitignore
└── README.md
```

---

## STEP 3: Project Files Explained

### What Each File Does:

**pom.xml**: Maven configuration file - manages all dependencies (Selenium, TestNG, etc.)

**testng.xml**: TestNG suite configuration - defines which tests to run

**BasePage.java**: Parent class for all page objects - contains common methods

**LoginPage.java**: Page Object for login functionality

**SearchPage.java**: Page Object for product search

**CartPage.java**: Page Object for shopping cart

**CheckoutPage.java**: Page Object for checkout process

**BaseTest.java**: Base test class - sets up and tears down browser

**LoginTest.java**: Automated tests for login functionality

**SearchTest.java**: Automated tests for product search

**CartTest.java**: Automated tests for add to cart

**CheckoutTest.java**: Automated tests for checkout flow

---

## STEP 4: Running Your Tests Locally

### Run Tests from Command Line:
```cmd
mvn clean test
```

### Run Tests from VS Code:
1. Open VS Code in your project folder
2. Navigate to any test file (e.g., LoginTest.java)
3. You'll see "Run Test" / "Debug Test" buttons above each test method
4. Click "Run Test" to execute

### View Test Reports:
After running tests, open:
- `test-output/index.html` in your browser for TestNG reports

---

## STEP 5: Push to GitHub

### 5.1 Create GitHub Account
1. Go to https://github.com
2. Sign up for a free account

### 5.2 Create New Repository
1. Click "+" icon (top right) → "New repository"
2. Repository name: `ecommerce-test-automation`
3. Description: "Automated testing framework for e-commerce website"
4. Keep it Public
5. DON'T initialize with README (we already have one)
6. Click "Create repository"

### 5.3 Push Your Code
```cmd
git add .
git commit -m "Initial commit: E-commerce test automation framework"
git remote add origin https://github.com/YOUR_USERNAME/ecommerce-test-automation.git
git branch -M main
git push -u origin main
```

---

## STEP 6: Set Up CI/CD with GitHub Actions

### What is CI/CD?
Continuous Integration/Continuous Deployment - automatically runs your tests whenever you push code to GitHub.

### Setup:
1. I'll provide a GitHub Actions workflow file
2. It will automatically run tests on every push
3. You can see test results in the "Actions" tab on GitHub

---

## STEP 7: Demo Website for Testing

We'll use: **https://www.saucedemo.com/**

**Test Credentials:**
- Username: `standard_user`
- Password: `secret_sauce`

This is a free demo e-commerce site specifically built for testing practice.

---

## Common Issues & Solutions

### Issue: "mvn command not found"
**Solution**: Maven not in PATH. Redo Step 1.2, then restart Command Prompt

### Issue: "JAVA_HOME not set"
**Solution**: 
1. Right-click "This PC" → Properties → Advanced System Settings → Environment Variables
2. Add new System Variable:
   - Name: `JAVA_HOME`
   - Value: `C:\Program Files\Java\jdk-21` (or wherever Java 21 is installed)

### Issue: Tests fail with "ChromeDriver not found"
**Solution**: The code uses WebDriverManager which auto-downloads drivers. Ensure internet connection.

### Issue: Browser doesn't open
**Solution**: Install Chrome browser if not already installed

---

## Next Steps After Setup

1. **Understand the Code**: Read through each file with comments
2. **Run Sample Tests**: Execute tests locally to see them work
3. **Modify Tests**: Try changing test data or adding new test cases
4. **View Reports**: Check TestNG reports after test execution
5. **Push to GitHub**: Commit and push changes
6. **Watch CI/CD**: See tests run automatically on GitHub

---

## Project Features Showcase

✅ **Page Object Model (POM)**: Organized, maintainable code structure
✅ **Data-Driven Testing**: Tests with multiple data sets
✅ **Cross-Browser Testing**: Ready for Chrome, Firefox, Edge
✅ **Detailed Reporting**: TestNG HTML reports with screenshots
✅ **CI/CD Integration**: Automated testing on every commit
✅ **Best Practices**: Follows industry standards

---

## Manual Test Cases Document

I'll also provide a complete manual test cases document that you can use before automation.

---

## Tips for Success

1. **Start Small**: Run one test at a time first
2. **Read Error Messages**: They tell you exactly what's wrong
3. **Check Browser**: Make sure Chrome is up to date
4. **Ask Questions**: If stuck, error messages are your friend
5. **Practice**: Run tests multiple times to understand the flow

---

## Getting Help

- **Java Selenium Docs**: https://www.selenium.dev/documentation/
- **TestNG Docs**: https://testng.org/doc/documentation-main.html
- **Maven Docs**: https://maven.apache.org/guides/

---

**You're all set! Follow each step carefully, and you'll have a professional test automation framework running in no time.**
