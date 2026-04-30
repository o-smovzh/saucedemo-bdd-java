Feature: Logout
  As a logged-in user
  I want to log out of the application
  So that my session is ended securely

  Background:
    Given I am logged in as "standard_user"

  @smoke @logout
  Scenario: Logout redirects to login page
    When I open the burger menu and click logout
    Then I should be on the login page

  @logout
  Scenario: Cannot access inventory after logout
    When I open the burger menu and click logout
    And I navigate directly to the inventory page
    Then I should be on the login page

  @logout
  Scenario: Re-login after logout works successfully
    When I open the burger menu and click logout
    And I enter username "standard_user" and password "secret_sauce"
    And I click the login button
    Then I should be redirected to the inventory page
