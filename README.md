# Janitri Dashboard Login Automation Framework

## 🎯 Project Overview

This is a comprehensive automation framework for testing the Janitri Dashboard login page. The framework is built using Java, Selenium WebDriver, TestNG, and follows the Page Object Model (POM) design pattern.

**Test URL:** https://dev-dash.janitri.in

## 🏗️ Framework Architecture

### Technology Stack
- **Java 11+**
- **Selenium WebDriver 4.15.0**
- **TestNG 7.8.0**
- **Maven 3.6+**
- **WebDriverManager 5.6.2**
- **SLF4J + Logback** for logging

### Design Patterns
- **Page Object Model (POM)** - Separates page logic from test logic
- **Base Test Class** - Common setup and teardown functionality
- **Explicit Waits** - Reliable element interactions
- **Comprehensive Logging** - Detailed test execution logs

## 📁 Project Structure

```
JanitriLoginAutomation/
├── src/
│   ├── main/java/com/janitri/
│   │   ├── base/
│   │   │   └── BaseTest.java          # Base test class with WebDriver setup
│   │   └── pages/
│   │       └── LoginPage.java         # Page Object Model for login page
│   └── test/java/com/janitri/tests/
│       └── LoginPageTest.java         # Test class with all test scenarios
├── src/test/resources/
├── pom.xml                            # Maven dependencies and build configuration
├── testng.xml                         # TestNG test suite configuration
└── README.md                          # Project documentation
```

## 🚀 Setup Instructions

### Prerequisites
1. **Java JDK 11 or higher**
2. **Maven 3.6 or higher**
3. **Chrome/Firefox browser**

### Installation Steps

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd JanitriLoginAutomation
   ```

2. **Verify Java installation**
   ```bash
   java -version
   mvn -version
   ```

3. **Download dependencies**
   ```bash
   mvn clean install
   ```

## 🧪 Test Scenarios Covered

### Core Test Methods (As per Assignment Requirements)
1. **`testLoginButtonDisabledWhenFieldsAreEmpty()`** - Verifies login button is disabled when fields are empty
2. **`testPasswordMaskedButton()`** - Validates password masking/unmasking toggle functionality
3. **`testInvalidLoginShowErrorMsg()`** - Tests error message display for invalid credentials

### Additional Comprehensive Tests
4. **`testPageElementsPresence()`** - Validates presence of all required UI elements
5. **`testLoginWithBlankFields()`** - Tests behavior with completely blank fields
6. **`testLoginWithRandomInvalidCredentials()`** - Tests various invalid credential scenarios
7. **`testPasswordFieldSecurity()`** - Validates password field security features
8. **`testPageResponsiveness()`** - Tests element interactivity and responsiveness

## 🏃‍♂️ Running Tests

### Method 1: Using Maven
```bash
# Run all tests
mvn clean test

# Run specific test method
mvn test -Dtest=LoginPageTest#testLoginButtonDisabledWhenFieldsAreEmpty

# Run with specific browser
mvn test -Dbrowser=firefox
```

### Method 2: Using TestNG XML
```bash
# Run using TestNG XML file
mvn test -DsuiteXmlFile=testng.xml
```

### Method 3: IDE Integration
- Import project as Maven project in IntelliJ IDEA or Eclipse
- Right-click on `testng.xml` and select "Run as TestNG Suite"
- Or run individual test methods from `LoginPageTest.java`

## 📊 Test Reports

After test execution, reports are generated in:
- **TestNG Reports:** `target/surefire-reports/`
- **Maven Reports:** `target/site/`

## 🔧 Configuration Options

### Browser Configuration
```bash
# Chrome (default)
mvn test -Dbrowser=chrome

# Firefox
mvn test -Dbrowser=firefox
```

### Wait Time Configuration
- **Implicit Wait:** 10 seconds
- **Explicit Wait:** 15 seconds
- **Page Load Timeout:** 30 seconds

## 📝 Manual Test Cases

The framework covers the following test scenarios:

### Functional Test Cases
- ✅ Login with valid credentials (positive)
- ✅ Login with invalid credentials (negative)
- ✅ Login with empty fields
- ✅ Login with partial fields (user ID only, password only)

### UI Test Cases
- ✅ Verify all page elements are present
- ✅ Verify login button state (enabled/disabled)
- ✅ Verify password masking functionality
- ✅ Verify error message display
- ✅ Verify form validation

### Boundary Test Cases
- ✅ Very long user ID/password
- ✅ Special characters in credentials
- ✅ SQL injection attempts
- ✅ XSS attempts

### Security Test Cases
- ✅ Password field type verification
- ✅ Autocomplete attribute verification
- ✅ Input sanitization

## 🐛 Troubleshooting

### Common Issues

1. **WebDriver not found**
   ```bash
   # Solution: WebDriverManager automatically downloads drivers
   mvn clean install
   ```

2. **Element not found errors**
   - Check if the page has loaded completely
   - Verify element locators in `LoginPage.java`
   - Check for dynamic content loading

3. **Permission request dialogs**
   - Framework automatically handles notification permissions
   - Chrome options disable popup blocking

4. **Test failures due to timing**
   - Increase wait times in `BaseTest.java`
   - Add explicit waits for specific elements

### Debug Mode
```bash
# Run with debug logging
mvn test -Dlog.level=DEBUG
```

## 📈 Framework Features

### ✅ Implemented Features
- **Page Object Model** design pattern
- **Base Test Class** for common functionality
- **Explicit waits** for reliable element interactions
- **Comprehensive logging** with SLF4J
- **Cross-browser support** (Chrome, Firefox)
- **Maven dependency management**
- **TestNG test execution**
- **Permission request handling**
- **Error message capture and validation**
- **Password masking/unmasking validation**
- **UI element presence validation**

### 🎯 Assignment Requirements Met
- ✅ Java and Selenium WebDriver
- ✅ Permission request handling
- ✅ Maven dependency management
- ✅ TestNG test runner
- ✅ Page Object Model (POM) design pattern
- ✅ BaseTest class for browser setup/teardown
- ✅ LoginPage class with required locators and methods
- ✅ All specified test scenarios automated

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## 📄 License

This project is created for QA Internship Assignment purposes.

## 👨‍💻 Author

Created for Janitri Dashboard Login Automation Assignment

---

**Note:** This framework is designed to work with the Janitri Dashboard login page at https://dev-dash.janitri.in. Make sure the application is accessible before running the tests. 