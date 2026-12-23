Feature: Shopping cart - refused and absent behaviour
  Scenarios where an action is refused or an item is absent (Task 1E),
  and the exact error message is checked using the shared World (Task 2G).

  @negative
  Scenario: A quantity of zero is rejected
    Given the cart is empty
    When the customer adds 0 "Pen"
    Then the action is rejected with "Quantity must be at least 1"
    And the cart should be empty

  @negative
  Scenario: Adding an eleventh unit is rejected
    Given the cart is empty
    When the customer adds 10 "Pen"
    And the customer adds 1 "Pen"
    Then the action is rejected with "Cannot have more than 10 of any one item"
    But the cart should contain 10 "Pen"

  @negative
  Scenario: A removed item must not appear in the cart
    Given the cart is empty
    When the customer adds 1 "Headphones"
    And the customer removes "Headphones"
    Then the cart should not contain "Headphones"
    And the cart should be empty
