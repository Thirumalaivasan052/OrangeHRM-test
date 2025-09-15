package allure;

import org.testng.Assert;
import org.testng.annotations.*;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class LoginTest {

    ExtentReports extent;
    ExtentTest test;

    @BeforeTest
    public void setupReport() {
        // Create ExtentSparkReporter and set the report path
        ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
        
        // Create ExtentReports object
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    @Test
    public void loginWithValidUser() {
        test = extent.createTest("Login with Valid User");

        test.info("Opening browser");
        boolean browserOpened = true; // simulate success
        Assert.assertTrue(browserOpened, "Browser failed to open");
        test.pass("Browser opened successfully");

        test.info("Entering username and password");
        boolean loginSuccess = true; // simulate success
        Assert.assertTrue(loginSuccess, "Login failed");
        test.pass("Login successful");
    }

    @Test
    public void loginWithInvalidUser() {
        test = extent.createTest("Login with Invalid User");

        test.info("Trying with wrong credentials");
        boolean loginFailedAsExpected = true; // simulate fail but expected
        Assert.assertTrue(loginFailedAsExpected, "Unexpected login success");
        test.pass("Login failed as expected");
    }

    @AfterTest
    public void tearDown() {
        if (extent != null) {
            extent.flush(); // ✅ save report
        }
    }
}
