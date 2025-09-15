package tasks;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class XpathCheck {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        // WebDriverManager will handle driver setup automatically
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void verifyTotalAmount() {
        // 1. Open your local HTML page
        driver.get("http://127.0.0.1:5500/Login%20page/sam.html");

        // 2. Collect all <span class="price"> elements
        List<WebElement> priceElements = driver.findElements(By.xpath("//span[@class='price']"));

        int expectedTotal = 0;
        for (WebElement priceElement : priceElements) {
            int price = Integer.parseInt(priceElement.getText().trim());
            expectedTotal += price;
        }
        System.out.println("Expected Total (calculated): " + expectedTotal);

        // 3. Get the actual total displayed
        WebElement totalElement = driver.findElement(By.xpath("//div[@id='magazines']/h3"));
        String totalText = totalElement.getText().replace("Total -", "").trim();
        int actualTotal = Integer.parseInt(totalText);
        System.out.println("Actual Total (from page): " + actualTotal);

        // 4. Assertion (compare both)
        Assert.assertEquals(actualTotal, expectedTotal, "❌ Total amount mismatch!");

        System.out.println("✅ Test Passed: Expected Total = " + expectedTotal + ", Actual Total = " + actualTotal);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
//            driver.quit();
        }
    }
}
