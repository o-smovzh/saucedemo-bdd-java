Feature: Login
  As a user of SauceDemo
  I want to log in to the application
  So that I can access the product catalogue

  Background:
    Given I am on the SauceDemo login page

  @smoke @login
  Scenario: Successful login with valid credentials
    When I enter username "standard_user" and password "secret_sauce"
    And I click the login button
    Then I should be redirected to the inventory page
    And the page title should be "Products"

  @login @negative
  Scenario: Login fails with invalid password
    When I enter username "standard_user" and password "wrong_password"
    And I click the login button
    Then I should see an error message containing "Username and password do not match"

  @login @negative
  Scenario: Login fails with empty username
    When I enter username "" and password "secret_sauce"
    And I click the login button
    Then I should see an error message containing "Username is required"

  @login @negative
  Scenario: Login fails with empty password
    When I enter username "standard_user" and password ""
    And I click the login button
    Then I should see an error message containing "Password is required"

  @login @negative
  Scenario: Locked out user sees specific error
    When I enter username "locked_out_user" and password "secret_sauce"
    And I click the login button
    Then I should see an error message containing "locked out"

  @login
  Scenario Outline: Login with multiple user types
    When I enter username "<username>" and password "<password>"
    And I click the login button
    Then I should be redirected to the inventory page

    Examples:
      | username         | password     |
      | standard_user    | secret_sauce |
      | problem_user     | secret_sauce |
