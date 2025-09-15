package tasks;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration; 

public class SearchEmployeeTest {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup(); 			// Setup ChromeDriver using WebDriverManager
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void verifySearchEmployeeAndLogout() throws InterruptedException {
        // Step 1: Login automatically
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Enter username
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        usernameField.clear();
        usernameField.sendKeys("Admin");

        // Enter password
        WebElement passwordField = driver.findElement(By.name("password"));
        passwordField.clear();
        passwordField.sendKeys("admin123");

        // Click login button
        WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
        loginButton.click();

        // Wait for dashboard to load (verify login success)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));

        // Step 2: Click on PIM tab
        WebElement pimTab = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimTab.click();

        // Step 3: Enter employee name in search box
        WebElement empName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Type for hints...']")));
        empName.clear();
        empName.sendKeys("Thiru");
        Thread.sleep(2000);  // Wait for auto-suggestions to appear

        empName.sendKeys(Keys.ARROW_DOWN);
        empName.sendKeys(Keys.ENTER);

        // Step 4: Click Search button
        WebElement searchButton = driver.findElement(By.xpath("//button[@type='submit']"));
        searchButton.click();

        Thread.sleep(2000);  // Wait for search results

        // Step 5: Verify employee name in the first row
        WebElement resultName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='oxd-table-card']//div[3]")));
        String actualName = resultName.getText().trim();
        System.out.println("Employee found: " + actualName);
        Assert.assertTrue(actualName.toLowerCase().contains("thiru"), "Employee name does not match!");
        Thread.sleep(5000);

        // Step 6: Click employee row to open profile
        WebElement employeeRow = driver.findElement(By.xpath("//div[@class='oxd-table-card']"));
        employeeRow.click();

        Thread.sleep(2000);  // Wait for profile page

        // Step 7: Click profile dropdown to open menu
        WebElement userDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[@class='oxd-userdropdown-name']")));
        userDropdown.click();

        // Step 8: Click logout option in dropdown
        WebElement logoutButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Logout')] | //button[contains(text(),'Logout')] | //div[contains(text(),'Logout')]")));
        logoutButton.click();

        // Step 9: Verify that the login page is displayed (username field visible)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        Assert.assertTrue(driver.findElement(By.name("username")).isDisplayed(), "Logout failed, login page not displayed");

        System.out.println("✅ Logout successful, back to login page");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
//            driver.quit();
        }
    }
}
