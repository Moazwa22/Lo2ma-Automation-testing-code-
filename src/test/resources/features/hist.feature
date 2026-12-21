Feature: Hist — Lo2ma Script Manual Test Cases

  @LUQ-HIST-001 @FR-22
  Scenario: Display customer's order history
    Given open order history
    When review the list
    Then order history page is displayed.
    Then the customer's previous orders are displayed with relevant order information.

  @LUQ-HIST-002 @FR-22
  Scenario: Reorder previously purchased available items
    Given open order history and select a previous order
    When select Reorder
    When inspect cart
    Then previous order details are displayed.
    Then available items from the previous order are added to the cart.
    Then cart contains the currently available previous-order items and appropriate quantities.

  @LUQ-HIST-003 @FR-22
  Scenario: Exclude unavailable items during reorder
    Given open the previous order
    When select Reorder
    When inspect cart and any notification
    Then order details are displayed.
    Then unavailable item is not added to the cart.
    Then only currently available items are added and unavailable item handling is communicated clearly.
