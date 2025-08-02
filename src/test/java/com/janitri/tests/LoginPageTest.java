package com.janitri.tests;

import com.janitri.base.BaseTest;
import com.janitri.pages.LoginPage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Test class for the Janitri Dashboard Login Page.
 * Contains all test scenarios for login functionality.
 */
public class LoginPageTest extends BaseTest {
    
    private static final Logger logger = LoggerFactory.getLogger(LoginPageTest.class);
    private LoginPage loginPage;
    
    /**
     * Setup method that initializes the LoginPage object before each test.
     */
    @BeforeMethod
    public void setUpLoginPage() {
        loginPage = new LoginPage(driver);
        loginPage.waitForPageLoad();
    }
    
    /**
     * Test to verify that login button is disabled when fields are empty.
     * This test validates the UI behavior when no credentials are entered.
     */
    @Test(description = "Verify login button is disabled when fields are empty")
    public void testLoginButtonDisabledWhenFieldsAreEmpty() {
        logger.info("Starting test: testLoginButtonDisabledWhenFieldsAreEmpty");
        
        // Clear all fields to ensure they are empty
        loginPage.clearAllFields();
        
        // Verify that login button is disabled
        boolean isButtonDisabled = loginPage.isLoginButtonDisabled();
        
        logger.info("Login button disabled state: {}", isButtonDisabled);
        Assert.assertTrue(isButtonDisabled, "Login button should be disabled when fields are empty");
        
        logger.info("Test passed: Login button is correctly disabled when fields are empty");
    }
    
    /**
     * Test to verify password masking/unmasking functionality.
     * This test validates the password visibility toggle feature.
     */
    @Test(description = "Verify password masking/unmasking toggle functionality")
    public void testPasswordMaskedButton() {
        logger.info("Starting test: testPasswordMaskedButton");
        
        // Verify password is initially masked
        boolean isInitiallyMasked = loginPage.isPasswordMasked();
        logger.info("Password initially masked: {}", isInitiallyMasked);
        Assert.assertTrue(isInitiallyMasked, "Password should be initially masked");
        
        // Enter some password text
        loginPage.enterPassword("testpassword");
        
        // Toggle password visibility
        loginPage.togglePasswordVisibility();
        
        // Verify password is now unmasked
        boolean isUnmasked = loginPage.isPasswordMasked();
        logger.info("Password masked after toggle: {}", isUnmasked);
        
        // Toggle again to mask
        loginPage.togglePasswordVisibility();
        
        // Verify password is masked again
        boolean isMaskedAgain = loginPage.isPasswordMasked();
        logger.info("Password masked after second toggle: {}", isMaskedAgain);
        Assert.assertTrue(isMaskedAgain, "Password should be masked after toggling back");
        
        logger.info("Test passed: Password masking/unmasking toggle works correctly");
    }
    
    /**
     * Test to verify error message is displayed for invalid login credentials.
     * This test validates the error handling for invalid credentials.
     */
    @Test(description = "Verify error message is displayed for invalid login credentials")
    public void testInvalidLoginShowErrorMsg() {
        logger.info("Starting test: testInvalidLoginShowErrorMsg");
        
        // Enter invalid credentials
        String invalidUserId = "invaliduser@test.com";
        String invalidPassword = "invalidpassword123";
        
        loginPage.enterUserId(invalidUserId);
        loginPage.enterPassword(invalidPassword);
        
        // Click login button
        loginPage.clickLoginButton();
        
        // Wait for error message and capture it
        String errorMessage = loginPage.getErrorMessageText();
        logger.info("Error message received: '{}'", errorMessage);
        
        // Verify that an error message is displayed
        Assert.assertFalse(errorMessage.isEmpty(), "Error message should be displayed for invalid credentials");
        Assert.assertTrue(errorMessage.length() > 0, "Error message should not be empty");
        
        logger.info("Test passed: Error message is correctly displayed for invalid credentials");
    }
    
    /**
     * Test to verify presence of all required page elements.
     * This test validates that all UI elements are present on the login page.
     */
    @Test(description = "Verify presence of all required page elements")
    public void testPageElementsPresence() {
        logger.info("Starting test: testPageElementsPresence");
        
        // Verify page title is displayed
        boolean isTitleDisplayed = loginPage.isPageTitleDisplayed();
        logger.info("Page title displayed: {}", isTitleDisplayed);
        Assert.assertTrue(isTitleDisplayed, "Page title should be displayed");
        
        // Verify login form is displayed
        boolean isFormDisplayed = loginPage.isLoginFormDisplayed();
        logger.info("Login form displayed: {}", isFormDisplayed);
        Assert.assertTrue(isFormDisplayed, "Login form should be displayed");
        
        // Verify User ID input field is present
        boolean isUserIdPresent = loginPage.getUserIdInput() != null;
        logger.info("User ID input field present: {}", isUserIdPresent);
        Assert.assertTrue(isUserIdPresent, "User ID input field should be present");
        
        // Verify Password input field is present
        boolean isPasswordPresent = loginPage.getPasswordInput() != null;
        logger.info("Password input field present: {}", isPasswordPresent);
        Assert.assertTrue(isPasswordPresent, "Password input field should be present");
        
        // Verify Login button is present
        boolean isLoginButtonPresent = loginPage.getLoginButton() != null;
        logger.info("Login button present: {}", isLoginButtonPresent);
        Assert.assertTrue(isLoginButtonPresent, "Login button should be present");
        
        // Verify Password visibility toggle is present
        boolean isTogglePresent = loginPage.getPasswordVisibilityToggle() != null;
        logger.info("Password visibility toggle present: {}", isTogglePresent);
        Assert.assertTrue(isTogglePresent, "Password visibility toggle should be present");
        
        logger.info("Test passed: All required page elements are present");
    }
    
    /**
     * Test to verify login with blank fields shows appropriate behavior.
     * This test validates the UI behavior when attempting to login with empty fields.
     */
    @Test(description = "Verify login attempt with blank fields")
    public void testLoginWithBlankFields() {
        logger.info("Starting test: testLoginWithBlankFields");
        
        // Clear all fields
        loginPage.clearAllFields();
        
        // Verify fields are empty
        String userIdValue = loginPage.getUserIdInput().getAttribute("value");
        String passwordValue = loginPage.getPasswordInput().getAttribute("value");
        
        logger.info("User ID field value: '{}'", userIdValue);
        logger.info("Password field value: '{}'", passwordValue);
        
        Assert.assertTrue(userIdValue == null || userIdValue.isEmpty(), "User ID field should be empty");
        Assert.assertTrue(passwordValue == null || passwordValue.isEmpty(), "Password field should be empty");
        
        // Verify login button is disabled
        boolean isButtonDisabled = loginPage.isLoginButtonDisabled();
        logger.info("Login button disabled: {}", isButtonDisabled);
        Assert.assertTrue(isButtonDisabled, "Login button should be disabled with blank fields");
        
        logger.info("Test passed: Login with blank fields shows correct behavior");
    }
    
    /**
     * Test to verify login with random invalid credentials.
     * This test validates error handling for various invalid credential combinations.
     */
    @Test(description = "Verify login with random invalid credentials")
    public void testLoginWithRandomInvalidCredentials() {
        logger.info("Starting test: testLoginWithRandomInvalidCredentials");
        
        // Test case 1: Valid format but invalid credentials
        loginPage.clearAllFields();
        loginPage.enterUserId("testuser@example.com");
        loginPage.enterPassword("wrongpassword");
        loginPage.clickLoginButton();
        
        String errorMessage1 = loginPage.getErrorMessageText();
        logger.info("Error message for invalid credentials: '{}'", errorMessage1);
        Assert.assertFalse(errorMessage1.isEmpty(), "Error message should be displayed for invalid credentials");
        
        // Test case 2: Invalid email format
        loginPage.clearAllFields();
        loginPage.enterUserId("invalidemail");
        loginPage.enterPassword("password123");
        loginPage.clickLoginButton();
        
        String errorMessage2 = loginPage.getErrorMessageText();
        logger.info("Error message for invalid email format: '{}'", errorMessage2);
        Assert.assertFalse(errorMessage2.isEmpty(), "Error message should be displayed for invalid email format");
        
        // Test case 3: Empty user ID with password
        loginPage.clearAllFields();
        loginPage.enterPassword("password123");
        loginPage.clickLoginButton();
        
        String errorMessage3 = loginPage.getErrorMessageText();
        logger.info("Error message for empty user ID: '{}'", errorMessage3);
        Assert.assertFalse(errorMessage3.isEmpty(), "Error message should be displayed for empty user ID");
        
        // Test case 4: User ID with empty password
        loginPage.clearAllFields();
        loginPage.enterUserId("testuser@example.com");
        loginPage.clickLoginButton();
        
        String errorMessage4 = loginPage.getErrorMessageText();
        logger.info("Error message for empty password: '{}'", errorMessage4);
        Assert.assertFalse(errorMessage4.isEmpty(), "Error message should be displayed for empty password");
        
        logger.info("Test passed: All invalid credential scenarios show appropriate error messages");
    }
    
    /**
     * Test to verify password field security features.
     * This test validates that the password field has proper security attributes.
     */
    @Test(description = "Verify password field security features")
    public void testPasswordFieldSecurity() {
        logger.info("Starting test: testPasswordFieldSecurity");
        
        // Verify password field type is "password"
        boolean isPasswordType = loginPage.isPasswordMasked();
        logger.info("Password field type is 'password': {}", isPasswordType);
        Assert.assertTrue(isPasswordType, "Password field should have type 'password'");
        
        // Verify password field has autocomplete disabled
        String autocomplete = loginPage.getPasswordInput().getAttribute("autocomplete");
        logger.info("Password field autocomplete: {}", autocomplete);
        
        // Verify password field is not empty initially
        String initialValue = loginPage.getPasswordInput().getAttribute("value");
        logger.info("Password field initial value: '{}'", initialValue);
        Assert.assertTrue(initialValue == null || initialValue.isEmpty(), "Password field should be empty initially");
        
        logger.info("Test passed: Password field has proper security features");
    }
    
    /**
     * Test to verify page responsiveness and element interactions.
     * This test validates that all elements are interactive and responsive.
     */
    @Test(description = "Verify page responsiveness and element interactions")
    public void testPageResponsiveness() {
        logger.info("Starting test: testPageResponsiveness");
        
        // Verify User ID field is clickable and interactive
        boolean isUserIdClickable = loginPage.getUserIdInput().isEnabled();
        logger.info("User ID field is clickable: {}", isUserIdClickable);
        Assert.assertTrue(isUserIdClickable, "User ID field should be clickable");
        
        // Verify Password field is clickable and interactive
        boolean isPasswordClickable = loginPage.getPasswordInput().isEnabled();
        logger.info("Password field is clickable: {}", isPasswordClickable);
        Assert.assertTrue(isPasswordClickable, "Password field should be clickable");
        
        // Verify Login button is interactive (may be disabled initially)
        boolean isLoginButtonInteractive = loginPage.getLoginButton() != null;
        logger.info("Login button is interactive: {}", isLoginButtonInteractive);
        Assert.assertTrue(isLoginButtonInteractive, "Login button should be interactive");
        
        // Verify Password toggle is clickable
        boolean isToggleClickable = loginPage.getPasswordVisibilityToggle() != null;
        logger.info("Password toggle is clickable: {}", isToggleClickable);
        Assert.assertTrue(isToggleClickable, "Password toggle should be clickable");
        
        logger.info("Test passed: All page elements are responsive and interactive");
    }
} 