package com.advantage.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.List;

public class SearchAndAddToCartTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.advantageonlineshopping.com/#/");
    }

    @Test
    public void searchAndCountProducts() {
        // Click search icon
        WebElement searchIcon = driver.findElement(By.id("menuSearch"));
        searchIcon.click();

        // Enter product name in search box
        WebElement searchBox = driver.findElement(By.id("autoComplete"));
        searchBox.sendKeys("laptop");
        searchBox.sendKeys(Keys.ENTER); // ✅ press ENTER to search

        // Wait until products are loaded in the results page
        List<WebElement> productList = wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("div.categoryRight li"), 0)
        );

        // Print total products count
        System.out.println("✅ Total products available for 'laptop': " + productList.size());

        // Print product names
//        for (WebElement product : productList) {
//            String productName = product.getText().trim();
//            if (!productName.isEmpty()) {
//                System.out.println(" - " + productName);
//            }
//        }
    }

    @AfterClass
    public void tearDown() {			//  teardown method to close the browser after tests
        if (driver != null) {
//            driver.quit();
        }
    }
}
