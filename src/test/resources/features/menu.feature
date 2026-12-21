Feature: Menu — Lo2ma Script Manual Test Cases

  @LUQ-MENU-001 @FR-05
  Scenario: Display menu items with required information
    Given open the menu page
    When inspect a menu item
    Then menu items are displayed.
    Then the item displays its name, description, price, image and category.

  @LUQ-MENU-002 @FR-05
  Scenario: Show unavailable item as disabled
    Given open the menu page
    When locate the unavailable item
    When attempt to add the unavailable item to cart
    Then menu items are displayed.
    Then the item is visibly marked unavailable/disabled.
    Then the item is not added to the cart.

  @LUQ-MENU-003 @FR-06
  Scenario: Search menu by exact item name
    Given open menu page
    When enter the exact item name in search
    When wait for results
    Then menu page is displayed.
    Then search text is entered.
    Then matching item(s) are displayed within one second; unrelated items are excluded.

  @LUQ-MENU-004 @FR-06
  Scenario: Search menu by partial item name
    Given enter part of an existing item name
    When view the results
    Then search text is entered.
    Then items matching the partial name are displayed.

  @LUQ-MENU-005 @FR-06
  Scenario: Search with no matching item
    Given enter a string that does not match any item
    When view the results
    Then search text is entered.
    Then a clear no-results state is displayed and no unrelated products are shown.

  @LUQ-MENU-006 @FR-06
  Scenario: Filter menu by category
    Given open category filter
    When select one category
    When view menu results
    Then available categories are displayed.
    Then the category is selected.
    Then only items belonging to the selected category are displayed.

  @LUQ-MENU-007 @FR-06
  Scenario: Combine search and category filter
    Given select the item's category
    When search for the item's name
    When view results
    Then the category filter is applied.
    Then search text is entered.
    Then results satisfy both the selected category and search text.
