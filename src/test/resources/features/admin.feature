Feature: Admin — Lo2ma Script Manual Test Cases

  @LUQ-ADMIN-002 @FR-18
  Scenario: Edit menu item details
    Given open an existing item in edit mode
    When change item description or price and save
    When open customer menu
    Then edit form is displayed with current values.
    Then changes are saved.
    Then updated item details appear immediately.

  @LUQ-ADMIN-003 @FR-18
  Scenario: Delete menu item
    Given select the test item and choose Delete
    When confirm deletion if prompted
    When open customer menu
    Then delete action is initiated.
    Then item is deleted.
    Then deleted item is no longer displayed or purchasable.

  @LUQ-ADMIN-004 @FR-18
  Scenario: Manage menu categories
    Given add a test category
    When edit category name
    When delete the test category if no dependency blocks it
    Then category is created.
    Then updated name is saved.
    Then category is deleted or a clear dependency validation is displayed.

  @LUQ-ADMIN-005 @FR-01, NFR-09
  Scenario: Manage user accounts
    Given open user management
    When open a test user's record
    When perform a permitted update to the test user
    Then user list is displayed.
    Then user details and permitted management actions are displayed.
    Then the update is saved and reflected in the user record.

  @LUQ-ADMIN-006 @FR-24
  Scenario: Verify statistics match order data
    Given open statistics dashboard
    When calculate today's order count, revenue and top items from source orders
    When compare dashboard values with reference figures
    Then statistics are displayed.
    Then reference figures are calculated.
    Then displayed statistics match the underlying orders data.
