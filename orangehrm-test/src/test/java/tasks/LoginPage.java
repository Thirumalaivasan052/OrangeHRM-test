package tasks;

import org.openqa.selenium.By;				//  to locate elements
import org.openqa.selenium.WebDriver;		//  to control the browser
import org.openqa.selenium.WebElement;		//  to represent elements
import org.openqa.selenium.support.ui.ExpectedConditions;	//  to wait for conditions
import org.openqa.selenium.support.ui.WebDriverWait;	//  to implement explicit waits

import java.time.Duration;

public class LoginPage {
	
	

    WebDriver driver;		// WebDriver instance to control the browser
    WebDriverWait wait;		// WebDriverWait instance for explicit waits

    // Constructor
    public LoginPage(WebDriver driver) {		// loginpage is a object
        this.driver = driver;					// initialize the driver
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));	// initialize the wait with 10 seconds timeout
    }

    // Login method to be called from test classes
    public void login(String username, String password) {		// login method with parameters username and password
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");		// navigate to login page

        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));		// wait for username field to be visible
        usernameField.clear();			// clear any pre-filled text
        usernameField.sendKeys(username);	// enter username

        WebElement passwordField = driver.findElement(By.name("password"));	// locate password field
        passwordField.clear();		// clear any pre-filled text
        passwordField.sendKeys(password);	// enter password

        WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));		// locate login button
        loginButton.click();		// click login button

        // Wait for Dashboard page to load
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));		// wait for dashboard header to be visible
    }
}
