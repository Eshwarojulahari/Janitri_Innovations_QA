#!/bin/bash

# Janitri Login Automation Test Runner
# This script provides easy execution of the test suite

echo "🚀 Janitri Login Automation Test Runner"
echo "========================================"

# Function to display usage
show_usage() {
    echo "Usage: $0 [OPTION]"
    echo ""
    echo "Options:"
    echo "  all         Run all tests (default)"
    echo "  core        Run only core test methods (assignment requirements)"
    echo "  chrome      Run tests with Chrome browser"
    echo "  firefox     Run tests with Firefox browser"
    echo "  clean       Clean and run tests"
    echo "  help        Show this help message"
    echo ""
    echo "Examples:"
    echo "  $0 all"
    echo "  $0 core"
    echo "  $0 chrome"
    echo "  $0 clean"
}

# Function to run tests
run_tests() {
    local browser=${1:-chrome}
    local test_type=${2:-all}
    
    echo "🧪 Running tests with $browser browser..."
    echo "📋 Test type: $test_type"
    echo ""
    
    if [ "$test_type" = "core" ]; then
        # Run only core test methods
        mvn test -Dbrowser=$browser -Dtest=LoginPageTest#testLoginButtonDisabledWhenFieldsAreEmpty,LoginPageTest#testPasswordMaskedButton,LoginPageTest#testInvalidLoginShowErrorMsg
    else
        # Run all tests
        mvn test -Dbrowser=$browser
    fi
}

# Function to clean and run
clean_and_run() {
    echo "🧹 Cleaning project..."
    mvn clean
    echo "🚀 Running tests..."
    run_tests
}

# Main script logic
case "${1:-all}" in
    "all")
        run_tests
        ;;
    "core")
        run_tests chrome core
        ;;
    "chrome")
        run_tests chrome
        ;;
    "firefox")
        run_tests firefox
        ;;
    "clean")
        clean_and_run
        ;;
    "help"|"-h"|"--help")
        show_usage
        ;;
    *)
        echo "❌ Unknown option: $1"
        echo ""
        show_usage
        exit 1
        ;;
esac

echo ""
echo "✅ Test execution completed!"
echo "📊 Check the test reports in target/surefire-reports/" 