package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    WebDriverWait wait ;

    // Constructor
    public LoginPage(WebDriver driver)
    {
        this.driver = driver;
        wait = new WebDriverWait(driver , Duration.ofSeconds(10));
    }

    // Locators
    private By usernameField = By.xpath("//input[@name = 'username']");
    private By passwordField = By.xpath("//input[@placeholder='Password']");
    private By pageTitle = By.xpath("//h5");
    private By loginButton = By.xpath("//button[@type='submit']");

    // Actions
    public LoginPage enterUsername(String username)
    {
        driver.findElement(usernameField).sendKeys(username);
        return this; // method chaining => allows us to call multiple methods in a single line
    }

    public LoginPage enterPassword(String password)
    {
        driver.findElement(passwordField).sendKeys(password);
        return this;
    }

    public LoginPage clickLoginButton()
    {
        driver.findElement(loginButton).click();
        return this;
    }

    public LoginPage assertOnPageTitle() {

        wait.until(d -> d.findElement(pageTitle).isDisplayed());
        boolean isTitleDisplayed = driver.findElement(pageTitle).isDisplayed();
        Assert.assertTrue(isTitleDisplayed, "Error: Page title element is not displayed!");
        return this;
    }




}