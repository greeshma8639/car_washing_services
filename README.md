# IndiaMART Selenium Automation Framework

## 🚀 Industry-Standard Selenium Automation Framework for IndiaMART

A complete, production-ready Selenium automation framework built with **Java 8**, **TestNG**, **Maven**, and following **Page Object Model (POM)** design pattern with **PageFactory** implementation.

---

## 📋 Project Overview

This framework automates the following test scenarios for **IndiaMART**:

### **Test Scenarios**

1. **Car Wash Services Automation**
   - Search for car wash services
   - Handle popup alerts
   - Extract and display top 5 company names

2. **Messages Form Validation**
   - Navigate to Messages tab
   - Fill form with invalid phone number (123)
   - Capture and display error message

3. **Gym Category Automation**
   - Search for gym in Fitness category
   - Retrieve all submenu headings
   - Store in List collection and display

---

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 8 | Programming Language |
| Selenium WebDriver | 4.18.1 | Browser Automation |
| TestNG | 7.9.0 | Test Framework |
| Maven | 3.x | Build & Dependency Management |
| WebDriverManager | 5.6.3 | Driver Management |
| Extent Reports | 5.1.1 | HTML Reporting |
| Log4j | 2.22.1 | Logging Framework |
| Apache Commons IO | 2.15.1 | File Operations |

---

## 📁 Project Structure

```
IndiaMart/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com.cts.jda/
│   │           ├── base/
│   │           │   └── BaseTest.java
│   │           ├── pages/
│   │           │   ├── HomePage.java
│   │           │   ├── SearchResultsPage.java
│   │           │   ├── MessagesPage.java
│   │           │   ├── FitnessPage.java
│   │           │   └── LoginPage.java
│   │           └── utils/
│   │               ├── ConfigReader.java
│   │               ├── ExtentManager.java
│   │               └── ScreenshotUtil.java
│   │
│   └── test/
│       ├── java/
│       │   └── com.cts.jda.tests/
│       │       ├── CarWashTest.java
│       │       ├── MessagesFormTest.java
│       │       ├── GymCategoryTest.java
│       │       └── LoginTest.java
│       │
│       └── resources/
│           ├── config.properties
│           ├── testng.xml
│           └── log4j2.properties
│
├── pom.xml
└── README.md
```

---

## 🎯 Key Features

### ✅ **Framework Design Patterns**
- **Page Object Model (POM)** with PageFactory
- **Singleton Pattern** for ConfigReader
- **ThreadLocal** for parallel execution support
- **Strategy Pattern** for multiple element location strategies

### ✅ **Best Practices Implemented**
- No hardcoded values - all data from config.properties
- Reusable utility methods
- Proper exception handling
- Comprehensive logging with Log4j
- Screenshot on test failure
- Detailed Extent Reports
- **NO Thread.sleep()** - Only explicit waits

### ✅ **Reporting & Logging**
- **Extent Reports** with HTML output
- Screenshot attachment on failure
- Test execution timestamps
- System information
- Pass/Fail/Skip status with colors

---

## ⚙️ Setup Instructions

### **Prerequisites**
- Java 8 or higher installed
- Maven 3.6+ installed
- Chrome browser installed
- IDE (Eclipse/IntelliJ IDEA) with Maven support

### **Installation Steps**

1. **Clone/Download the project**
   ```bash
   cd C:\IndiaMart
   ```

2. **Install Maven Dependencies**
   ```bash
   mvn clean install -DskipTests
   ```

3. **Verify Configuration**
   - Check `src/test/resources/config.properties`
   - Update values if needed

4. **Run Tests**
   ```bash
   mvn clean test
   ```

---

## 🏃 Execution Methods

### **Method 1: Run via Maven Command**
```bash
mvn clean test
```

### **Method 2: Run via TestNG XML**
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng.xml
```

### **Method 3: Run via IDE**
- Right-click on `testng.xml`
- Select **Run As → TestNG Suite**

### **Method 4: Run Specific Test Class**
```bash
mvn test -Dtest=CarWashTest
```

---

## 📊 Test Execution Flow

### **Car Wash Services Test Flow**
```
1. Launch Chrome Browser
2. Navigate to https://www.indiamart.com
3. Handle popup (Skip button if appears)
4. Search for "car wash services"
5. Wait for search results to load
6. Extract top 5 company names
7. Display names in console & report
8. Capture screenshot
9. Close browser
```

### **Messages Form Test Flow**
```
1. Launch Browser
2. Navigate to IndiaMART
3. Handle popup
4. Click Messages tab
5. Fill form with invalid phone (123)
6. Click Submit
7. Capture error message
8. Display error in console & report
9. Close browser
```

### **Gym Category Test Flow**
```
1. Launch Browser
2. Navigate to IndiaMART
3. Handle popup
4. Search for "gym"
5. Retrieve all submenu headings
6. Store in List<String> collection
7. Display headings in console & report
8. Navigate back to home
9. Close browser
```

---

## 📈 Reports Location

After test execution, reports are generated at:

- **Extent Report**: `test-output/ExtentReport_<timestamp>.html`
- **Screenshots**: `test-output/screenshots/`
- **Logs**: `test-output/logs/automation.log`
- **TestNG Report**: `test-output/index.html`

---

## 🔧 Configuration Details

### **config.properties**
```properties
browser=chrome
url=https://www.indiamart.com
implicit.wait=10
explicit.wait=20
page.load.timeout=30
search.keyword.carwash=car wash services
search.keyword.gym=gym
invalid.phone=123
report.path=test-output/ExtentReport.html
screenshot.path=test-output/screenshots/
```

---

## 📝 Test Cases Summary

### **CarWashTest.java**
| Test Case | Description | Priority |
|-----------|-------------|----------|
| testSearchCarWashServices | Search and display top 5 companies | 1 |
| testVerifyCarWashCompanyNames | Validate company names are valid | 2 |
| testPopupHandling | Verify popup is handled correctly | 3 |

### **MessagesFormTest.java**
| Test Case | Description | Priority |
|-----------|-------------|----------|
| testInvalidPhoneNumberValidation | Validate error for invalid phone | 1 |
| testFormAcceptsInvalidInput | Verify form accepts invalid input | 2 |
| testErrorMessageContent | Validate error message content | 3 |

### **GymCategoryTest.java**
| Test Case | Description | Priority |
|-----------|-------------|----------|
| testRetrieveGymSubMenuHeadings | Retrieve and display submenu items | 1 |
| testListCollectionOperations | Verify List collection operations | 2 |
| testNavigateBackToHome | Navigate back to home page | 3 |

---

## 🎨 Framework Architecture

### **BaseTest.java**
- WebDriver setup using WebDriverManager
- Browser configuration (Chrome with options)
- Extent Reports initialization
- Screenshot capture on failure
- @BeforeSuite, @BeforeMethod, @AfterMethod, @AfterSuite

### **Page Objects (PageFactory)**
- @FindBy annotations for element location
- Multiple location strategies for reliability
- Explicit waits for element visibility
- Reusable methods for page actions
- No driver.findElement in test classes

### **Utilities**
- **ConfigReader**: Singleton pattern for configuration
- **ExtentManager**: Report creation and management
- **ScreenshotUtil**: Screenshot capture utility

---

## 🔍 Debugging & Troubleshooting

### **Common Issues & Solutions**

1. **WebDriver Not Found**
   - WebDriverManager handles this automatically
   - Check internet connection

2. **Element Not Found**
   - Locators use multiple strategies
   - Explicit waits handle dynamic loading

3. **Test Fails Randomly**
   - No Thread.sleep used
   - All waits are explicit and condition-based

4. **Report Not Generated**
   - Check test-output directory
   - Verify write permissions

---

## 📞 Support & Maintenance

### **Framework Maintainer**
- **Team**: CTS Automation Team
- **Version**: 1.0
- **Last Updated**: 2026

### **Code Quality Standards**
- ✅ Follows corporate coding standards
- ✅ Proper exception handling
- ✅ Comprehensive logging
- ✅ Meaningful variable names
- ✅ Detailed comments
- ✅ No code duplication

---

## 🚦 Test Execution Commands

```bash
# Clean and compile
mvn clean compile

# Run all tests
mvn clean test

# Run specific test class
mvn test -Dtest=CarWashTest

# Run with specific TestNG XML
mvn test -DsuiteXmlFile=src/test/resources/testng.xml

# Skip tests during build
mvn clean install -DskipTests

# Run tests in parallel (update testng.xml)
mvn test -Dparallel=methods -DthreadCount=3
```

---

## 📌 Important Notes

1. **No Hardcoding**: All test data is in config.properties
2. **No Thread.sleep**: Only explicit waits used
3. **Popup Handling**: Automated with multiple strategies
4. **Screenshot**: Captured automatically on failure
5. **Logging**: Detailed logs in test-output/logs/
6. **Reports**: HTML reports with timestamps

---

## ✨ Framework Highlights

✅ **Industry-Standard Architecture**  
✅ **Production-Ready Code**  
✅ **Comprehensive Error Handling**  
✅ **Detailed Reporting**  
✅ **Maintainable & Scalable**  
✅ **Corporate Best Practices**  
✅ **Zero Thread.sleep Usage**  
✅ **Full Page Object Model**  

---

## 📄 License

This framework is designed for educational and professional automation testing purposes.

---

**Created with ❤️ by CTS Automation Team**
