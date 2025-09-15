package tasks;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMPage {
    WebDriver driver;

    By pimTab = By.id("menu_pim_viewPimModule");
    By employeeNameField = By.id("empsearch_employee_name_empName");
    By searchBtn = By.id("searchBtn");
    By resultTable = By.id("resultTable");

    public PIMPage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchEmployee(String name) {
        driver.findElement(pimTab).click();
        driver.findElement(employeeNameField).sendKeys(name);
        driver.findElement(searchBtn).click();
    }

    public boolean isEmployeeFound(String name) {
        return driver.findElement(resultTable).getText().contains(name);
    }
}

