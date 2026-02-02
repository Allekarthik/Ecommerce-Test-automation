# 🛒 Smart E-Commerce Test Automation Framework

A comprehensive test automation framework for e-commerce websites using Selenium WebDriver, Java, TestNG, and CI/CD integration.

## 📋 Table of Contents
- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Running Tests](#running-tests)
- [Test Reports](#test-reports)
- [CI/CD Integration](#cicd-integration)
- [Manual Test Cases](#manual-test-cases)

## 🎯 Overview

This project demonstrates a complete end-to-end testing lifecycle for an e-commerce application, following industry best practices and Agile methodologies. It includes manual test cases, automated Selenium scripts, and CI/CD pipeline integration.

**Demo Website:** [https://www.saucedemo.com](https://www.saucedemo.com)

## ✨ Features

- ✅ **Page Object Model (POM)** - Organized and maintainable code structure
- ✅ **Data-Driven Testing** - Tests with multiple data sets
- ✅ **Cross-Browser Testing** - Support for Chrome, Firefox, Edge
- ✅ **Detailed Reporting** - TestNG HTML reports with test results
- ✅ **CI/CD Integration** - Automated testing with GitHub Actions
- ✅ **Best Practices** - Follows industry standards and design patterns
- ✅ **Comprehensive Test Coverage** - Login, Search, Cart, Checkout flows

## 🛠 Tech Stack

| Technology | Purpose |
|------------|---------|
| **Java 21** | Programming Language |
| **Selenium WebDriver** | Browser Automation |
| **TestNG** | Testing Framework |
| **Maven** | Build & Dependency Management |
| **WebDriverManager** | Automatic Driver Management |
| **GitHub Actions** | CI/CD Pipeline |
| **ExtentReports** | Enhanced Test Reporting |

## 📁 Project Structure

```
ecommerce-test-automation/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── ecommerce/
│   │               ├── pages/          # Page Object Model classes
│   │               │   ├── BasePage.java
│   │               │   ├── LoginPage.java
│   │               │   ├── ProductsPage.java
│   │               │   ├── CartPage.java
│   │               │   └── CheckoutPage.java
│   │               └── utils/          # Utility classes
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── ecommerce/
│       │           └── tests/          # Test classes
│       │               ├── BaseTest.java
│       │               ├── LoginTest.java
│       │               ├── SearchTest.java
│       │               ├── CartTest.java
│       │               └── CheckoutTest.java
│       └── resources/                  # Test resources
├── test-output/                        # TestNG reports
├── .github/
│   └── workflows/
│       └── maven.yml                   # GitHub Actions workflow
├── pom.xml                            # Maven configuration
├── testng.xml                         # TestNG suite configuration
├── .gitignore                         # Git ignore rules
└── README.md                          # Project documentation
```

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

- **Java JDK 21** - [Download](https://www.oracle.com/java/technologies/downloads/)
- **Maven 3.8+** - [Download](https://maven.apache.org/download.cgi)
- **Git** - [Download](https://git-scm.com/downloads)
- **Chrome Browser** - Latest version
- **VS Code** (recommended) - [Download](https://code.visualstudio.com/)

### Verify Installations

```cmd
java -version
mvn --version
git --version
```

## 🚀 Installation

### 1. Clone the Repository

```cmd
git clone https://github.com/YOUR_USERNAME/ecommerce-test-automation.git
cd ecommerce-test-automation
```

### 2. Install Dependencies

```cmd
mvn clean install -DskipTests
```

This will download all required dependencies defined in `pom.xml`.

## ▶️ Running Tests

### Run All Tests

```cmd
mvn clean test
```

### Run Specific Test Class

```cmd
mvn test -Dtest=LoginTest
mvn test -Dtest=CartTest
```

### Run with Different Browser

```cmd
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge
```

### Run from TestNG XML

```cmd
mvn test -DsuiteXmlFile=testng.xml
```

### Run from VS Code

1. Open the project in VS Code
2. Navigate to any test file
3. Click "Run Test" above the test method
4. Or right-click on test class → "Run Java"

## 📊 Test Reports

After test execution, reports are generated in:

### TestNG HTML Report
- Location: `test-output/index.html`
- Open in browser to view detailed results
- Includes: Pass/Fail status, execution time, error messages

### Console Output
- Real-time test execution logs
- Detailed assertion messages
- Error stack traces for debugging

## 🔄 CI/CD Integration

This project uses **GitHub Actions** for continuous integration.

### How It Works

1. **Trigger**: Tests run automatically on every push/pull request to `main` branch
2. **Environment**: Tests execute on Ubuntu with Java 21 and Chrome
3. **Reports**: Test results visible in GitHub Actions tab
4. **Notifications**: Build status badges show pass/fail status

### View CI/CD Results

1. Go to your GitHub repository
2. Click on "Actions" tab
3. Select the latest workflow run
4. View test results and logs

### CI/CD Configuration

See `.github/workflows/maven.yml` for pipeline configuration.

## 📝 Manual Test Cases

Comprehensive manual test cases are documented in `MANUAL_TEST_CASES.md`:

- **Login Tests** (8 test cases)
- **Product Search Tests** (10 test cases)
- **Cart Tests** (10 test cases)
- **Checkout Tests** (12 test cases)

**Total: 40 Manual Test Cases** covering all critical user journeys.

## 🧪 Test Coverage

### Login Module
- Valid login scenarios
- Invalid credentials validation
- Empty field validations
- Locked user handling

### Product Search/Browse Module
- Product listing verification
- Sorting functionality (A-Z, Z-A, Price)
- Product information display
- Navigation flows

### Shopping Cart Module
- Add/Remove products
- Cart persistence
- Product information accuracy
- Multiple item handling

### Checkout Module
- Complete checkout flow
- Form validation
- Price calculations
- Order confirmation
- Cancel operations

## 🎯 Best Practices Implemented

1. **Page Object Model (POM)** - Separation of page elements and test logic
2. **DRY Principle** - Reusable methods in BasePage and BaseTest
3. **Meaningful Assertions** - Clear assertion messages for easy debugging
4. **Explicit Waits** - Robust element synchronization
5. **Test Independence** - Each test can run independently
6. **Descriptive Naming** - Clear test and method names
7. **Comments** - Well-documented code
8. **Version Control** - Git with meaningful commit messages

## 🐛 Troubleshooting

### Issue: ChromeDriver not found
**Solution**: WebDriverManager automatically downloads drivers. Ensure internet connection.

### Issue: Tests fail with timeout
**Solution**: Increase wait time in BasePage or check internet connectivity.

### Issue: Maven dependencies not downloading
**Solution**: Run `mvn clean install -U` to force update.

### Issue: Port already in use
**Solution**: Close other Selenium/browser instances.

## 📧 Test Credentials

For **saucedemo.com**:
- Username: `standard_user`
- Password: `secret_sauce`

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is created for educational purposes.

## 👨‍💻 Author

**Your Name**
- GitHub: [@yourusername](https://github.com/yourusername)
- LinkedIn: [Your LinkedIn](https://linkedin.com/in/yourprofile)

## 🙏 Acknowledgments

- Selenium WebDriver Documentation
- TestNG Documentation
- Maven Documentation
- Sauce Labs for providing saucedemo.com

---

**Happy Testing! 🚀**
