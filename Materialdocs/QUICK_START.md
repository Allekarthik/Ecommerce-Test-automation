# 🚀 QUICK START GUIDE - Get Running in 15 Minutes!

## ⚡ Fast Track Setup (Windows + VS Code + Java 21)

### Step 1: Verify Prerequisites (2 mins)
Open Command Prompt and run:
```cmd
java -version
```
✅ Should see Java 21

---

### Step 2: Install Git (3 mins)
1. Download: https://git-scm.com/download/win
2. Run installer with default settings
3. Verify:
```cmd
git --version
```

---

### Step 3: Install Maven (5 mins)

**Download:**
1. Go to: https://maven.apache.org/download.cgi
2. Download: `apache-maven-3.9.x-bin.zip`

**Extract:**
3. Extract to: `C:\Program Files\Apache\maven\`

**Set Environment Variables:**
4. Press `Windows Key`, type "environment variables"
5. Click "Edit the system environment variables"
6. Click "Environment Variables" button
7. Under "System Variables", click "New":
   - Variable name: `MAVEN_HOME`
   - Variable value: `C:\Program Files\Apache\maven\apache-maven-3.9.x` (your version)
8. Find "Path" variable, click "Edit"
9. Click "New"
10. Add: `%MAVEN_HOME%\bin`
11. Click OK on all windows

**Verify:**
12. **CLOSE and reopen** Command Prompt
13. Run:
```cmd
mvn --version
```
✅ Should see Maven version

---

### Step 4: Create Your Project (2 mins)

**Option A: Clone from GitHub (if you already pushed)**
```cmd
cd C:\Users\YourName\Documents
git clone https://github.com/YOUR_USERNAME/ecommerce-test-automation.git
cd ecommerce-test-automation
```

**Option B: Create Locally (recommended for now)**
```cmd
cd C:\Users\YourName\Documents
mkdir ecommerce-test-automation
cd ecommerce-test-automation
```

Then copy all the files I've provided into this folder, maintaining this structure:

```
ecommerce-test-automation/
├── src/
│   ├── main/java/com/ecommerce/pages/
│   │   ├── BasePage.java
│   │   ├── LoginPage.java
│   │   ├── ProductsPage.java
│   │   ├── CartPage.java
│   │   └── CheckoutPage.java
│   └── test/java/com/ecommerce/tests/
│       ├── BaseTest.java
│       ├── LoginTest.java
│       ├── SearchTest.java
│       ├── CartTest.java
│       └── CheckoutTest.java
├── pom.xml
├── testng.xml
└── .gitignore
```

---

### Step 5: Install Dependencies (3 mins)

In the project folder, run:
```cmd
mvn clean install -DskipTests
```

This downloads Selenium, TestNG, and all dependencies. ⏰ Takes 2-3 minutes.

---

### Step 6: Run Your First Test! (1 min)

```cmd
mvn test -Dtest=LoginTest#testValidLogin
```

🎉 **Watch the browser open automatically and test the login!**

---

## 🎯 Quick Commands Reference

### Run All Tests
```cmd
mvn clean test
```

### Run Specific Test Class
```cmd
mvn test -Dtest=LoginTest
mvn test -Dtest=CartTest
mvn test -Dtest=CheckoutTest
```

### Run Single Test Method
```cmd
mvn test -Dtest=LoginTest#testValidLogin
```

### Run in Different Browser
```cmd
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge
```

### View Test Reports
After running tests, open in browser:
```
test-output/index.html
```

---

## 🔧 VS Code Setup (Optional but Recommended)

### Install Extensions:
1. Open VS Code
2. Go to Extensions (Ctrl+Shift+X)
3. Install:
   - "Extension Pack for Java" by Microsoft
   - "Test Runner for Java" by Microsoft
   - "Maven for Java" by Microsoft

### Open Project:
```
File → Open Folder → Select 'ecommerce-test-automation'
```

### Run Tests in VS Code:
1. Navigate to any test file (e.g., `LoginTest.java`)
2. You'll see "Run Test" buttons above each `@Test` method
3. Click to run individual tests
4. View results in VS Code test panel

---

## 🐛 Troubleshooting

### "mvn not recognized"
❌ Problem: Maven not in PATH
✅ Solution: Redo Step 3, then **close and reopen** Command Prompt

### "JAVA_HOME not set"
❌ Problem: Java environment variable missing
✅ Solution:
1. Right-click "This PC" → Properties → Advanced → Environment Variables
2. New System Variable:
   - Name: `JAVA_HOME`
   - Value: `C:\Program Files\Java\jdk-21` (your Java path)
3. Close and reopen Command Prompt

### "ChromeDriver not found"
❌ Problem: Driver not downloaded
✅ Solution: This shouldn't happen! WebDriverManager auto-downloads.
   - Check internet connection
   - Ensure Chrome browser is installed

### Tests Fail
❌ Problem: Website might be down or tests need adjustment
✅ Solution:
1. Visit https://www.saucedemo.com manually
2. Try login with: `standard_user` / `secret_sauce`
3. If site works, re-run tests

---

## 📝 First Time Checklist

- [ ] Java 21 installed and verified
- [ ] Git installed and verified
- [ ] Maven installed and verified
- [ ] Project folder created
- [ ] All files copied to correct locations
- [ ] Dependencies downloaded (`mvn clean install`)
- [ ] First test executed successfully
- [ ] Test report viewed in browser
- [ ] VS Code extensions installed (optional)
- [ ] Project opened in VS Code (optional)

---

## 🎓 What You Just Built

✅ Professional test automation framework  
✅ Page Object Model design pattern  
✅ 40+ automated test cases  
✅ TestNG integration  
✅ Maven build management  
✅ Cross-browser testing capability  
✅ Detailed test reporting  
✅ CI/CD ready (GitHub Actions)  

---

## 📚 Next Steps

1. **Explore the Code**: Read through each file to understand the structure
2. **Run Different Tests**: Try all test classes
3. **Modify Tests**: Change test data, add assertions
4. **Create New Tests**: Practice writing your own test cases
5. **Push to GitHub**: Version control your work
6. **Set Up CI/CD**: Configure GitHub Actions
7. **Add to Resume**: Showcase this project!

---

## 💡 Pro Tips

1. **Always run `mvn clean` before `mvn test`** - Ensures fresh build
2. **Check test reports after every run** - Learn from failures
3. **One test at a time initially** - Understand each test
4. **Comment your code** - Good practice for collaboration
5. **Git commit frequently** - Save your progress

---

## 🆘 Need Help?

**Common Resources:**
- Selenium Docs: https://selenium.dev/documentation
- TestNG Docs: https://testng.org/doc
- Maven Docs: https://maven.apache.org

**Error Messages:**
- Read them carefully - they usually tell you exactly what's wrong
- Google the error message
- Check Stack Overflow

---

## ✅ Success Criteria

You'll know it's working when:
1. ✅ `mvn test` runs without errors
2. ✅ Browser opens automatically
3. ✅ You see tests executing in the browser
4. ✅ Console shows "BUILD SUCCESS"
5. ✅ Test report opens in browser
6. ✅ You see pass/fail statistics

---

**Time Investment: ~15 minutes**  
**Payoff: Professional portfolio project + Interview-ready skills**  

🎉 **Happy Testing!**
