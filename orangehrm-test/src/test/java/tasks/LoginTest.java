//package tasks;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import io.github.bonigarcia.wdm.WebDriverManager;
//import org.testng.annotations.*;
//
//public class LoginTest {
//    WebDriver driver;
//    LoginPage loginPage;
//
//    @BeforeClass
//    public void setUp() {
//        WebDriverManager.chromedriver().setup();
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://opensource-demo.orangehrmlive.com/");
//        loginPage = new LoginPage(driver);
//    }
//
//    @Test
//    public void testLogin() {
//        loginPage.loginAutomatically();
//        // Add assertion here later if needed
//    }
//
//    @AfterClass
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }
//}
