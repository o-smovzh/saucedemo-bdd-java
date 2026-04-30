Feature: Product Inventory
  As a logged-in user
  I want to browse and sort products
  So that I can find what I need

  Background:
    Given I am logged in as "standard_user"

  @smoke @inventory
  Scenario: Inventory page displays 6 products
    Then the inventory page should display 6 products
    And the page title should be "Products"

  @inventory
  Scenario: Sort products by name A to Z
    When I sort products by "az"
    Then the products should be sorted alphabetically A to Z

  @inventory
  Scenario: Sort products by name Z to A
    When I sort products by "za"
    Then the products should be sorted alphabetically Z to A

  @inventory
  Scenario: Sort products by price low to high
    When I sort products by "lohi"
    Then the products should be sorted by price ascending

  @inventory
  Scenario: Sort products by price high to low
    When I sort products by "hilo"
    Then the products should be sorted by price descending

  @smoke @inventory
  Scenario: Add item to cart updates badge
    When I add item at index 0 to the cart
    Then the cart badge should show 1

  @inventory
  Scenario: Add multiple items updates badge count
    When I add item at index 0 to the cart
    And I add item at index 1 to the cart
    And I add item at index 2 to the cart
    Then the cart badge should show 3
