Feature: Login Into OrangHRM
Feature: Login Into OrangeHRM
In order to access home page
As a registered user
I want to login into OrangeHRM

  Scenario: Login with valid credentials
    Given I am on the login page
    When I enter valid username and password
    And I click on the login button
    Then I should be redirected to the home page


   @smoke
  Scenario Outline: user can login with multible data
    Given user open browser
    And user opens website
    When user enters valid <username> and valid <password>
    And user clicks login button
    Then user can login to the home page

    Examples:
      |username       |password      |
      |"standard_user"|"secret_sauce"|
      |"locked_out_user"|"secret_sauce"|
      |"problem_user" |"secret_sauce"|
