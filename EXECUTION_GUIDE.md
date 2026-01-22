# 🚀 QUICK EXECUTION GUIDE - IndiaMART Automation Framework

## ⚡ Quick Start (5 Minutes)

### Step 1: Prerequisites Check
```powershell
# Verify Java installation
java -version
# Expected output: java version "1.8.0_xxx" or higher

# Verify Maven installation
mvn -version
# Expected output: Apache Maven 3.x.x
```

### Step 2: Navigate to Project
```powershell
cd C:\IndiaMart
```

### Step 3: Install Dependencies
```powershell
mvn clean install -DskipTests
```
**Expected Output**: BUILD SUCCESS

### Step 4: Run Tests
```powershell
mvn clean test
```

---

## 📊 What Happens During Execution

### **Test Execution Sequence**

1. **Browser Launch** (Chrome)
   - Automatically managed by WebDriverManager
   - Opens in maximized window

2. **Test Suite Execution**
   - **Suite 1**: Car Wash Services (3 tests)
   - **Suite 2**: Messages Form Validation (3 tests)
   - **Suite 3**: Gym Category (3 tests)

3. **Real-time Logging**
   - Console output shows test progress
   - Log file created in test-output/logs/

4. **Report Generation**
   - Extent HTML Report
   - TestNG HTML Report
   - Screenshots on failure

---

## 🎯 Expected Test Results

### **Console Output Example**

```
========== TOP 5 CAR WASH SERVICES ==========
1. ABC Car Wash Services
2. XYZ Auto Cleaning
3. Premium Car Care
4. Elite Wash Center
5. Clean & Shine Auto Services
==============================================

========== ERROR MESSAGE ==========
Error: Please enter a valid 10-digit mobile number
====================================

========== GYM SUBMENU HEADINGS ==========
1. Home Gym Equipment
2. Commercial Gym Equipment
3. Fitness Accessories
4. Treadmills
5. Exercise Bikes
==========================================
```

---

## 📂 Output Locations

After test execution, check these folders:

```
C:\IndiaMart\
├── test-output/
│   ├── ExtentReport_2026-01-20_14-30-45.html  ← Main Report
│   ├── index.html                              ← TestNG Report
│   ├── screenshots/
│   │   ├── testName_FAILED_2026-01-20_14-31-00.png
│   │   └── ...
│   └── logs/
│       └── automation.log                      ← Detailed Logs
```

---

## 🖥️ View Reports

### **Option 1: Extent Report (Recommended)**
```powershell
# Navigate to test-output folder
cd test-output

# Open latest Extent Report
start ExtentReport_*.html
```

### **Option 2: TestNG Report**
```powershell
start test-output/index.html
```

---

## 🔍 Individual Test Execution

### **Run Only Car Wash Tests**
```powershell
mvn test -Dtest=CarWashTest
```

### **Run Only Messages Form Tests**
```powershell
mvn test -Dtest=MessagesFormTest
```

### **Run Only Gym Category Tests**
```powershell
mvn test -Dtest=GymCategoryTest
```

### **Run Specific Test Method**
```powershell
mvn test -Dtest=CarWashTest#testSearchCarWashServices
```

---

## 🛠️ Troubleshooting

### **Issue 1: Maven Not Recognized**
```powershell
# Add Maven to PATH or use full path
C:\apache-maven-3.x.x\bin\mvn clean test
```

### **Issue 2: Java Not Found**
```powershell
# Set JAVA_HOME
$env:JAVA_HOME = "C:\Program Files\Java\jdk1.8.0_xxx"
```

### **Issue 3: Chrome Driver Error**
- WebDriverManager auto-downloads driver
- Check internet connection
- Check Chrome browser is installed

### **Issue 4: Tests Taking Too Long**
- Default timeouts are configured
- Check internet speed
- IndiaMART website might be slow

### **Issue 5: Element Not Found**
- Locators use multiple fallback strategies
- Page structure might have changed
- Check logs for detailed error

---

## 📋 Test Execution Checklist

- [ ] Java 8+ installed and in PATH
- [ ] Maven 3.x installed and in PATH
- [ ] Chrome browser installed
- [ ] Internet connection active
- [ ] Navigate to project folder: `cd C:\IndiaMart`
- [ ] Run: `mvn clean test`
- [ ] Wait for execution (5-10 minutes)
- [ ] Check console for test results
- [ ] Open Extent Report from test-output folder

---

## 🎓 Understanding the Output

### **Console Symbols**
- ✅ `PASSED` - Test executed successfully
- ❌ `FAILED` - Test failed (screenshot captured)
- ⏭️ `SKIPPED` - Test skipped due to dependency

### **Extent Report Colors**
- 🟢 **Green** = Passed
- 🔴 **Red** = Failed (with screenshot)
- 🟡 **Yellow** = Warning
- 🔵 **Blue** = Info

---

## 📊 Sample Execution Timeline

```
[INFO] --- Test Suite Started ---
[INFO] Scanning for projects...
[INFO] Building indiamart-automation 1.0-SNAPSHOT
[INFO] 
[INFO] --- maven-surefire-plugin:3.2.3:test (default-test) @ indiamart-automation ---
[INFO] 
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running com.cts.jda.tests.CarWashTest
[INFO] Chrome browser initialized successfully
[INFO] Navigated to application URL: https://www.indiamart.com
[INFO] Handled popup successfully
[INFO] Searched for keyword: car wash services
[INFO] Extracted 5 company names
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 45.234 s
[INFO] 
[INFO] Running com.cts.jda.tests.MessagesFormTest
[INFO] Filled form with invalid phone number: 123
[INFO] Error message captured successfully
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 32.156 s
[INFO] 
[INFO] Running com.cts.jda.tests.GymCategoryTest
[INFO] Retrieved 8 submenu headings
[INFO] Submenu headings stored in List collection
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 38.421 s
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 9, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  02:01 min
[INFO] Finished at: 2026-01-20T14:35:22+05:30
[INFO] ------------------------------------------------------------------------
```

---

## 🎉 Success Indicators

✅ **Console shows**: `BUILD SUCCESS`  
✅ **All tests**: `PASSED`  
✅ **Reports generated**: ExtentReport_*.html  
✅ **Company names displayed**: Top 5 car wash services  
✅ **Error message captured**: Invalid phone validation  
✅ **Submenu items listed**: Gym categories  

---

## 📞 Need Help?

1. Check `test-output/logs/automation.log` for detailed logs
2. Review screenshots in `test-output/screenshots/`
3. Verify config.properties settings
4. Ensure Chrome browser is up to date
5. Check internet connectivity

---

## 🔄 Re-run Failed Tests Only

```powershell
mvn test -Dsurefire.rerunFailingTestsCount=2
```

---

## 📝 Custom Configuration

Edit `src/test/resources/config.properties` to customize:

```properties
# Change browser (when supported)
browser=chrome

# Adjust timeouts
implicit.wait=15
explicit.wait=30

# Modify search keywords
search.keyword.carwash=car cleaning services
search.keyword.gym=fitness center
```

---

## 🏆 Expected Final Status

```
==================== TEST SUITE COMPLETED ====================
Total Tests: 9
Passed: 9
Failed: 0
Skipped: 0
Success Rate: 100%
Execution Time: ~2 minutes
==============================================================
```

---

**Happy Testing! 🚀**

---

**Framework Version**: 1.0  
**Last Updated**: January 2026  
**Support**: CTS Automation Team
