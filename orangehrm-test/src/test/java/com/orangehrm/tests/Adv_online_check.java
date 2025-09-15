package com.orangehrm.tests;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.*;

import java.time.Duration;

public class Adv_online_check {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get("https://advantageonlineshopping.com/");
    }

    @Test
    public void checkoutAsGuest() {
        try {
            // ✅ Step 1: Click a category (e.g., Tablets)
            WebElement category = wait.until(ExpectedConditions.elementToBeClickable(By.id("tabletsImg")));
            category.click();

            // ✅ Step 2: Click first product
            WebElement firstProduct = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector(".productList .ng-scope:nth-child(1)")));
            firstProduct.click();

            // ✅ Step 3: Add to cart
            WebElement addToCart = wait.until(ExpectedConditions.elementToBeClickable(By.name("save_to_cart")));
            addToCart.click();

            // ✅ Step 4: Open cart
            WebElement cartIcon = wait.until(ExpectedConditions.elementToBeClickable(By.id("menuCart")));
            cartIcon.click();

            // ✅ Step 5: Click checkout
            WebElement checkoutButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("checkOutButton")));
            checkoutButton.click();

            // ✅ Step 6: Click "NEXT" on Shipping Details (Guest checkout)
            WebElement nextButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("next_btn")));
            nextButton.click();

            // ✅ Step 7: Click "Pay Now"
            WebElement payNow = wait.until(ExpectedConditions.elementToBeClickable(By.id("pay_now_btn_Manual")));
            payNow.click();

            // ✅ Step 8: Wait for order confirmation
            WebElement confirmation = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("orderPaymentSuccess")));
            if (confirmation.isDisplayed()) {
                System.out.println("🎉 Order placed successfully (as guest)!");
            }

        } catch (Exception e) {
            System.out.println("❌ Something went wrong: " + e.getMessage());
        }
    }

    @AfterClass
    public void teardown() {
        if (driver != null) {
            driver.quit();
            
        }
    }
}
