package com.cts.jda.utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * ScreenshotUtil utility class to capture screenshots
 * Provides methods to take screenshots on test failure or demand
 * 
 * @author CTS Automation Team
 * @version 1.0
 */
public class ScreenshotUtil {
    
    private static final Logger logger = LogManager.getLogger(ScreenshotUtil.class);
    
    /**
     * Capture screenshot and save to specified location
     * 
     * @param driver WebDriver instance
     * @param screenshotName Name of the screenshot file
     * @return Screenshot file path
     */
    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        String screenshotPath = ConfigReader.getInstance().getScreenshotPath();
        
        // Create screenshot directory if not exists
        File screenshotDir = new File(screenshotPath);
        if (!screenshotDir.exists()) {
            screenshotDir.mkdirs();
            logger.info("Created screenshot directory: {}", screenshotDir.getAbsolutePath());
        }
        
        String fileName = screenshotName + "_" + timestamp + ".png";
        String destination = screenshotPath + fileName;
        
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            File target = new File(destination);
            FileUtils.copyFile(source, target);
            logger.info("Screenshot captured successfully: {}", destination);
            return destination;
        } catch (IOException e) {
            logger.error("Failed to capture screenshot: {}", e.getMessage());
            return null;
        }
    }
    
    /**
     * Capture screenshot for test failure
     * 
     * @param driver WebDriver instance
     * @param testName Name of the test
     * @return Screenshot file path
     */
    public static String captureScreenshotOnFailure(WebDriver driver, String testName) {
        logger.warn("Test failed: {}. Capturing screenshot...", testName);
        return captureScreenshot(driver, testName + "_FAILED");
    }
    
    /**
     * Get screenshot as Base64 string for embedding in reports
     * 
     * @param driver WebDriver instance
     * @return Base64 encoded screenshot string
     */
    public static String getBase64Screenshot(WebDriver driver) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            return ts.getScreenshotAs(OutputType.BASE64);
        } catch (Exception e) {
            logger.error("Failed to capture Base64 screenshot: {}", e.getMessage());
            return null;
        }
    }
}
