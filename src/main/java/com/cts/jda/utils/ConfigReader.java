package com.cts.jda.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * ConfigReader utility class to read configuration properties
 * Implements Singleton pattern for single instance across framework
 * 
 * @author CTS Automation Team
 * @version 1.0
 */
public class ConfigReader {
    
    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private static ConfigReader configReader;
    private Properties properties;
    private static final String CONFIG_FILE_PATH = "src/test/resources/config.properties";
    
    /**
     * Private constructor to prevent instantiation
     * Loads configuration properties from file
     */
    private ConfigReader() {
        try {
            FileInputStream fis = new FileInputStream(CONFIG_FILE_PATH);
            properties = new Properties();
            properties.load(fis);
            fis.close();
            logger.info("Configuration file loaded successfully from: {}", CONFIG_FILE_PATH);
        } catch (IOException e) {
            logger.error("Failed to load configuration file: {}", e.getMessage());
            throw new RuntimeException("Configuration file not found at: " + CONFIG_FILE_PATH, e);
        }
    }
    
    /**
     * Get singleton instance of ConfigReader
     * 
     * @return ConfigReader instance
     */
    public static ConfigReader getInstance() {
        if (configReader == null) {
            synchronized (ConfigReader.class) {
                if (configReader == null) {
                    configReader = new ConfigReader();
                }
            }
        }
        return configReader;
    }
    
    /**
     * Get property value by key
     * 
     * @param key Property key
     * @return Property value
     */
    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property key '{}' not found in configuration file", key);
        }
        return value;
    }
    
    /**
     * Get browser name from configuration
     * 
     * @return Browser name
     */
    public String getBrowser() {
        return getProperty("browser");
    }
    
    /**
     * Get application URL from configuration
     * 
     * @return Application URL
     */
    public String getUrl() {
        return getProperty("url");
    }
    
    /**
     * Get implicit wait time
     * 
     * @return Implicit wait time in seconds
     */
    public int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait"));
    }
    
    /**
     * Get explicit wait time
     * 
     * @return Explicit wait time in seconds
     */
    public int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit.wait"));
    }
    
    /**
     * Get page load timeout
     * 
     * @return Page load timeout in seconds
     */
    public int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("page.load.timeout"));
    }
    
    /**
     * Get search keyword for car wash services
     * 
     * @return Search keyword
     */
    public String getCarWashSearchKeyword() {
        return getProperty("search.keyword.carwash");
    }
    
    /**
     * Get search keyword for gym
     * 
     * @return Search keyword
     */
    public String getGymSearchKeyword() {
        return getProperty("search.keyword.gym");
    }
    
    /**
     * Get invalid phone number for testing
     * 
     * @return Invalid phone number
     */
    public String getInvalidPhone() {
        return getProperty("invalid.phone");
    }
    
    /**
     * Get extent report path
     * 
     * @return Report path
     */
    public String getReportPath() {
        return getProperty("report.path");
    }
    
    /**
     * Get screenshot path
     * 
     * @return Screenshot path
     */
    public String getScreenshotPath() {
        return getProperty("screenshot.path");
    }
}
