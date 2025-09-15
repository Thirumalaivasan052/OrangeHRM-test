package com.orangehrm.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class LoginTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 🔹 Open OrangeHRM login page
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @Test
    public void loginTest() {
        try {
            // 🔹 Wait for username field and enter text automatically
            WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
            usernameField.sendKeys("Admin");

            WebElement passwordField = driver.findElement(By.name("password"));
            passwordField.sendKeys("wrong123"); // intentionally wrong

            WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
            loginButton.click();

            // 🔹 Wait for error message
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'Invalid credentials')]")));

            if (error.isDisplayed()) {
                System.out.println("❌ Login failed: " + error.getText());
                takeScreenshot("LoginFailed");
            }
        } catch (Exception e) {
        	 String dateTime = new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new java.util.Date());
             System.out.println("/n⚠️ Unexpected error at " + dateTime + " | " + e.getMessage());
             takeScreenshot("UnexpectedError");
        }
        
    }

    // 📸 Screenshot Method
    public void takeScreenshot(String fileName) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/screenshot/" + fileName + ".png");

        try {
            File folder = new File(System.getProperty("user.dir") + "/screenshot/");
            if (!folder.exists()) {
                folder.mkdir();
            }
            FileHandler.copy(src, dest);
            System.out.println("📸 Screenshot saved at: " + dest.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @AfterClass
    public void tearDown() {
//        driver.quit();
    }
}
