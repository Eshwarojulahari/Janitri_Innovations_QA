package com.janitri.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * Base test class that provides common setup and teardown functionality
 * for all test classes in the framework.
 */
public class BaseTest {
    
    protected WebDriver driver;
    protected WebDriverWait wait;
    private static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    
    // Test configuration
    protected static final String BASE_URL = "https://dev-dash.janitri.in";
    protected static final int IMPLICIT_WAIT = 10;
    protected static final int EXPLICIT_WAIT = 15;
    
    /**
     * Setup method that runs before each test method.
     * Initializes the WebDriver and navigates to the base URL.
     */
    @BeforeMethod
    public void setUp() {
        logger.info("Setting up WebDriver for test execution");
        initializeDriver();
        setupDriver();
        navigateToBaseUrl();
        handlePermissionRequests();
    }
    
    /**
     * Teardown method that runs after each test method.
     * Closes the browser and cleans up resources.
     */
    @AfterMethod
    public void tearDown() {
        logger.info("Tearing down WebDriver after test execution");
        if (driver != null) {
            driver.quit();
        }
    }
    
    /**
     * Initializes the WebDriver based on the browser type.
     * Defaults to Chrome if no browser is specified.
     */
    private void initializeDriver() {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        
        switch (browser) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("--start-maximized");
                firefoxOptions.addArguments("--disable-notifications");
                driver = new FirefoxDriver(firefoxOptions);
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--start-maximized");
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--disable-popup-blocking");
                chromeOptions.addArguments("--disable-extensions");
                driver = new ChromeDriver(chromeOptions);
                break;
        }
    }
    
    /**
     * Sets up driver configuration including waits and timeouts.
     */
    private void setupDriver() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
        wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT));
    }
    
    /**
     * Navigates to the base URL of the application.
     */
    private void navigateToBaseUrl() {
        logger.info("Navigating to base URL: {}", BASE_URL);
        driver.get(BASE_URL);
    }
    
    /**
     * Handles permission requests that may appear when the page loads.
     * This includes notifications, location, and other browser permissions.
     */
    private void handlePermissionRequests() {
        try {
            // Wait a moment for any permission dialogs to appear
            Thread.sleep(2000);
            
            // Handle notification permission request
            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.contains("dev-dash.janitri.in")) {
                logger.info("Successfully navigated to Janitri Dashboard");
            }
            
        } catch (InterruptedException e) {
            logger.warn("Interrupted while handling permission requests: {}", e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            logger.warn("Error handling permission requests: {}", e.getMessage());
        }
    }
    
    /**
     * Gets the current WebDriver instance.
     * @return WebDriver instance
     */
    public WebDriver getDriver() {
        return driver;
    }
    
    /**
     * Gets the WebDriverWait instance for explicit waits.
     * @return WebDriverWait instance
     */
    public WebDriverWait getWait() {
        return wait;
    }
} 