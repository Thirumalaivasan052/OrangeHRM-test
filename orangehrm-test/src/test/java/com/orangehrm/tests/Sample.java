package com.orangehrm.tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.*;
import java.util.regex.*;

public class Sample {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.timeanddate.com/worldclock/");
    }

    @Test
    public void checkTimeAndDatePattern() {
        try {
            WebElement timeElement = driver.findElement(By.id("ct")); // Corrected ID
            String timeText = timeElement.getText().trim();
            System.out.println("📅 Current Time Fetched: " + timeText);  // Use stdout

            // Regex for HH:mm:ss (24-hour)
            String timeRegex = "^([01]\\d|2[0-3]):[0-5]\\d:[0-5]\\d$";
            boolean isMatch = Pattern.matches(timeRegex, timeText);

            if (isMatch) {
                System.out.println("✅ Time matches 24-hour HH:mm:ss format.");
            } else {
                System.out.println("❌ Time format mismatch!");
            }

        } catch (NoSuchElementException e) {
            System.err.println("❗ Element not found: " + e.getMessage());
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();  // Quit driver properly
        }
    }
}
