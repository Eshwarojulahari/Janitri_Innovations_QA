# Janitri Dashboard Login Automation - Project Summary

## 📋 Assignment Overview

This project implements a comprehensive automation framework for testing the Janitri Dashboard login page at https://dev-dash.janitri.in using Java, Selenium WebDriver, TestNG, and the Page Object Model (POM) design pattern.

## 🎯 Assignment Requirements Fulfilled

### ✅ Task 1: Manual Test Cases
- **Deliverable**: `Manual_Test_Cases.csv` (50 comprehensive test cases)
- **Coverage**: Functional, UI, Boundary, Security, Performance, Accessibility, and Compatibility tests
- **Format**: CSV file that can be easily converted to Excel (.xlsx) format

### ✅ Task 2: Automation Framework
- **Technology Stack**: Java 11, Selenium WebDriver 4.15.0, TestNG 7.8.0, Maven
- **Design Pattern**: Page Object Model (POM)
- **Browser Support**: Chrome and Firefox
- **Permission Handling**: Automatic handling of notification permissions

## 🏗️ Framework Architecture

### Project Structure
```
JanitriLoginAutomation/
├── src/
│   ├── main/java/com/janitri/
│   │   └── pages/
│   │       └── LoginPage.java              # Page Object Model
│   └── test/java/com/janitri/
│       ├── base/
│       │   └── BaseTest.java              # Base test class
│       └── tests/
│           └── LoginPageTest.java         # Test scenarios
├── src/test/resources/
│   └── logback.xml                        # Logging configuration
├── pom.xml                                # Maven dependencies
├── testng.xml                             # TestNG configuration
├── run_tests.sh                           # Test execution script
├── Manual_Test_Cases.csv                  # Manual test cases
├── README.md                              # Project documentation
└── .gitignore                             # Version control exclusions
```

### Key Components

#### 1. BaseTest.java
- **Location**: `src/test/java/com/janitri/base/BaseTest.java`
- **Purpose**: Common setup and teardown functionality
- **Features**:
  - WebDriver initialization with Chrome/Firefox support
  - Automatic permission request handling
  - Configurable wait times and timeouts
  - Browser options configuration

#### 2. LoginPage.java
- **Location**: `src/main/java/com/janitri/pages/LoginPage.java`
- **Purpose**: Page Object Model for login page
- **Locators**: User ID input, Password input, Login button, Password toggle
- **Methods**: All required methods as per assignment specifications

#### 3. LoginPageTest.java
- **Location**: `src/test/java/com/janitri/tests/LoginPageTest.java`
- **Purpose**: Test scenarios implementation
- **Test Methods**:
  - `testLoginButtonDisabledWhenFieldsAreEmpty()` ✅
  - `testPasswordMaskedButton()` ✅
  - `testInvalidLoginShowErrorMsg()` ✅
  - Plus 5 additional comprehensive test methods

## 🧪 Test Scenarios Implemented

### Core Test Methods (Assignment Requirements)

#### 1. testLoginButtonDisabledWhenFieldsAreEmpty()
- **Purpose**: Verify login button is disabled when fields are empty
- **Implementation**: Clears all fields and checks button state
- **Validation**: Asserts button is disabled

#### 2. testPasswordMaskedButton()
- **Purpose**: Validate password masking/unmasking toggle functionality
- **Implementation**: Tests password visibility toggle (eye icon)
- **Validation**: Verifies password masking state changes

#### 3. testInvalidLoginShowErrorMsg()
- **Purpose**: Test error message display for invalid credentials
- **Implementation**: Enters invalid credentials and captures error message
- **Validation**: Asserts error message is displayed

### Additional Comprehensive Tests

#### 4. testPageElementsPresence()
- Validates presence of all required UI elements
- Checks page title, login form, input fields, buttons

#### 5. testLoginWithBlankFields()
- Tests behavior with completely empty fields
- Validates field values and button state

#### 6. testLoginWithRandomInvalidCredentials()
- Tests various invalid credential combinations
- Covers different error scenarios

#### 7. testPasswordFieldSecurity()
- Validates password field security attributes
- Checks type attribute and autocomplete settings

#### 8. testPageResponsiveness()
- Tests element interactivity and responsiveness
- Validates clickable states of all elements

## 📊 Manual Test Cases Coverage

### Test Categories (50 Total Test Cases)

1. **Functional Tests** (15 cases)
   - Valid/invalid login scenarios
   - Field validation
   - Form submission

2. **UI Tests** (12 cases)
   - Element presence and visibility
   - Button states
   - Password masking

3. **Boundary Tests** (4 cases)
   - Long inputs
   - Special characters

4. **Security Tests** (4 cases)
   - SQL injection prevention
   - XSS prevention
   - Password field attributes

5. **Performance Tests** (2 cases)
   - Page load time
   - Network connectivity

6. **Accessibility Tests** (3 cases)
   - Screen reader support
   - Keyboard navigation
   - Color contrast

7. **Compatibility Tests** (4 cases)
   - Cross-browser testing
   - Responsive design

8. **Additional Functional Tests** (6 cases)
   - Form interactions
   - Session management

## 🚀 Execution Instructions

### Prerequisites
- Java JDK 11 or higher
- Maven 3.6 or higher
- Chrome/Firefox browser

### Quick Start
```bash
# Clone and setup
git clone <repository-url>
cd JanitriLoginAutomation

# Install dependencies
mvn clean install

# Run all tests
./run_tests.sh all

# Run core tests only
./run_tests.sh core

# Run with specific browser
./run_tests.sh chrome
./run_tests.sh firefox
```

### Maven Commands
```bash
# Run all tests
mvn test

# Run specific test method
mvn test -Dtest=LoginPageTest#testLoginButtonDisabledWhenFieldsAreEmpty

# Run with specific browser
mvn test -Dbrowser=firefox

# Clean and run
mvn clean test
```

## 📈 Framework Features

### ✅ Implemented Features
- **Page Object Model** design pattern
- **Base Test Class** for common functionality
- **Explicit waits** for reliable element interactions
- **Comprehensive logging** with SLF4J + Logback
- **Cross-browser support** (Chrome, Firefox)
- **Maven dependency management**
- **TestNG test execution**
- **Permission request handling**
- **Error message capture and validation**
- **Password masking/unmasking validation**
- **UI element presence validation**
- **Robust element locators** with fallback strategies

### 🔧 Configuration Options
- **Browser Selection**: Chrome (default) or Firefox
- **Wait Times**: Configurable implicit and explicit waits
- **Test Execution**: Full suite or specific test methods
- **Logging**: Console and file logging with configurable levels

## 📝 Deliverables Summary

### 1. Manual Test Cases (.xlsx format)
- **File**: `Manual_Test_Cases.csv` (convert to .xlsx)
- **Content**: 50 comprehensive test cases
- **Categories**: Functional, UI, Boundary, Security, Performance, Accessibility, Compatibility

### 2. Automation Code Repository
- **Framework**: Complete Java + Selenium + POM implementation
- **Test Coverage**: All assignment requirements + additional comprehensive tests
- **Documentation**: Detailed README and project summary
- **Execution**: Easy-to-use test runner script

### 3. Assignment Requirements Met
- ✅ Java and Selenium WebDriver
- ✅ Permission request handling
- ✅ Maven dependency management
- ✅ TestNG test runner
- ✅ Page Object Model (POM) design pattern
- ✅ BaseTest class for browser setup/teardown
- ✅ LoginPage class with required locators and methods
- ✅ All specified test scenarios automated

## 🎯 Quality Assurance

### Code Quality
- **Design Patterns**: Proper POM implementation
- **Error Handling**: Comprehensive exception handling
- **Logging**: Detailed execution logs
- **Documentation**: Inline comments and comprehensive README

### Test Quality
- **Coverage**: All assignment requirements + additional scenarios
- **Reliability**: Explicit waits and robust element locators
- **Maintainability**: Well-structured and documented code
- **Scalability**: Easy to extend with additional test scenarios

## 📞 Support and Maintenance

### Troubleshooting
- Common issues and solutions documented in README
- Debug mode available for detailed logging
- Cross-browser compatibility verified

### Future Enhancements
- Parallel test execution
- CI/CD integration
- Custom reporting
- Mobile testing support
- API testing integration

---

**Project Status**: ✅ Complete and Ready for Submission
**Assignment Compliance**: ✅ 100% Requirements Met
**Code Quality**: ✅ Production-Ready Framework
**Documentation**: ✅ Comprehensive and Professional 