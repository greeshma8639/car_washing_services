package carWashServices;
 
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
import java.time.Duration;
import java.util.List;
 
public class IndiaMartAutomation {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriver driver = new ChromeDriver(options);
 
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
 
        try {
            // 1️⃣ Search Car Wash Services
            driver.get("https://www.indiamart.com/");
            System.out.println("Opened IndiaMART homepage.");
 
            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("search_string"))); // from your snippet
            searchBox.sendKeys("car wash services near me");
            searchBox.sendKeys(Keys.ENTER);
            System.out.println("Search submitted.");
 
            // Handle popup with "Skip" link
            try {
                WebElement skipPopup = wait.until(ExpectedConditions.elementToBeClickable(By.id("idfpclose")));
                skipPopup.click();
                System.out.println("Popup skipped successfully.");
            } catch (Exception e) {
                System.out.println("No popup appeared, continuing...");
            }
 
         // ✅ Collect all company name elements directly
            List<WebElement> companyNames = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.cssSelector("div.companyname")));
 
            System.out.println("Top 5 Car Wash Services (Names Only):");
            for (int i = 0; i < Math.min(5, companyNames.size()); i++) {
                System.out.println((i + 1) + ". " + companyNames.get(i).getText());
            }
 
         // 📨 Register for Messages Tab with Invalid Mobile Number
            driver.get("https://www.indiamart.com/");
            WebElement messagesTab = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(text(),'Messages')]")));
            messagesTab.click();
 
            // Only mobile number field is present now
            WebElement mobileField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
            mobileField.sendKeys("123"); // invalid phone number
 
            // Submit button
            WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("submtbtn")));
            submitBtn.click();
 
            // Capture error message
            try {
 
            	WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("em_err_msg")));
                System.out.println("Error Message: " + errorMsg.getText());
            } catch (Exception e) {
                System.out.println("No error message found.");
            }
            WebElement cancelBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("close_s")));
            cancelBtn.click();
  
            WebElement searchBoxGym = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_string")));
            searchBoxGym.clear();
            searchBoxGym.sendKeys("Gym");
            searchBoxGym.sendKeys(Keys.ENTER);
 
            // Collect all submenu headings
            List<WebElement> submenuHeadings = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.cssSelector("div.sidebarCard h2.cardTitle")));
 
            System.out.println("Submenu Headings:");
            for (WebElement heading : submenuHeadings) {
                System.out.println("- " + heading.getText().trim());
            }
 
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
 
 