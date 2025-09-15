package com.orangehrm.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.time.Duration;

public class LinkCheck {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open YouTube
        driver.get("https://www.youtube.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void searchAndPlaySong() throws InterruptedException {
        // Accept cookies if shown (optional)
        try {
            WebElement agreeButton = driver.findElement(By.xpath("//button[contains(text(),'Accept')]"));
            agreeButton.click();
        } catch (Exception ignored) {}

        // Locate search box and search for the song
        WebElement searchBox = driver.findElement(By.name("search_query"));
        searchBox.sendKeys("Summertime Sadness");
        searchBox.sendKeys(Keys.ENTER);

        // Wait for results and click the first video
        Thread.sleep(3000);  // You can replace with proper WebDriverWait
        WebElement firstVideo = driver.findElement(By.xpath("(//a[@id='video-title'])[1]"));
        firstVideo.click();

        System.out.println("🎵 Song should now be playing...");
    }

    @AfterClass
    public void tearDown() {
        // Let the song play for 15 seconds then quit (optional)
        try {
            Thread.sleep(15000);
        } catch (InterruptedException ignored) {}
        driver.quit();
    }
}
