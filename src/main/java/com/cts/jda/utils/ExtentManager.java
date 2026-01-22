package com.cts.jda.utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

/**
 * ExtentManager utility class to manage Extent Reports
 * Handles report creation, configuration, and test management
 * 
 * @author CTS Automation Team
 * @version 1.0
 */
public class ExtentManager {
    
    private static final Logger logger = LogManager.getLogger(ExtentManager.class);
    private static ExtentReports extentReports;
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
    private static String reportPath;
    
    /**
     * Initialize Extent Reports with configuration
     * Creates report directory if not exists
     * 
     * @return ExtentReports instance
     */
    public static ExtentReports createInstance() {
        if (extentReports == null) {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            reportPath = ConfigReader.getInstance().getReportPath();
            
            // Create report directory if not exists
            File reportDir = new File(reportPath).getParentFile();
            if (!reportDir.exists()) {
                reportDir.mkdirs();
                logger.info("Created report directory: {}", reportDir.getAbsolutePath());
            }
            
            String reportFileName = reportPath.replace(".html", "_" + timestamp + ".html");
            
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportFileName);
            
            // Configure Spark Reporter
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setDocumentTitle(ConfigReader.getInstance().getProperty("report.title"));
            sparkReporter.config().setReportName(ConfigReader.getInstance().getProperty("report.name"));
            sparkReporter.config().setTimeStampFormat("MMM dd, yyyy HH:mm:ss");
            sparkReporter.config().setEncoding("utf-8");
            
            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            
            // Set system information
            extentReports.setSystemInfo("Application", "IndiaMART");
            extentReports.setSystemInfo("Environment", "QA");
            extentReports.setSystemInfo("User", System.getProperty("user.name"));
            extentReports.setSystemInfo("OS", System.getProperty("os.name"));
            extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
            extentReports.setSystemInfo("Browser", ConfigReader.getInstance().getBrowser());
            
            logger.info("Extent Report initialized successfully at: {}", reportFileName);
        }
        return extentReports;
    }
    
    /**
     * Get ExtentReports instance
     * 
     * @return ExtentReports instance
     */
    public static ExtentReports getExtentReports() {
        if (extentReports == null) {
            createInstance();
        }
        return extentReports;
    }
    
    /**
     * Create test entry in Extent Report
     * 
     * @param testName Name of the test
     * @param description Description of the test
     * @return ExtentTest instance
     */
    public static ExtentTest createTest(String testName, String description) {
        ExtentTest test = getExtentReports().createTest(testName, description);
        extentTest.set(test);
        logger.info("Created test in Extent Report: {}", testName);
        return test;
    }
    
    /**
     * Get current ExtentTest instance
     * 
     * @return ExtentTest instance
     */
    public static ExtentTest getTest() {
        return extentTest.get();
    }
    
    /**
     * Remove current ExtentTest from ThreadLocal
     */
    public static void removeTest() {
        extentTest.remove();
    }
    
    /**
     * Flush Extent Reports to write data
     */
    public static void flush() {
        if (extentReports != null) {
            extentReports.flush();
            logger.info("Extent Report flushed successfully");
        }
    }
    
    /**
     * Get report file path
     * 
     * @return Report file path
     */
    public static String getReportPath() {
        return reportPath;
    }
}
