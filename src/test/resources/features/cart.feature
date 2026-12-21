Feature: Cart — Lo2ma Script Manual Test Cases

  @LUQ-CART-001 @FR-09
  Scenario: Add available item to cart
    Given open an available menu item
    When select Add to Cart
    When open or inspect cart
    Then the item details or menu card is displayed.
    Then the item is added to the cart.
    Then the selected item and its correct quantity are displayed.

  @LUQ-CART-002 @FR-09
  Scenario: Increase item quantity and update total
    Given increase the item's quantity from 1 to 2
    When inspect the cart total
    Then quantity changes to 2.
    Then the total recalculates immediately using the item price and quantity.

  @LUQ-CART-003 @FR-09
  Scenario: Decrease quantity without going below one
    Given decrease item quantity from 2 to 1
    When attempt to decrease quantity below 1
    Then quantity changes to 1.
    Then quantity remains at least 1; zero or negative quantity is not accepted.

  @LUQ-CART-004 @FR-09
  Scenario: Remove item from cart
    Given select Remove for an item
    When inspect cart contents and total
    Then the item is removed.
    Then the removed item is absent and the total is recalculated immediately.

  @LUQ-CART-005 @FR-09
  Scenario: Verify cart total for multiple items
    Given add two different items to cart
    When set known quantities
    When calculate and compare displayed total
    Then both items appear in cart.
    Then quantities are updated.
    Then displayed total equals the sum of each item price multiplied by its quantity.
