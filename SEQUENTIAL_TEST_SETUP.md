# Sequential Test Setup - Complete IndiaMART Automation

## ✅ What Was Created

I've created a **single comprehensive test** that executes all three scenarios in sequence, exactly like your original code:

### New Test Class: `IndiaMartCompleteTest.java`
**Location:** `src/test/java/com/cts/jda/tests/IndiaMartCompleteTest.java`

**Test Method:** `testCompleteIndiaMartAutomation()`

**Execution Flow:**
```
1. SCENARIO 1: CAR WASH SERVICES
   - Open IndiaMART homepage
   - Handle popup
   - Search for "car wash services near me"
   - Extract and display top 5 company names
   
2. SCENARIO 2: MESSAGES FORM VALIDATION
   - Navigate back to home page
   - Click Messages tab
   - Fill form with invalid phone (123)
   - Capture and display error message
   - Close the form
   
3. SCENARIO 3: GYM CATEGORY
   - Search for "Gym"
   - Retrieve all submenu headings
   - Display submenu items
```

## 📋 Test Configuration

### Updated `testng.xml`
The TestNG configuration now runs **ONLY** the complete test by default:
- ✅ **Active:** `IndiaMartCompleteTest` (all 3 scenarios in sequence)
- 💬 **Commented Out:** Individual tests (CarWashTest, MessagesFormTest, GymCategoryTest)

You can still run individual tests by uncommenting them in `testng.xml` if needed.

## 🎯 Key Features

### Single Browser Session
- Opens browser **once** at the start
- Executes all three scenarios sequentially
- Closes browser at the end

### Comprehensive Logging
- 21 detailed steps logged to console and Extent Report
- Each scenario clearly marked with section headers
- Final summary showing results from all scenarios

### Error Handling
- Try-catch block captures any failures
- Assertions verify critical checkpoints
- Screenshots captured on failure

## 🚀 How to Run

### Option 1: Using Maven Command Line
```powershell
mvn clean test
```

### Option 2: Using IDE (Eclipse/IntelliJ)
1. Right-click on `IndiaMartCompleteTest.java`
2. Select **Run As → TestNG Test**

### Option 3: Using testng.xml
1. Right-click on `testng.xml`
2. Select **Run As → TestNG Suite**

## 📊 Expected Output

### Console Output Example:
```
========== TEST STARTED: COMPLETE INDIAMART AUTOMATION ==========
========== SCENARIO 1: CAR WASH SERVICES ==========
Step 1: Opened IndiaMART homepage
Step 2: Popup handled (if appeared)
Step 3: Home page displayed successfully
Step 4: Searched for: car wash services near me
Step 5: Search results page loaded
Step 6: Extracted 5 company names
Step 7: Top 5 Car Wash Services (Names Only):
   1. Company Name 1
   2. Company Name 2
   3. Company Name 3
   4. Company Name 4
   5. Company Name 5
✅ SCENARIO 1 COMPLETED: Car wash services displayed successfully

========== SCENARIO 2: MESSAGES FORM VALIDATION ==========
Step 8: Navigated back to IndiaMART homepage
Step 9: Popup handled (if appeared)
Step 10: Clicked on Messages tab
Step 11: Messages form loaded
Step 12: Filled form with invalid phone: 123
Step 13: Submitted the form
Step 14: Error message captured: [error message text]
Step 15: Error Message: [error message text]
Step 16: Error message verified on page
Step 17: Closed the messages form
✅ SCENARIO 2 COMPLETED: Messages form validation successful

========== SCENARIO 3: GYM CATEGORY ==========
Step 18: Searched for: Gym
Step 19: Gym/Fitness page loaded
Step 20: Retrieved X submenu headings
Step 21: Submenu Headings:
   - Submenu 1
   - Submenu 2
   - Submenu 3
   ...
✅ SCENARIO 3 COMPLETED: Gym category search successful

========================================
✅ ALL SCENARIOS COMPLETED SUCCESSFULLY
========================================
Summary:
- Scenario 1: Found 5 car wash services
- Scenario 2: Error message: [error message text]
- Scenario 3: Found X gym submenu items
========== TEST COMPLETED: COMPLETE INDIAMART AUTOMATION ==========
```

### Extent Report
- **Location:** `test-output/ExtentReport.html`
- Contains all 21 steps with timestamps
- Screenshots embedded for failures
- Professional HTML format

## 🔧 Troubleshooting

### If Maven is Not Installed
You need to install Maven or run tests directly from your IDE (Eclipse/IntelliJ).

### If Tests Fail
1. Check that Chrome browser is installed
2. Verify internet connection (IndiaMART website access)
3. Review `logs/application.log` for detailed error messages
4. Check Extent Report for step-by-step execution details

## 📁 File Structure

```
C:\IndiaMart\
├── src\
│   ├── main\java\com\cts\jda\
│   │   ├── base\
│   │   │   └── BaseTest.java
│   │   ├── pages\
│   │   │   ├── HomePage.java
│   │   │   ├── SearchResultsPage.java
│   │   │   ├── MessagesPage.java
│   │   │   └── FitnessPage.java
│   │   └── utils\
│   │       ├── ConfigReader.java
│   │       ├── ExtentManager.java
│   │       └── ScreenshotUtil.java
│   └── test\
│       ├── java\com\cts\jda\tests\
│       │   ├── IndiaMartCompleteTest.java  ← **NEW: Complete Sequential Test**
│       │   ├── CarWashTest.java             (Individual tests - optional)
│       │   ├── MessagesFormTest.java        (Individual tests - optional)
│       │   └── GymCategoryTest.java         (Individual tests - optional)
│       └── resources\
│           ├── testng.xml                   ← **UPDATED: Runs complete test**
│           ├── config.properties
│           └── log4j2.properties
├── test-output\
│   └── ExtentReport.html
├── logs\
│   └── application.log
└── pom.xml
```

## ✨ Advantages of This Approach

1. **Matches Original Code Flow:** Sequential execution in single browser session
2. **Single Test Report:** All scenarios in one comprehensive report
3. **Faster Execution:** No browser restart between scenarios
4. **Easier Debugging:** Can trace entire flow in one execution
5. **Clear Output:** One cohesive test result with summary

## 🔄 Switching Between Test Modes

### To Run Complete Sequential Test (Current Setup):
- Leave `testng.xml` as is
- Run: `mvn clean test`

### To Run Individual Tests Instead:
1. Open `src/test/resources/testng.xml`
2. Comment out the `IndiaMartCompleteTest` section
3. Uncomment the individual test sections (CarWashTest, MessagesFormTest, GymCategoryTest)
4. Save and run: `mvn clean test`

## 📝 Summary

Your framework now has a **single comprehensive test** that executes all three scenarios exactly like your original code:
- ✅ Car Wash Services → Messages Form → Gym Category
- ✅ Single browser session
- ✅ Sequential execution
- ✅ Complete logging and reporting
- ✅ Ready to run!

The individual test classes are still available but commented out in `testng.xml`. You can use them for targeted testing if needed.
