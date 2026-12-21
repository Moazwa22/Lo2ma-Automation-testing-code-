Feature: Item — Lo2ma Script Manual Test Cases

  @LUQ-ITEM-001 @FR-07
  Scenario: Open item details
    Given select a menu item or its details action
    When inspect the item details
    Then the item details page or panel opens.
    Then description, price and image for the selected item are displayed.
