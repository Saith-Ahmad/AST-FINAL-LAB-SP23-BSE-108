Feature: Discount codes, data tables and shipping thresholds
  Task 2 behaviour: Background, Scenario Outline, Data Tables and the
  three expected-error rules.

  Background: an empty cart
    Given the cart is empty

  @regression @smoke
  Scenario Outline: discount codes and the $50 shipping threshold
    When the customer adds <qty> "Notebook"
    And the customer applies the code "<code>"
    Then the subtotal should be <subtotal>
    And the shipping should be <shipping>
    And the total should be <total>

    Examples:
      | qty | code   | subtotal | shipping | total  |
      | 10  | NONE   | $50.00   | 0.0      | $50.00 |
      | 9   | NONE   | $45.00   | 5.0      | $50.00 |
      | 10  | SAVE10 | $50.00   | 5.0      | $50.00 |
      | 10  | SAVE20 | $50.00   | 0.0      | $50.00 |
      | 4   | SAVE10 | $20.00   | 5.0      | $23.00 |
      | 8   | SAVE10 | $40.00   | 5.0      | $41.00 |

  @regression
  Scenario: SAVE20 applies at a subtotal of exactly $100 (Data Table)
    When the customer adds these items:
      | item       | quantity |
      | Headphones | 1        |
      | Backpack   | 1        |
    And the customer applies the code "SAVE20"
    Then the subtotal should be $100.00
    And the total should be $80.00

  @regression
  Scenario: SAVE20 gives no discount just below $100 (Data Table)
    When the customer adds these items:
      | item       | quantity |
      | Headphones | 1        |
      | Notebook   | 7        |
      | Pen        | 2        |
    And the customer applies the code "SAVE20"
    Then the subtotal should be $99.00
    And the total should be $99.00

  @negative
  Scenario Outline: invalid discount codes are rejected
    When the customer adds 1 "Backpack"
    And the customer applies the code "<code>"
    Then the action is rejected with "Invalid code"

    Examples:
      | code   |
      | FOO    |
      | SAVE99 |
      | 10OFF  |
