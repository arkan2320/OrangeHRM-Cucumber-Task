package com.saucedemo.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {



        @Given("I am on the login page")
        public void i_am_on_the_login_page() {

            System.out.println("Navigating to OrangeHRM login page...");
        }

        @When("I enter valid username and password")
        public void i_enter_valid_username_and_password() {

            System.out.println("Entering valid username and password...");
        }

        @And("I click on the login button")
        public void i_click_on_the_login_button() {

            System.out.println("Clicking on the login button...");
        }

        @Then("I should be redirected to the home page")
        public void i_should_be_redirected_to_the_home_page() {

            System.out.println("Verifying redirection to the home page...");
        }
    }

