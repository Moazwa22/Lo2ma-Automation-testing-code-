Feature: Order — Lo2ma Script Manual Test Cases

  @LUQ-ORDER-001 @FR-14
  Scenario: Display unique order number and order summary
    Given complete order submission
    When inspect confirmation details
    Then order confirmation is displayed.
    Then a unique order number, ordered items and total are displayed.

  @LUQ-ORDER-002 @NFR-04
  Scenario: Keep confirmed order price unchanged after menu price edit
    Given record the confirmed order total
    When change the menu price of an item in the order
    When reopen the existing confirmed order
    Then original total is noted.
    Then menu price is updated.
    Then existing order retains its original confirmed price and total.
