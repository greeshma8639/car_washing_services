package com.cts.jda.base;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.cts.jda.utils.ConfigReader;
import com.cts.jda.utils.ExtentManager;
import com.cts.jda.utils.ScreenshotUtil;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * BaseTest class provides common setup and teardown methods for all test classes
 * Implements WebDriver initialization, Extent Reports setup, and screenshot capture
 * 
 * 
 * @version 1.0
 */
public class BaseTest {
    
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected WebDriver driver;
    protected ConfigReader config;
    protected ExtentTest test;
    
    /**
     * Suite level setup - executes once before all tests
     * Initializes Extent Reports
     */
    //Fill the missing code here
    public void suiteSetup() {
        
    }
    
    /**
     * Method level setup - executes before each test method
     * Initializes WebDriver, ConfigReader, and navigates to application URL
     */
    //Fill the missing code here
    public void setUp() {
        
    }
    
    /**
     * Method level teardown - executes after each test method
     * Captures screenshot on failure, updates Extent Report, and closes browser
     * 
     * @param result ITestResult instance containing test execution result
     */
    //Fill the missing code here
    public void tearDown(ITestResult result) {
        
    }
    
    /**
     * Suite level teardown - executes once after all tests
     * Flushes Extent Reports
     */
    //Fill the missing code here
    public void suiteTeardown() {
        logger.info("==================== TEST SUITE COMPLETED ====================");
        ExtentManager.flush();
        logger.info("Extent Reports flushed successfully");
    }
    
    /**
     * Get WebDriver instance
     * 
     * @return WebDriver instance
     */
    public WebDriver getDriver() {
        return driver;
    }
}
