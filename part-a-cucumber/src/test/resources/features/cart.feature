Feature: Shopping cart
  As an online shopper
  I want to add, remove and price items in my cart
  So that I always pay the correct total including discounts and shipping

  @smoke
  Scenario: Add one item
    Given the cart is empty
    When the customer adds 1 "Pen"
    Then the cart should contain 1 "Pen"
    And the subtotal should be $2.00

  @regression
  Scenario: Adding the same item twice increases its quantity
    Given the cart is empty
    When the customer adds 1 "Notebook"
    And the customer adds 2 "Notebook"
    Then the cart should contain 3 "Notebook"
    And the subtotal should be $15.00

  @regression
  Scenario: Remove an item
    Given the cart is empty
    When the customer adds 1 "Backpack"
    And the customer removes "Backpack"
    Then the cart should not contain "Backpack"
    But the cart should be empty

  @smoke
  Scenario: Empty cart total is zero
    Given the cart is empty
    Then the total should be $0.00

  @regression
  Scenario: Subtotal of mixed items
    Given the cart is empty
    When the customer adds 2 "Pen"
    And the customer adds 1 "Backpack"
    Then the subtotal should be $44.00
    And the cart should have 2 item types

  @regression
  Scenario: Shipping is charged below the free threshold
    Given the cart is empty
    When the customer adds 1 "Backpack"
    Then the shipping should be 5.0
    And the total should be $45.00

  @smoke
  Scenario: Shipping is free at or above the threshold
    Given the cart is empty
    When the customer adds 1 "Headphones"
    Then the shipping should be 0.0
    But the total should be $60.00
