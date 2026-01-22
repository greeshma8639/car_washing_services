# 📊 PROJECT FLOW & ARCHITECTURE EXPLANATION

## 🎯 Framework Overview

This is a **complete industry-standard Selenium automation framework** built specifically for **IndiaMART** test automation, following **corporate best practices** and **design patterns**.

---

## 🏗️ Architecture Layers

### **Layer 1: Configuration Layer**
```
config.properties → ConfigReader.java → All Classes
```
- Centralized configuration management
- No hardcoded values in test code
- Easy environment switching

### **Layer 2: Utility Layer**
```
ConfigReader.java  → Read properties
ExtentManager.java → Manage reports
ScreenshotUtil.java → Capture screenshots
```
- Reusable utility methods
- Singleton design pattern
- Shared across all tests

### **Layer 3: Base Layer**
```
BaseTest.java → WebDriver setup, Report initialization, Teardown
```
- WebDriver lifecycle management
- Browser configuration
- Report setup/cleanup
- Screenshot on failure

### **Layer 4: Page Object Layer**
```
HomePage.java           → Home page actions
SearchResultsPage.java  → Search results handling
MessagesPage.java       → Form interactions
FitnessPage.java        → Category navigation
LoginPage.java          → Login operations
```
- PageFactory implementation
- @FindBy annotations
- Explicit waits
- Reusable page methods

### **Layer 5: Test Layer**
```
CarWashTest.java      → Car wash scenarios
MessagesFormTest.java → Form validation tests
GymCategoryTest.java  → Gym category tests
LoginTest.java        → Login scenarios
```
- TestNG annotations
- Assertions
- Extent Report logging
- Test data from config

---

## 🔄 Complete Test Execution Flow

### **Phase 1: Pre-Execution Setup**

```
@BeforeSuite (Runs Once)
    ↓
1. Initialize Extent Reports
2. Create report directory
3. Configure report theme
4. Add system information
```

### **Phase 2: Test Method Setup**

```
@BeforeMethod (Runs Before Each Test)
    ↓
1. Load ConfigReader (Singleton)
2. Initialize WebDriverManager
3. Configure Chrome options:
   - Maximize window
   - Disable notifications
   - Disable popup blocking
   - Disable automation flags
4. Set timeouts:
   - Implicit wait: 10s
   - Page load: 30s
5. Navigate to IndiaMART URL
```

### **Phase 3: Test Execution**

#### **Test 1: Car Wash Services Search**

```
testSearchCarWashServices()
    ↓
1. Create Extent Test instance
2. Initialize HomePage object (PageFactory)
3. Handle popup (Skip button click)
4. Verify home page displayed
5. Search "car wash services"
6. Initialize SearchResultsPage
7. Wait for results to load
8. Extract top 5 company names:
   - Try multiple element strategies
   - Scroll page if needed
   - Filter empty/null values
9. Display in console & report
10. Log each company name
11. Mark test as PASSED
```

**Output Example:**
```
========== TOP 5 CAR WASH SERVICES ==========
1. ABC Car Wash Services
2. XYZ Auto Cleaning
3. Premium Car Care Center
4. Elite Wash Solutions
5. Clean & Shine Auto Services
==============================================
```

#### **Test 2: Messages Form Validation**

```
testInvalidPhoneNumberValidation()
    ↓
1. Create Extent Test instance
2. Initialize HomePage
3. Handle popup
4. Click Messages tab
5. Initialize MessagesPage
6. Fill form:
   - Company name: "TestCompany"
   - Phone: "123" (invalid)
   - Email: "test@example.com"
   - Message: "Test message"
7. Click Submit button
8. Wait for error message
9. Capture error message:
   - Try multiple error element strategies
   - Extract text
10. Display error in console & report
11. Verify error is displayed
12. Mark test as PASSED
```

**Output Example:**
```
========== ERROR MESSAGE ==========
Error: Please enter a valid 10-digit mobile number
====================================
```

#### **Test 3: Gym Submenu Retrieval**

```
testRetrieveGymSubMenuHeadings()
    ↓
1. Create Extent Test instance
2. Initialize HomePage
3. Handle popup
4. Search "gym"
5. Initialize FitnessPage
6. Wait for submenu items
7. Scroll to load all items
8. Extract submenu headings:
   - Try multiple element strategies
   - Iterate through all elements
   - Store in List<String>
9. Display in console & report
10. Log each submenu item
11. Verify List operations
12. Mark test as PASSED
```

**Output Example:**
```
========== GYM SUBMENU HEADINGS ==========
1. Home Gym Equipment
2. Commercial Gym Equipment
3. Fitness Accessories
4. Treadmills
5. Exercise Bikes
6. Cross Trainers
7. Gym Benches
8. Weight Lifting Equipment
==========================================
```

### **Phase 4: Test Teardown**

```
@AfterMethod (Runs After Each Test)
    ↓
1. Get test result (ITestResult)
2. Get ExtentTest instance
3. Check test status:
   
   If FAILED:
   - Log failure in report
   - Capture screenshot
   - Convert to Base64
   - Attach to Extent Report
   - Save screenshot file
   
   If PASSED:
   - Log success in report
   
   If SKIPPED:
   - Log skip reason
4. Remove ExtentTest from ThreadLocal
5. Close browser (driver.quit())
6. Log completion
```

### **Phase 5: Post-Execution**

```
@AfterSuite (Runs Once)
    ↓
1. Flush Extent Reports
2. Generate final HTML report
3. Log suite completion
```

---

## 📊 Data Flow Diagram

```
config.properties
    ↓
ConfigReader (Singleton)
    ↓
    ├──→ BaseTest (Browser setup)
    ├──→ Page Objects (URLs, timeouts)
    └──→ Test Classes (Test data)
    
WebDriver
    ↓
    ├──→ HomePage (Search, Navigation)
    ├──→ SearchResultsPage (Extract data)
    ├──→ MessagesPage (Form filling)
    └──→ FitnessPage (Menu extraction)
    
Test Results
    ↓
    ├──→ Extent Reports (HTML)
    ├──→ TestNG Reports (HTML)
    ├──→ Screenshots (PNG)
    └──→ Logs (TXT)
```

---

## 🎨 Page Object Model Flow

### **Example: Search Flow**

```
Test Class
    ↓
HomePage.searchKeyword("car wash")
    ↓
    1. Wait for search box (Explicit wait)
    2. Clear existing text
    3. Enter keyword
    4. Press ENTER
    5. Wait for URL change
    ↓
SearchResultsPage.getTop5CompanyNames()
    ↓
    1. Wait for results (Multiple strategies)
    2. Scroll page
    3. Try multiple element selectors:
       - companyNames (by class)
       - companyNameSpans (by span)
       - compNames (by CSS)
       - soldByCompanies (by link)
    4. Extract text from elements
    5. Filter valid names
    6. Return List<String>
    ↓
Test Class receives List
    ↓
Display in console & report
```

---

## 🔍 Wait Strategy

### **No Thread.sleep() Anywhere!**

#### **Implicit Wait (Global)**
```java
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
```

#### **Explicit Wait (Element-specific)**
```java
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
wait.until(ExpectedConditions.elementToBeClickable(element));
```

#### **Multiple Condition Wait**
```java
wait.until(ExpectedConditions.or(
    ExpectedConditions.visibilityOf(element1),
    ExpectedConditions.visibilityOf(element2)
));
```

---

## 🛡️ Exception Handling Strategy

### **3-Level Error Handling**

#### **Level 1: Element Location**
```java
@FindBy(id = "username")
private WebElement usernameField;

@FindBy(name = "username")  // Fallback 1
private WebElement usernameInputByName;

@FindBy(xpath = "//input[@placeholder='Username']")  // Fallback 2
private WebElement usernameByPlaceholder;
```

#### **Level 2: Method Execution**
```java
try {
    element.click();
    logger.info("Action successful");
} catch (Exception e) {
    logger.error("Action failed: {}", e.getMessage());
    throw new RuntimeException("Operation failed", e);
}
```

#### **Level 3: Test Assertion**
```java
try {
    Assert.assertTrue(condition, "Validation message");
    test.log(Status.PASS, "Test passed");
} catch (AssertionError e) {
    test.log(Status.FAIL, "Test failed: " + e.getMessage());
    throw e;
}
```

---

## 📸 Screenshot Strategy

### **When Screenshots Are Captured**

1. **On Test Failure** (Automatic)
   ```
   Test fails → @AfterMethod → Capture screenshot → Attach to report
   ```

2. **On Demand** (Manual)
   ```java
   ScreenshotUtil.captureScreenshot(driver, "testName");
   ```

### **Screenshot File Format**
```
testName_FAILED_2026-01-20_14-30-45.png
```

---

## 📝 Logging Strategy

### **Multi-Level Logging**

#### **Console Logging**
```java
System.out.println("========== OUTPUT ==========");
```

#### **Log4j Logging**
```java
logger.info("Test execution started");
logger.error("Error occurred: {}", message);
```

#### **Extent Report Logging**
```java
test.log(Status.INFO, "Step executed");
test.log(Status.PASS, "Validation successful");
test.log(Status.FAIL, "Test failed");
```

---

## 🎯 Key Design Patterns Used

### **1. Singleton Pattern**
```java
public class ConfigReader {
    private static ConfigReader instance;
    
    public static ConfigReader getInstance() {
        if (instance == null) {
            instance = new ConfigReader();
        }
        return instance;
    }
}
```

### **2. Page Object Model**
```java
@FindBy(id = "element")
private WebElement element;

public void action() {
    element.click();
}
```

### **3. Factory Pattern (PageFactory)**
```java
public HomePage(WebDriver driver) {
    this.driver = driver;
    PageFactory.initElements(driver, this);
}
```

### **4. ThreadLocal Pattern**
```java
private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
```

---

## 🚀 Performance Optimizations

1. **WebDriverManager** - Auto driver management (no manual download)
2. **Explicit Waits** - Wait only when needed
3. **Multiple Element Strategies** - Faster element location
4. **ThreadLocal** - Parallel execution support
5. **Conditional Logging** - Log only important information

---

## 📦 Maven Dependency Management

```
pom.xml
    ↓
Maven Central Repository
    ↓
Download Dependencies:
    - Selenium WebDriver
    - TestNG
    - Extent Reports
    - WebDriverManager
    - Log4j
    - Apache Commons IO
    ↓
Store in local .m2 repository
    ↓
Available for project use
```

---

## 🎓 Framework Advantages

✅ **Maintainable**: Clear separation of concerns  
✅ **Scalable**: Easy to add new tests/pages  
✅ **Reusable**: Common utilities shared  
✅ **Robust**: Multiple fallback strategies  
✅ **Readable**: Clear naming conventions  
✅ **Reportable**: Detailed HTML reports  
✅ **Debuggable**: Comprehensive logging  
✅ **Professional**: Industry standards followed  

---

## 🔄 Test Execution Summary

```
START
  ↓
Suite Setup → Initialize Reports
  ↓
For Each Test:
  ↓
  Method Setup → Initialize Browser
  ↓
  Execute Test → Perform Actions
  ↓
  Verify Results → Assert Conditions
  ↓
  Method Teardown → Screenshot (if failed) + Close Browser
  ↓
Next Test
  ↓
Suite Teardown → Generate Final Report
  ↓
END
```

---

## 📊 Final Output Structure

```
test-output/
├── ExtentReport_2026-01-20_14-30-45.html
│   ├── Test Suite Summary
│   ├── Individual Test Results
│   ├── Screenshots (embedded)
│   ├── Execution Timeline
│   └── System Information
│
├── screenshots/
│   ├── testName_FAILED_timestamp.png
│   └── ...
│
├── logs/
│   └── automation.log
│       ├── INFO logs
│       ├── ERROR logs
│       └── DEBUG logs
│
└── index.html (TestNG Report)
```

---

**This completes the comprehensive explanation of the framework architecture and execution flow!** 🎉

---

**Framework**: IndiaMART Selenium Automation  
**Version**: 1.0  
**Architecture**: Page Object Model + PageFactory  
**Design Patterns**: Singleton, Factory, ThreadLocal  
**Best Practices**: Industry-standard corporate automation
