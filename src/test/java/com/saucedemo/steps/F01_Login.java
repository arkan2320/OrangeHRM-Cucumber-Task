package com.saucedemo.steps;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import java.time.Duration;

public class F01_Login {

    WebDriver driver;


    @Before
    public void setUp() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }


    @After
    public void tearDown() throws InterruptedException {
        Thread.sleep(2000);
        if (driver != null) {
            driver.quit();
        }
    }


    @Given("user open browser")
    public void user_open_browser() {
        System.out.println("تم تجهيز المتصفح عبر الـ Hook");
    }


    @And("user opens website")
    public void user_opens_website() {

        driver.get("https://www.saucedemo.com/");

    }

    @When("user enters valid {string} and valid {string}")
    public void user_enters_credentials(String username, String password) {

        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @And("user clicks login button")
    public void user_clicks_login_button() {
        driver.findElement(By.id("login-button")).click();
        System.out.println("تم الضغط على زر الدخول");
    }

    @Then("user can login to the home page")
    public void user_can_login_to_the_home_page() {

        Assert.assertTrue(driver.getCurrentUrl()
                .contains("inventory.html"));

    }
}