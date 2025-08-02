package com.janitri.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * Page Object Model class for the Janitri Dashboard Login Page.
 * Contains all locators and methods related to the login functionality.
 */
public class LoginPage {
    
    private static final Logger logger = LoggerFactory.getLogger(LoginPage.class);
    private WebDriver driver;
    private WebDriverWait wait;
    
    // Page locators
    @FindBy(id = "userId")
    private WebElement userIdInput;
    
    @FindBy(id = "password")
    private WebElement passwordInput;
    
    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;
    
    @FindBy(xpath = "//button[@type='button' and contains(@class, 'password-toggle')]")
    private WebElement passwordVisibilityToggle;
    
    @FindBy(xpath = "//div[contains(@class, 'error-message')]")
    private WebElement errorMessage;
    
    @FindBy(xpath = "//h1[contains(text(), 'Login') or contains(text(), 'Sign In')]")
    private WebElement pageTitle;
    
    @FindBy(xpath = "//form[contains(@class, 'login-form')]")
    private WebElement loginForm;
    
    // Alternative locators for different page structures
    @FindBy(name = "username")
    private WebElement usernameInput;
    
    @FindBy(name = "email")
    private WebElement emailInput;
    
    @FindBy(css = "input[type='password']")
    private WebElement passwordField;
    
    @FindBy(css = "button[type='submit']")
    private WebElement submitButton;
    
    @FindBy(css = ".eye-icon, .password-toggle, [data-testid='password-toggle']")
    private WebElement eyeIcon;
    
    /**
     * Constructor to initialize the LoginPage with WebDriver.
     * @param driver WebDriver instance
     */
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }
    
    /**
     * Gets the User ID input field.
     * @return WebElement for User ID input
     */
    public WebElement getUserIdInput() {
        return findElement(userIdInput, usernameInput, emailInput);
    }
    
    /**
     * Gets the Password input field.
     * @return WebElement for Password input
     */
    public WebElement getPasswordInput() {
        return findElement(passwordInput, passwordField);
    }
    
    /**
     * Gets the Login button.
     * @return WebElement for Login button
     */
    public WebElement getLoginButton() {
        return findElement(loginButton, submitButton);
    }
    
    /**
     * Gets the Password visibility toggle (eye icon).
     * @return WebElement for password toggle
     */
    public WebElement getPasswordVisibilityToggle() {
        return findElement(passwordVisibilityToggle, eyeIcon);
    }
    
    /**
     * Gets the error message element.
     * @return WebElement for error message
     */
    public WebElement getErrorMessage() {
        return errorMessage;
    }
    
    /**
     * Gets the page title element.
     * @return WebElement for page title
     */
    public WebElement getPageTitle() {
        return pageTitle;
    }
    
    /**
     * Gets the login form element.
     * @return WebElement for login form
     */
    public WebElement getLoginForm() {
        return loginForm;
    }
    
    /**
     * Helper method to find the first available element from a list of alternatives.
     * @param elements Array of WebElements to check
     * @return First available WebElement or null if none found
     */
    private WebElement findElement(WebElement... elements) {
        for (WebElement element : elements) {
            try {
                if (element != null && element.isDisplayed()) {
                    return element;
                }
            } catch (Exception e) {
                logger.debug("Element not found or not displayed: {}", e.getMessage());
            }
        }
        return null;
    }
    
    /**
     * Enters text into the User ID field.
     * @param userId The user ID to enter
     */
    public void enterUserId(String userId) {
        WebElement element = getUserIdInput();
        if (element != null) {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.clear();
            element.sendKeys(userId);
            logger.info("Entered User ID: {}", userId);
        } else {
            logger.error("User ID input field not found");
        }
    }
    
    /**
     * Enters text into the Password field.
     * @param password The password to enter
     */
    public void enterPassword(String password) {
        WebElement element = getPasswordInput();
        if (element != null) {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.clear();
            element.sendKeys(password);
            logger.info("Entered password");
        } else {
            logger.error("Password input field not found");
        }
    }
    
    /**
     * Clicks the Login button.
     */
    public void clickLoginButton() {
        WebElement element = getLoginButton();
        if (element != null) {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
            logger.info("Clicked Login button");
        } else {
            logger.error("Login button not found");
        }
    }
    
    /**
     * Clicks the password visibility toggle (eye icon).
     */
    public void togglePasswordVisibility() {
        WebElement element = getPasswordVisibilityToggle();
        if (element != null) {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
            logger.info("Toggled password visibility");
        } else {
            logger.error("Password visibility toggle not found");
        }
    }
    
    /**
     * Gets the current error message text.
     * @return Error message text or empty string if not found
     */
    public String getErrorMessageText() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            String message = errorMessage.getText();
            logger.info("Error message displayed: {}", message);
            return message;
        } catch (Exception e) {
            logger.debug("No error message found: {}", e.getMessage());
            return "";
        }
    }
    
    /**
     * Checks if the login button is disabled.
     * @return true if button is disabled, false otherwise
     */
    public boolean isLoginButtonDisabled() {
        WebElement element = getLoginButton();
        if (element != null) {
            return !element.isEnabled();
        }
        return false;
    }
    
    /**
     * Checks if the password field is masked (type="password").
     * @return true if password is masked, false otherwise
     */
    public boolean isPasswordMasked() {
        WebElement element = getPasswordInput();
        if (element != null) {
            return "password".equals(element.getAttribute("type"));
        }
        return false;
    }
    
    /**
     * Checks if the page title is displayed.
     * @return true if title is displayed, false otherwise
     */
    public boolean isPageTitleDisplayed() {
        try {
            return pageTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Checks if the login form is displayed.
     * @return true if form is displayed, false otherwise
     */
    public boolean isLoginFormDisplayed() {
        try {
            return loginForm.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Performs a complete login action.
     * @param userId The user ID to enter
     * @param password The password to enter
     */
    public void login(String userId, String password) {
        enterUserId(userId);
        enterPassword(password);
        clickLoginButton();
    }
    
    /**
     * Clears all input fields.
     */
    public void clearAllFields() {
        WebElement userIdElement = getUserIdInput();
        WebElement passwordElement = getPasswordInput();
        
        if (userIdElement != null) {
            userIdElement.clear();
        }
        if (passwordElement != null) {
            passwordElement.clear();
        }
        
        logger.info("Cleared all input fields");
    }
    
    /**
     * Waits for the page to load completely.
     */
    public void waitForPageLoad() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
        logger.info("Page loaded successfully");
    }
} 