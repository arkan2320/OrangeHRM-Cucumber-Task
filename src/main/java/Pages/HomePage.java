package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;


    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    // Locators
    private By pageTitle = By.xpath("//h6");


    // Assertions
    public HomePage assertOnDashboardTitle(String expectedTitle) {

        wait.until(d -> d.findElement(pageTitle).isDisplayed());

        String actualTitle = driver.findElement(pageTitle).getText();

        Assert.assertEquals(actualTitle, expectedTitle, "Error: Page title does not match expected value! Expected: " + expectedTitle + ", but found: " + actualTitle);

        return this;
    }
}