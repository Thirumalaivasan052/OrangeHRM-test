package com.orangehrm.tests;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class Dashboard {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @Test
    public void loginTest() {
        try {
            // Enter username
            WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
            usernameField.clear();
            usernameField.sendKeys("Admin");

            // Enter password (correct one!)
            WebElement passwordField = driver.findElement(By.name("password"));
            passwordField.clear();
            passwordField.sendKeys("admin123");

            // Click login
            WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
            loginButton.click();

            // Wait for dashboard element - verifying successful login
            // For example, wait for the Dashboard header or specific dashboard element
            WebElement dashboardHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h6[text()='Dashboard']")));

            Assert.assertTrue(dashboardHeader.isDisplayed(), "Dashboard is not displayed - login might have failed.");

            System.out.println("✅ Login successful and Dashboard loaded.");

        } catch (Exception e) {
            System.out.println("❌ Test failed due to exception: " + e.getMessage());
            takeScreenshot("LoginTestFailure");
            Assert.fail("Login test failed due to exception: " + e.getMessage());
        }
    }

    // Screenshot utility method
    public void takeScreenshot(String fileName) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/screenshot/" + fileName + ".png");

        try {
            File folder = new File(System.getProperty("user.dir") + "/screenshot/");
            if (!folder.exists()) folder.mkdir();

            FileHandler.copy(src, dest);
            System.out.println("📸 Screenshot saved: " + dest.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("❌ Failed to save screenshot: " + e.getMessage());
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
//            driver.quit();
        }
    }
}
