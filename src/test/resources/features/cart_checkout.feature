Feature: Cart and Checkout
  As a logged-in user
  I want to manage my cart and complete a purchase
  So that I can buy products

  Background:
    Given I am logged in as "standard_user"
    And I have added item at index 0 to the cart
    And I navigate to the cart page

  @smoke @cart
  Scenario: Cart shows the added item
    Then the cart should contain 1 item

  @cart
  Scenario: Remove item from cart
    When I remove the first item from the cart
    Then the cart should be empty

  @cart
  Scenario: Continue shopping returns to inventory
    When I click continue shopping
    Then I should be on the inventory page

  @smoke @checkout
  Scenario: Navigate to checkout step one
    When I click checkout
    Then I should be on checkout step one

  @checkout @negative
  Scenario: Checkout fails without first name
    When I click checkout
    And I enter last name "Doe" and postal code "12345"
    And I click continue on checkout
    Then I should see a checkout error containing "First Name"

  @checkout @negative
  Scenario: Checkout fails without postal code
    When I click checkout
    And I enter first name "Jane" and last name "Doe"
    And I click continue on checkout
    Then I should see a checkout error containing "Postal Code"

  @smoke @checkout
  Scenario: Successful end-to-end checkout
    When I click checkout
    And I fill in checkout info with first name "Jane" last name "Doe" postal code "60061"
    Then I should be on checkout step two
    When I click finish
    Then the order should be confirmed with a thank you message
